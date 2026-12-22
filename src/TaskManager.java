import java.util.HashMap;
import java.util.Map;

public class TaskManager {
    private Map<Integer, Project> projects = new HashMap<>();
    private Map<Integer, User> users = new HashMap<>();

    private int nextUserId = 1;
    private int nextProjectId = 1;

    public int getNextUserId() {
        return nextUserId;
    }

    public int getNextProjectId() {
        return nextProjectId;
    }
}
