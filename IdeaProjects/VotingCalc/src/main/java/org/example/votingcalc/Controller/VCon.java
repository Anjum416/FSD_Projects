package org.example.VotingCalc.Controller;

import org.example.votingcalc.Entity.Ventity;
import org.example.votingcalc.Service.VService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VCon {
    @Autowired
    private VService ser;

    @PostMapping("/add")
    public Ventity add(@RequestBody Ventity v)
    {
        return ser.storeData(v);
    }

}