package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner
{
    @Autowired
    ProjectRepository repo;

    @Override
    public void run(String... args) throws Exception
    {
        // INSERT
        Project p = new Project("AI Project","Machine Learning System",new Date(),"Active");

        repo.save(p);

        System.out.println("Project Inserted");

        // VIEW BY ID
        int id = 1;

        Project pr = repo.findById(id).orElse(null);

        if(pr!=null)
        {
            System.out.println("Project ID:"+pr.getId());
            System.out.println("Project Name:"+pr.getName());
            System.out.println("Description:"+pr.getDescription());
            System.out.println("Status:"+pr.getStatus());
        }
        else
        {
            System.out.println("Project Not Found");
        }
    }
}