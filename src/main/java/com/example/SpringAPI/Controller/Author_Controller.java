package com.example.SpringAPI.Controller;

import com.example.SpringAPI.Model.Author;
import com.example.SpringAPI.Service.Author_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Author_Controller {
    @Autowired
    private Author_Service ser;

    @GetMapping("/gets")
    public List<Author> Authorss(){
        return ser.Authorss();
    }

    @PostMapping("/post")
    public Author addAuthor(@RequestBody Author a){
        return ser.addAuthor(a);
    }

    @PutMapping("/post/{Serial_Number}")
    public Author addTrainer(@RequestBody Author a,@PathVariable Long Serial_Number){
        return ser.updateTrainer(a,Serial_Number);
    }

    @DeleteMapping("/delete")
    public String deleteAuthor(@PathVariable Long Serial_Number){
        return ser.deleteAuthor(Serial_Number);
    }
}
