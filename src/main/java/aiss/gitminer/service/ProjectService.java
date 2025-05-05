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

    public Project getProjectGitHub(String user, String projectName) {
        String uri = "http://localhost:8082/api/v1/projects/" + user + "/" + projectName;
        Project p = new Project();
        Project res = restTemplate.postForObject(uri, p, Project.class);
        return res;
    }
}
