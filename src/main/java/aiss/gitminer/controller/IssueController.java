package aiss.gitminer.controller;

import aiss.gitminer.exception.IssueNotFoundException;
import aiss.gitminer.model.Commit;
import aiss.gitminer.model.Issue;
import aiss.gitminer.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    @Autowired
    IssueRepository issueRepository;

    //GET http://localhost:8080/api/issues

    @GetMapping
    public List<Issue> findAll() {return issueRepository.findAll();}

    //GET http://localhost:8080/api//{id}

    @GetMapping("{id}")
    public Issue findOneById(@PathVariable String id) throws IssueNotFoundException {
        Optional<Issue> issue = issueRepository.findById(id);
        if (!issue.isPresent()) {
            throw new IssueNotFoundException();
        }
        return issue.get();
    }

    //GET http://localhost:8080/api//{state}


    @GetMapping("{state}")
    public List<Issue> findAllByState(@PathVariable String state) {
        List<Issue> issues = issueRepository.findAll();
        return issues.stream().filter(i -> !(i.getState().equals(state))).toList();
    }


}
