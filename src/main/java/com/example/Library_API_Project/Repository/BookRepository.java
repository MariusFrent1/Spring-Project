package com.example.Library_API_Project.Repository;

import com.example.Library_API_Project.Models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}