package com.example.tp3.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.tp3.dao.UtilisateurDAO;
import com.example.tp3.entities.Role;
import com.example.tp3.entities.Utilisateur;
import com.example.tp3.repository.UtilisateurRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private UtilisateurRepository userRepository;

    @Autowired
    private UtilisateurDAO userDAO;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur utilisateur = userRepository.findByUsername(username);
        if (utilisateur == null) {
            throw new UsernameNotFoundException("Utilisateur inconnu.");
        }
        return utilisateur;
    }

    public List<Utilisateur> getAll() {
        return userRepository.findAll();
    }

    @Transactional
    public Utilisateur insertUtilisateur(Utilisateur utilisateur) {
        Utilisateur encryptedUser = new Utilisateur(utilisateur.getUsername(),
                encoder.encode(utilisateur.getPassword()), List.of(new Role("ROLE_ADMIN")));
        return userDAO.createUtilisateur(encryptedUser);
    }

    @Transactional
    public List<Utilisateur> supprimerUtilisateur(int idUtilisateur) {
        return userDAO.deleteUtilisateur(idUtilisateur);
    }
}
