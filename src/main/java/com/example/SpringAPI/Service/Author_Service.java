package com.example.SpringAPI.Service;

import com.example.SpringAPI.Model.Author;
import com.example.SpringAPI.Repository.Auuthor_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Author_Service {
    @Autowired
    private Auuthor_Repository Repo;

    public List<Author> Authorss() {
        return Repo.findAll();
    }

    public Author addAuthor(Author a) {
        return Repo.save(a);
    }

    public Author updateTrainer(Author a, Long serialNumber) {
        Optional<Author> tt = Repo.findById(serialNumber);

        if(tt.isPresent()){
            Author tra = tt.get();
            tra.setBook_Name((a.getBook_Name()));
            tra.setPublished_Books(a.getPublished_Books());
            tra.setName((a.getName()));
            return Repo.save(tra);
        }
        else{
            return null;
        }
    }

    public String deleteAuthor(Long serialNumber) {
        Repo.deleteById(serialNumber);
        return("Delete Success");
    }
}
