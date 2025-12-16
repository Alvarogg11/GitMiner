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
    void getProjectGitLab() {
        Project p = service.getProjectGitLab("13083", "GitLabFoss", 2, 3, 4);
        assertEquals("https://gitlab.com/gitlab-org/gitlab-foss", p.getWebUrl());
        System.out.println(p);
    }
}