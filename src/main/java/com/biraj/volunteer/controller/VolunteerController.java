package com.biraj.volunteer.controller;

import com.biraj.volunteer.entry.Volunteer;
import com.biraj.volunteer.services.VolunteerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/volunteer")
public class VolunteerController {
    @Autowired
    VolunteerService volunteerServices;

    @PostMapping
    public ResponseEntity<Volunteer> CreateEntry(@RequestBody Volunteer volunteer){
        volunteerServices.saveVolunteer(volunteer);
        return new ResponseEntity<>(volunteer,HttpStatus.CREATED);
    }
    @GetMapping
    public List<Volunteer> getAll(){
      return   volunteerServices.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Volunteer> getById(@PathVariable String id){
        Optional<Volunteer> volunteer = volunteerServices.findById(id);
        if(volunteer.isEmpty()){
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(volunteer.get(),HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Volunteer> updateById(@PathVariable String id, @RequestBody Volunteer volunteer){
        Optional<Volunteer> old = volunteerServices.findById(id);
        if(old.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Volunteer oldVolunteer = old.get();
        oldVolunteer.setName(volunteer.getName());
        oldVolunteer.setEmail(volunteer.getEmail());
        oldVolunteer.setPhone(volunteer.getPhone());
        oldVolunteer.setCity(volunteer.getCity());
        oldVolunteer.setSkills(volunteer.getSkills());

        volunteerServices.saveVolunteer(oldVolunteer);

        return new ResponseEntity<>(oldVolunteer, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public void deleteVolunteerById(@PathVariable String id){
        volunteerServices.deleteById(id);
    }

}
