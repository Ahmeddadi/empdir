
package com.employee_directory.tp5.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    // Identifiant de l'employé
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    // Prénom
    @Column(name = "first_name")
    private String firstName;

    // Nom
    @Column(name = "last_name")
    private String lastName;

    // Adresse email
    @Column(name = "email")
    private String email;

    // Constructeur vide obligatoire pour JPA
    public Employee() {
    }

    // Constructeur avec paramètres
    public Employee(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getter et Setter de id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter et Setter de firstName
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter et Setter de lastName
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Getter et Setter de email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
