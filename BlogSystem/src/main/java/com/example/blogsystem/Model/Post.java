package com.example.blogsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Category ID is required")
    private Integer categoryId;

    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 4, message = "Title length must be more than 4 characters")
    @Column(columnDefinition = "varchar(30) not null")
    private String title;

    @NotEmpty(message = "Content cannot be empty")
    @Column(columnDefinition = "varchar(255) not null")
    private String content;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(insertable = false,
            updatable = false,
            columnDefinition = "DateTime not null default CURRENT_TIMESTAMP")
    private LocalDateTime publish_date;

}
