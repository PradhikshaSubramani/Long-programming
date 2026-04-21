package com.example.travelprotectionsystem.controller;

import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.travelprotectionsystem.model.*;
import com.example.travelprotectionsystem.repository.*;

import java.util.List;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/claims")

public class ClaimController {

    @Autowired
    private ClaimRepository claimRepo;

    @Autowired
    private ClaimDetailsRepository detailsRepo;

    @Autowired
    private PaymentRepository paymentRepo;

    /* STEP 1 */
    @GetMapping("/all")

    public List<Claim> getAllClaims() {

        return claimRepo.findAll();

    }

    @PostMapping("/create")

    public Claim createClaim(
            @RequestBody Claim claim
    ) {

        String today =
                java.time.LocalDate
                        .now()
                        .toString();

        claim.setCreatedDate(today);
        claim.setStatus("Pending");
        return claimRepo.save(claim);

    }

    /* STEP 2 */

    @PostMapping("/details")

    public ClaimDetails saveDetails(
            @RequestBody ClaimDetails details
    ) {

        return detailsRepo.save(details);

    }

    /* STEP 3 */

    @PostMapping("/payment")

    public Payment savePayment(
            @RequestBody Payment payment
    ) {

        return paymentRepo.save(payment);

    }

}