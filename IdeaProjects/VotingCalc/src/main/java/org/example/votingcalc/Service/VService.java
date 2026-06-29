package org.example.votingcalc.Service;

import org.example.votingcalc.repo.VRepo;
import org.example.votingcalc.Entity.Ventity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class VService {

    @Autowired
    private VRepo repo;

    public Ventity storeData(Ventity v)
    {
        if(v.getAge()>=0)
        {
            v.setEligible(true);
        }
        return repo.save(v);
    }

}