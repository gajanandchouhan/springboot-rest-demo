package com.gc.meetup.group;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateGroupRequest {
    
    @NotBlank(message = "Group name is required")
    @Size(min = 3, max = 100, message = "Group name must be between 3 and 100 characters")
    private String name;
    
    @NotBlank(message = "Group description is required")
    @Size(min = 10, max = 500, message = "Description must be between 10 and 500 characters")
    private String description;
    
    @NotBlank(message = "Organiser name is required")
    @Size(min = 2, max = 50, message = "Organiser name must be between 2 and 50 characters")
    private String orgniser;
    
    // Constructors
    public CreateGroupRequest() {}
    
    public CreateGroupRequest(String name, String description, String orgniser) {
        this.name = name;
        this.description = description;
        this.orgniser = orgniser;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getOrgniser() {
        return orgniser;
    }
    
    public void setOrgniser(String orgniser) {
        this.orgniser = orgniser;
    }
}
