package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tutorial {
    private int id;
    private String title;
    private String author;
    private String url;
    private LocalDate publishedDate;

    public Tutorial(String title, String author, String url, LocalDate publishedDate) {
        this.title = title;
        this.author = author;
        this.url = url;
        this.publishedDate = publishedDate;
    }
}