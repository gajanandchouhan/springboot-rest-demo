package com.gc.meetup.group;

import java.util.List;
import java.util.Optional;

public interface GroupService {
    List<Group> getAllGroups();
    Optional<Group> getGroupById(Long id);
    Group createGroup(Group group);
    Group updateGroup(Long id, Group group);
    void deleteGroup(Long id);
}
