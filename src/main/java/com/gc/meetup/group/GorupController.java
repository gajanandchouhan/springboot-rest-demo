package com.gc.meetup.group;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/groups")
public class GorupController {

    @Autowired
    private GroupService groupService;

    
    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<Group>>> getAllGroups() {
        List<Group> groups = groupService.getAllGroups();
        ApiResponse<List<Group>> response = new ApiResponse<>(200, "Groups retrieved successfully", groups);
        return ResponseEntity.ok(response);      
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        var group = groupService.getGroupById(id);
        
        if (group.isEmpty()) {
            throw new GroupNotFoundException("Group not found with id: " + id);
        }
        
        ApiResponse<Group> response = new ApiResponse<>(200, "Group retrieved successfully", group.get());
        return ResponseEntity.ok(response);
    }
    

    @PostMapping("/")
    public ResponseEntity<ApiResponse<Group>> createGroup(@Valid @RequestBody CreateGroupRequest request) {
        Group newGroup = groupService.createGroup(
            new Group(null, request.getName(), request.getDescription(), request.getOrgniser(), null)
        );
        ApiResponse<Group> response = new ApiResponse<>(201, "Group created successfully", newGroup);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGroup(@PathVariable Long id, @RequestBody Group group) {
        Group updatedGroup = groupService.updateGroup(id, group);
        ApiResponse<Group> response = new ApiResponse<>(200, "Group updated successfully", updatedGroup);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGroup(@PathVariable Long id) {
        groupService.deleteGroup(id);
        return ResponseEntity.noContent().build();
    }
    
}
