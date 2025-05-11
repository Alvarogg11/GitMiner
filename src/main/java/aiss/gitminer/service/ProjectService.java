package aiss.gitminer.service;

import aiss.gitminer.model.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProjectService {
    @Autowired
    RestTemplate restTemplate;

    public Project getProjectGitHub(String user, String projectName, int nCommits, int nIssues, int maxPages) {
        String uri = "http://localhost:8082/github/" + user +
                "/" + projectName + "?maxPages=" + maxPages + "&nIssues=" + nIssues + "&nCommits=" + nCommits ;
        Project p = new Project();
        Project res = restTemplate.postForObject(uri, p, Project.class);
        return res;
    }

    public Project getProjectBitBucket(String user, String projectName, int nCommits, int nIssues, int maxPages) {
        String uri = "http://localhost:8081/bitbucket/" + user +
                "/" + projectName + "?maxPages=" + maxPages + "&nIssues=" + nIssues + "&nCommits=" + nCommits ;
        Project p = new Project();
        Project res = restTemplate.postForObject(uri, p, Project.class);
        return res;
    }
}
