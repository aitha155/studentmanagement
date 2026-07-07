package com.example.Student.demo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name="student")
@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Student {
    @Id
    @Column
    int sid;
    @Column
    String name;
    @Column
    int age;

}
