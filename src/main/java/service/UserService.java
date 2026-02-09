package service;


import model.User;
import repository.UserRepository;

@Component
public class UserService {
    private UserRepository userRepository;

    public UserService() {
    }

    // Spring внедрит зависимость через конструктор
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findUser(Long id) {
        return userRepository.getById(id);
    }

    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
