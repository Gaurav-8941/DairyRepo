package com.Dairy.Dairydemo.DairyModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Dairy")
public class Owner{
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    @Column
    private int cusid;
    @Column
    private String custName;
    @Column
    private String address;
    @Column
    private String orderDetails;
    @Column
    private String dispatched;
}