package ServiceImpl;

import DataBaza.DataBaza;
import Models.Group;
import Service.GroupService;

import java.util.List;

public class GroupServiceImpl implements GroupService {

    @Override
    public List<Group> addGroup(List<Group> group) {
        DataBaza.groups.addAll(group);
        return group;
    }

    @Override
    public Group getGroupByName(String name) {
        for (Group g : DataBaza.groups){
            if(g.getName().equalsIgnoreCase(name)){
                return g;
            }
        }
        System.out.println("Группа с именем '" + name + "' не найдена!");
        return null;
    }

    @Override
    public Group updateGroupName(String newName) {
        for(int i = 0; i < DataBaza.groups.size(); i++){
            Group group = DataBaza.groups.get(i);
            if(group.getName().equalsIgnoreCase(newName)){
                group.setName(newName);
                return group;
            }
        }
        return null;
    }

    @Override
    public List<Group> getAllGroups() {
        return DataBaza.groups;
    }

    @Override
    public Group deleteGroup(String name) {
        boolean delete = DataBaza.groups.removeIf(group -> group.getName().equalsIgnoreCase(name));
        if(delete){
            System.out.println("Группа с именем " + name + " удалён!");
        }else {
            System.out.println("Группа с таким именем не найдено!");
        }
        return null;
    }
}