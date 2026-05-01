package com.nour.users.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nour.users.entities.Role;
import com.nour.users.entities.User;
import com.nour.users.entities.VerificationToken;
import com.nour.users.repos.RoleRepository;
import com.nour.users.repos.UserRepository;
import com.nour.users.repos.VerificationTokenRepository;
import com.nour.users.service.register.RegistationRequest;
import com.nour.users.exceptions.EmailAlreadyExistsException;
import com.nour.users.util.EmailSender;
import com.nour.users.exceptions.ExpiredTokenException;
import com.nour.users.exceptions.InvalidTokenException;
import java.util.Calendar;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Transactional
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRep;

    @Autowired
    RoleRepository roleRep;

    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    VerificationTokenRepository verificationTokenRepo;

    @Autowired
    EmailSender emailSender;

    @Override
    public User saveUser(User user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRep.save(user);
    }

    @Override
    public User addRoleToUser(String username, String rolename) {
        User usr = userRep.findByUsername(username);
        Role r = roleRep.findByRole(rolename);
        usr.getRoles().add(r);
        return usr;
    }

    @Override
    @SuppressWarnings("null")
    public Role addRole(Role role) {
        return roleRep.save(role);
    }

    @Override
    public Role findRoleByName(String rolename) {
        return roleRep.findByRole(rolename);
    }

    @Override
    public User findUserByUsername(String username) {
        return userRep.findByUsername(username);
    }

    @Override
    public java.util.List<User> findAllUsers() {
        return userRep.findAll();
    }

    @Override
    public User registerUser(RegistationRequest request) {
        Optional<User> optionaluser = userRep.findByEmail(request.getEmail());
        if (optionaluser.isPresent())
            throw new EmailAlreadyExistsException("email déjà existant!");

        User existingUser = userRep.findByUsername(request.getUsername());
        if (existingUser != null)
            throw new EmailAlreadyExistsException("Nom d'utilisateur déjà existant!");

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());

        newUser.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
        newUser.setEnabled(false);
        userRep.save(newUser);
        // ajouter à newUser le role par défaut USER
        Role r = roleRep.findByRole("USER");
        List<Role> roles = new ArrayList<>();
        roles.add(r);
        newUser.setRoles(roles);

        userRep.save(newUser);

        // génére le code secret
        String code = this.generateCode();

        VerificationToken token = new VerificationToken(code, newUser);
        verificationTokenRepo.save(token);

        //envoyer par email pour valider l'email de l'utilisateur
        sendEmailUser(newUser,token.getToken());

        return newUser;
    }

    public void sendEmailUser(User u, String code) {
        String emailBody ="Bonjour "+ "<h1>"+u.getUsername() +"</h1>" +
        " Votre code de validation est "+"<h1>"+code+"</h1>";
        System.out.println("CODE DE VALIDATION POUR " + u.getEmail() + " : " + code);
        emailSender.sendEmail(u.getEmail(), emailBody);
    }

    public String generateCode() {
        Random random = new Random();
        Integer code = 100000 + random.nextInt(900000);
        return code.toString();
    }

    @Override
    public User validateToken(String code) {
        VerificationToken token = verificationTokenRepo.findByToken(code);
        if(token == null){
            throw new InvalidTokenException("Invalid Token");
        }

        User user = token.getUser();
        Calendar calendar = Calendar.getInstance();
        if ((token.getExpirationTime().getTime() - calendar.getTime().getTime()) <= 0){
            verificationTokenRepo.delete(token);
            throw new ExpiredTokenException("expired Token");
        }
        user.setEnabled(true);
        userRep.save(user);
        return user;
    }
}
