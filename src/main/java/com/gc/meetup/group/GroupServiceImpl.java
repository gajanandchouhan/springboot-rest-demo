package com.gc.meetup.group;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GroupServiceImpl implements GroupService {
    
    @Autowired
    private GroupRepository groupRepository;
    
    @Override
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }
    
    @Override
    public Optional<Group> getGroupById(Long id) {
        return groupRepository.findById(id);
    }
    
    @Override
    public Group createGroup(Group group) {
        Long newId = groupRepository.getNextId();
        Group newGroup = new Group(newId, group.name(), group.description(), group.orgniser(), LocalDate.now());
        return groupRepository.save(newGroup);
    }
    
    @Override
    public Group updateGroup(Long id, Group group) {
        var existingGroup = groupRepository.findById(id);
        if (existingGroup.isPresent()) {
            Group updatedGroup = new Group(id, group.name(), group.description(), group.orgniser(), existingGroup.get().cratedDate());
            return groupRepository.save(updatedGroup);
        }
        throw new GroupNotFoundException("Group not found with id: " + id);
    }
    
    @Override
    public void deleteGroup(Long id) {
        var existingGroup = groupRepository.findById(id);
        if (existingGroup.isPresent()) {
            groupRepository.delete(existingGroup.get());
        } else {
            throw new GroupNotFoundException("Group not found with id: " + id);
        }
    }
}
