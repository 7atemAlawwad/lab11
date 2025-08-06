package com.example.blogsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5, max = 50, message = "Username length more than 4")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String username;

    @NotEmpty(message = "Password cannot be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String password;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Email is not correct")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(insertable = false,
            updatable = false,
            columnDefinition = "DateTime not null default CURRENT_TIMESTAMP")
    private LocalDate registration_date;
}
