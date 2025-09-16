package br.com.narden.ecommerce.service;

import br.com.narden.ecommerce.model.User;
import br.com.narden.ecommerce.repository.UserRepository;
import br.com.narden.ecommerce.userexception.BalanceException;
import br.com.narden.ecommerce.userexception.EmailException;
import br.com.narden.ecommerce.userexception.UserException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User createUser(User user) throws EmailException, UserException, BalanceException {

        if(user.getUserId() != null) {
            throw new UserException("userId must be a null. Whats happening, developer?");
        }

        if (user.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new BalanceException("Balance cannot be negative. Please, add more.");
        }

        if(user.getName().isEmpty() || user.getName().isBlank()) {
            throw new UserException("Name must not be a empty or blank");
        }

        if(user.getEmail().isEmpty() || user.getEmail().isBlank()) {
            throw new EmailException("Email must not be a empty or blank");
        }

        return userRepository.save(user);
    }

    public User addBalance(Long userId, BigDecimal amount) throws UserException, BalanceException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BalanceException("Amount must be positive");
        }

        BigDecimal currentBalance = user.getBalance();
        BigDecimal newBalance = currentBalance.add(amount);
        user.setBalance(newBalance);

        return userRepository.save(user);
    }

    public boolean hasSufficientBalance(Long userId, BigDecimal amount) throws UserException, BalanceException {
        User user = userRepository.findById(userId).
                orElseThrow(() -> new UserException("User not Found"));

        BigDecimal currentBalance = user.getBalance();

        if(currentBalance.compareTo(amount) < 0) {
            return false;
        } else {
            return true;
        }
    }

    public User deductBalance(Long userId, BigDecimal amount) throws UserException, BalanceException {
        User user = userRepository.findById(userId).
                orElseThrow(() -> new UserException("User not found"));

        BigDecimal newBalance = null;
        if (user.getBalance().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BalanceException("Your balance is zero, please add funds.");
        } else if(user.getBalance().doubleValue() < amount.doubleValue()) {
            throw new BalanceException("Your have no balance. Please, add more.");
        } else {
            newBalance = user.getBalance().subtract(amount);
            user.setBalance(newBalance);
        }

        return userRepository.save(user);
    }
}
