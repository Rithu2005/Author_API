package com.example.SpringAPI.Repository;

import com.example.SpringAPI.Model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Auuthor_Repository extends JpaRepository<Author,Long> {
}
