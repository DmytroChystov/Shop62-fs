package service;


import model.User;
import repository.UserRepository;
import repository.UserRepositoryMap;

public class UserServiceWithoutSpring {
    // Жесткая связь с конкретной реализацией
    private UserRepository userRepositoryMemory = new UserRepositoryMap();

    public User findUser(Long id) {
        return userRepositoryMemory.getById(id);
    }
}
