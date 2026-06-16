package com.biraj.volunteer.services;

import com.biraj.volunteer.entry.Volunteer;
import com.biraj.volunteer.repository.VolunteerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VolunteerService {
    @Autowired
    VolunteerRepository volunteerRepository;

    public void saveVolunteer(Volunteer volunteer){
        volunteer.setDate(LocalDateTime.now());
        volunteerRepository.save(volunteer);
    }
    public List<Volunteer> getAll(){
        return volunteerRepository.findAll();
    }
    public Optional<Volunteer> findById(String id){
        return volunteerRepository.findById(id);

    }
    public void deleteById(String id){
        volunteerRepository.deleteById(id);
    }
}
