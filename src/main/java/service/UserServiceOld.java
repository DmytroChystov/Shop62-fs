package service;


import model.User;
import repository.UserRepository;
import repository.UserRepositoryDB;
import repository.UserRepositoryMap;

public class UserServiceOld {
    // Жесткая связь с конкретной реализацией
    private UserRepository userRepositoryMemory = new UserRepositoryMap();
    //
    //private UserRepository userRepository2 = new UserRepositoryImpl();
    private UserRepositoryDB userRepositoryDB = new UserRepositoryDB();

    private InputUserService inputUserService = new InputUserService();
    private EmailService emailService = new EmailService();


    User newUser = inputUserService.addNewUser();

    /*
    if (newUser != null) {
        userRepositoryDB.save(newUser);
        emailService.sendEmail(newUser.getEmail(), "Welcome to Shop62", "Thank you for registering!");
    } else {
        System.out.println("User not added.");
    }

     */
}
