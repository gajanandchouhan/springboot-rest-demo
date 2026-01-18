package com.gc.meetup.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class GroupRepositoryImpl implements GroupRepository {
    private List<Group> groups = new ArrayList<>();
    
    public GroupRepositoryImpl() {
        groups.add(new Group(1L, "Java Enthusiasts", "A group for Java developers", "Alice", java.time.LocalDate.now()));
        groups.add(new Group(2L, "Spring Boot Fans", "Discussing all things Spring Boot", "Bob", java.time.LocalDate.now()));
        groups.add(new Group(3L, "Microservices Architects", "Designing microservices architectures", "Charlie", java.time.LocalDate.now()));
    }
    
    @Override
    public List<Group> findAll() {
        return new ArrayList<>(groups);
    }
    
    @Override
    public Optional<Group> findById(Long id) {
        return groups.stream()
                     .filter(g -> g.id().equals(id))
                     .findFirst();
    }
    
    @Override
    public Group save(Group group) {
        groups.removeIf(g -> g.id().equals(group.id()));
        groups.add(group);
        return group;
    }
    
    @Override
    public void delete(Group group) {
        groups.remove(group);
    }
    
    @Override
    public Long getNextId() {
        return groups.stream()
                     .mapToLong(Group::id)
                     .max()
                     .orElse(0L) + 1;
    }
}
