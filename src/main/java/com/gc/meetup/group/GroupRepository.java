package com.gc.meetup.group;

import java.util.List;
import java.util.Optional;

public interface GroupRepository {
    List<Group> findAll();
    Optional<Group> findById(Long id);
    Group save(Group group);
    void delete(Group group);
    Long getNextId();
}
