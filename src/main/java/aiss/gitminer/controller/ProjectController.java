package aiss.gitminer.controller;

import aiss.gitminer.exception.CommitNotFoundException;
import aiss.gitminer.exception.ProjectNotFoundException;
import aiss.gitminer.model.Project;
import aiss.gitminer.repository.ProjectRepository;
import aiss.gitminer.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    @Autowired
    ProjectRepository projectRepository;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    //GET http://localhost:8080/api/projects

    @GetMapping
    public List<Project> findAll() {return projectRepository.findAll();}

    //GET http://localhost:8080/api/projects/{id}

    @GetMapping("{id}")
    public Project findOne(@PathVariable String id) throws ProjectNotFoundException {
        Optional<Project> project = projectRepository.findById(id);
        if (!project.isPresent()) {
            throw new ProjectNotFoundException();
        }
        return project.get();
    }

    //cambio

    //POST http://localhost:8080/api/projects
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Project save(@Valid @RequestBody Project project) {
        Project _project = projectRepository.
                save(new Project(project.getId(),project.getName(),project.getWebUrl()));
        return _project;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/{workspace}/{repo_slug}")
    public Project save(@Valid @PathVariable String workspace,
                        @PathVariable String repo_slug) {
        Project p = service.getProjectGitHub(workspace,repo_slug);
        Project _project = projectRepository.
                save(p);
        return _project;
    }
}
