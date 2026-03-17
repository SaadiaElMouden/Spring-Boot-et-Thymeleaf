package ma.example.demo.demo.controleur;

import org.springframework.ui.Model;
import jakarta.validation.Valid;
import ma.example.demo.demo.entity.User;
import ma.example.demo.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Controller
public class UserControleur {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/signup")
    public String showSignUpForm(User user) {
        return "add-user";
    }

    @PostMapping("/adduser")
    public String addUser(@Valid User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-user";
        }
        userRepository.save(user);
        model.addAttribute("users", userRepository.findAll()); //envoie la liste des utilisateurs à la page HTML sous le nom users
        return "index";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") long id, Model model){// @PathVariable pour extraire la valeur de l'ID de l'URL
        User user = userRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Invalid user Id:"+id));
        model.addAttribute("user",user); // ajouter l'utilisateur récupéré au modèle pour le rendre disponible dans la vue
        return "update-user";

    }
    @PostMapping("/update/{id}")
    public String updateUser(@PathVariable("id") long id, @Valid User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            user.setId(id);
            return "update-user";
        }
        userRepository.save(user);
        model.addAttribute("users", userRepository.findAll());
        return "index";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") long id, Model model){
        User user = userRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Invalid user Id:"+id));
        userRepository.delete(user);
        model.addAttribute("users",userRepository.findAll());
        return "index";
    }


}
