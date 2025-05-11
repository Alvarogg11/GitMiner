package aiss.gitminer.service;

import aiss.gitminer.model.Project;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProjectServiceTest {

    @Autowired
    ProjectService service;

    @Test
    void getProjectGitHub() {
        Project p  = service.getProjectGitHub("octocat", "Spoon-Knife", 2, 3,4);
        assertEquals("https://github.com/octocat/Spoon-Knife", p.getWebUrl());
        System.out.println(p);
    }
}