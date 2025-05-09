package aiss.gitminer.controller;

import aiss.gitminer.exception.IssueNotFoundException;
import aiss.gitminer.model.Comment;
import aiss.gitminer.model.Commit;
import aiss.gitminer.model.Issue;
import aiss.gitminer.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/gitminer/issues")
public class IssueController {

    @Autowired
    IssueRepository issueRepository;

    //GET http://localhost:8080/api/issues

    @GetMapping
    public List<Issue> findAll(@RequestParam(required = false, defaultValue = "any") String state,
                               @RequestParam(required = false, defaultValue = "none") String authorId) {
        List<Issue> res = issueRepository.findAll();
        if (!state.equals("any")) {
            res = res.stream().filter(i -> (i.getState().equals(state))).toList();
        }

        if (!authorId.equals("none")) {
            res = res.stream().filter(i -> (i.getAuthor().getId().equals(authorId))).toList();
        }

        return res;
    }

    //GET http://localhost:8080/api//{id}

    @GetMapping("/{id}")
    public Issue findOneById(@PathVariable String id) throws IssueNotFoundException {
        Optional<Issue> issue = issueRepository.findById(id);

        if (!issue.isPresent()) {
            throw new IssueNotFoundException();
        }

        return issue.get();
    }

    //GET http://localhost:8080/api//{state}

    @GetMapping("/{id}/comments")
    public List<Comment> getCommentsById(@PathVariable String id) throws IssueNotFoundException {
        Optional<Issue> issue = issueRepository.findById(id);

        if (!issue.isPresent()) {
            throw new IssueNotFoundException();
        }

        return issue.get().getComments();
    }


}
