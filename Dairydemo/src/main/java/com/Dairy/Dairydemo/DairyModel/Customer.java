package com.Dairy.Dairydemo.DairyModel;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;
    @Column
    private String name;
    @Column
    private String mob_no;
    @Column
    private String address;
    @Column
    private String location;
    @Column
    private LocalDate date;
    @Column
    private String today_outstanding;
    @Column
    private String overall_outstanding;
}
