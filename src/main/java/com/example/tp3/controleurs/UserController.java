package com.example.tp3.controleurs;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tp3.entities.Utilisateur;
import com.example.tp3.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(Example.class);
    @Autowired
    UserService userService;

    @GetMapping
    public List<Utilisateur> getUtilisateurs() {
        return (List<Utilisateur>) userService.getAll();
    }

    @GetMapping("/create")
    public ResponseEntity<Utilisateur> insertUtilisateur(@RequestBody Utilisateur user) {
        logger.info("Nouvel utilisateur crée");
        return ResponseEntity.ok(userService.insertUtilisateur(user));
    }
    
    @DeleteMapping("delete/{id}")
    public ResponseEntity<List<Utilisateur>> deleteUtilisateur(@PathVariable String id) {
        int idUtilisateur = Integer.parseInt(id);
        logger.info("Utilisateur id: {} supprimé", id);
        return ResponseEntity.ok(userService.supprimerUtilisateur(idUtilisateur));
    }
}
