package br.com.narden.ecommerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity(name = "User")
@Getter
@Setter
public class User {
    @Id
    private Long userId;
    String name;
    String email;
    BigDecimal balance;


}
