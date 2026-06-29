package org.example.student.Service;

import org.example.student.entity.StdEntity;
import org.example.student.repo.Stdrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
    public class StdService {
        @Autowired
        private Stdrepo repo;

        public StdEntity toStore(StdEntity s) {
            if (s.getAge() > 0) {
                return repo.save(s);
            }
            return null;
        }
        public List<StdEntity> getAll()
        {
            return repo.findAll();

        }
    }
