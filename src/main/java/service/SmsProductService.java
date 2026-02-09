package service;

import model.Product;
import repository.UserRepository;

import static java.lang.Character.getName;

public class SmsProductService {
    private final UserRepository repository;
    private final SMSService smsService;

    public SmsProductService(UserRepository repository, SMSService smsService) {
        this.repository = repository;
        this.smsService = smsService;
    }

    public void addUserRepository(Product product) {
        repository.save(product);

        smsService.sendSms("+6585216475", "Product" + getName(1) );

    }
}
