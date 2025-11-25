package Service;

import Models.Group;

import java.util.List;

public interface GroupService {
    List<Group> addGroup(List<Group> group);
    Group getGroupByName(String name);
    Group updateGroupName(String stEmail);
    List<Group> getAllGroups();
    Group deleteGroup(String name);
}
