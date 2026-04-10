package org.example.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "equipments")
@Data
@NoArgsConstructor
@AllArgsConstructor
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

    @Column(name = "data_postuplenia")
    private String dateOfInputIn;

    @Column(name = "data_vidachi")
    private String dateOfOut;

}
