package argparse;

import java.util.ArrayList;
import java.util.List;

public class Groups {
    
    private List<Group> groups;

    public Groups() {
        groups = new ArrayList<>();
    }

    public Group add(Group group) {
        groups.add(group);
        return group;
    }

    public Group add(String name, Policy policy, Argument ... arguments) {
        return add(new Group(name, policy, arguments));
    }

    public List<Group> get() {
        return groups;
    }

    public void checkPolicies() throws ParseException {
        for (Group group : groups) {
            group.checkPolicy();
        }
    }
}
