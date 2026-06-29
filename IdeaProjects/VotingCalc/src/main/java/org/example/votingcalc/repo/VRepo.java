package org.example.votingcalc.repo;

import org.example.votingcalc.Entity.Ventity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VRepo  extends JpaRepository<Ventity,Integer> {
}
