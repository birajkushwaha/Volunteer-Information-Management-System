package com.biraj.volunteer.repository;

import com.biraj.volunteer.entry.Volunteer;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VolunteerRepository extends MongoRepository<Volunteer, String> {
}
