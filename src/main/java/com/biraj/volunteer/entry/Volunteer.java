package com.biraj.volunteer.entry;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "volunteer")

@Data
@NoArgsConstructor
public class Volunteer {
    @Id
    private String id;
    private String name;      // volunteer's full name
    private String email;     // for login + contact
    private String password;  // for authentication
    private String phone;     // contact number
    private String city;  //location
    private String skills;     // what they can do
                                 // "teaching, coding, driving"
    private String joinDate;   // when they joined
    private String role;       // "ADMIN" or "VOLUNTEER"
    private LocalDateTime date;

}
