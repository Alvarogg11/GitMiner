package aiss.gitminer.controller;

import aiss.gitminer.model.Project;
import aiss.gitminer.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/gitminer/users")


public class UserController {


    @Autowired
    ProjectRepository userRepository;

    //GET http://localhost:8080/api/projects

    @GetMapping
    public List<Project> findAll() {return userRepository.findAll();}


}
