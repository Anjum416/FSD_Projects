package org.example.student.repo;

import org.example.student.entity.StdEntity;
import org.springframework.data.jpa.repository.JpaRepository;


    public interface Stdrepo extends JpaRepository<StdEntity,Integer> {
}
