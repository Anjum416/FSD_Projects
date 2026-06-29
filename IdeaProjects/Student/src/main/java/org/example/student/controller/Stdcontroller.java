package org.example.student.controller;

import org.example.student.Service.StdService;
import org.example.student.entity.StdEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Stdcontroller {
        @Autowired
        private StdService ser;

        @PostMapping("/get")
        public StdEntity add(@RequestBody StdEntity s)
        {
            return ser.toStore(s);
        }
    @GetMapping("/getAll")
    public List< StdEntity> getAll()
    {
        return ser.getAll();
    }

    }

