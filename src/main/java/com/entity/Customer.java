package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments the ID
    private Long id;
    
    private String firstName;
    private String lastName;
    private Integer age;

    @Override
    public String toString() {
        return "User{" +
               "id=" + id +
               ", firstname ='" + firstName + '\'' +
               ", lastname ='" + lastName + '\'' +
               ", age ='" + age + '\'' +
               '}';
    }

}
