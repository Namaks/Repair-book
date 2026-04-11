package com.example.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "equipments")
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_equipment")
    private String name;

    @Column(name = "serial_number")
    private String number;

    @Column(name = "raion")
    private String raion;

    @Column(name = "date_of_input")
    private String dateOfInputIn;

    @Column(name = "date_of_out")
    private String dateOfOut;

}