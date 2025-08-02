package com.Dairy.Dairydemo.DairyModel;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Farmer")
public class Farmer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int FarmerId;
    @Column(name = "name")
    private String name;
    @Column
    private String mob_no;
    @Column
    private String address;
    @Column
    private String date;
    @Column
    private double milk_dispatched;
    @Column
    private String total_amount;
}
