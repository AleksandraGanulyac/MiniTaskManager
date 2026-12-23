import java.util.HashMap;
import java.util.List;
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

    public void addProject(String name, String description){
        projects.put(nextProjectId, new Project(name, description, this));
        nextProjectId++;
    }

    public void removeProject(int id){
        projects.remove(id);
    }

    public Project searchProjects(int id){
        return projects.get(id);
    }

    public void allProjects(){
        for(Map.Entry<Integer, Project> entry : projects.entrySet()){
            Project project = entry.getValue();
            System.out.println("ID: " + entry.getKey() + project.projectDisplayInfo());
        }
    }

    public void getTask(int projectId, int taskID){
        for(Map.Entry<Integer, Project> entry : projects.entrySet()){
            if(projectId == entry.getKey()){
                Project project = entry.getValue();
                List<Task> tasks = project.getTasks();
                for(Task task : tasks){
                    if(task.getId() == taskID){
                        task.displayInfo();
                    }
                }
            }
        }
    }

    public void addTaskSelectProject(int projectId, String title, String description){
        Project project = projects.get(projectId);

        project.addTask(title, description);
    }

    public void removeTask(int projectId, int taskId){
        Project project = projects.get(projectId);

        project.removeTask(taskId);
    }

    public void setAssigner(int projectID, int taskID,int userId){
        if (projects.get(projectID) == null){
            System.out.println("Проект не найден");
            return;
        }
        Project project = projects.get(projectID);

        if(project.findTask(taskID) == null){
            System.out.println("Задача не найдена");
            return;
        }
        Task task = project.findTask(taskID);

        task.setAssigner(users.get(userId));
    }

    public void changeTaskStatus(int projectID, int taskID, TaskStatus newStatus){
        Project project = projects.get(projectID);

        Task task = project.findTask(taskID);

        task.changeStatus(newStatus);
    }

    public void statusFilte(TaskStatus taskStatus){
        for(Map.Entry<Integer, Project> entry : projects.entrySet()){
            Project project = entry.getValue();
             project.statusFilter(taskStatus);
        }
    }

    //Добавить пользователя
    public void createUser(String name, String email){
        users.put(nextUserId, new User(name, email, this));
        nextUserId++;
    }

    //Найти пользователя
    public User findUser(int id){
        return users.get(id);
    }


    //Показать всех пользователей
    public void allUser(){
        for(Map.Entry<Integer, User> enter : users.entrySet()){
            System.out.println(enter.getValue().displayInfo());
        }
    }

    public void removeUser(int id){
        users.remove(id);
    }

    public void getAssigner(int projectId, int taskId){
        if (projects.get(projectId) == null){
            System.out.println("Проект не найден");
            return;
        }
        Project project = projects.get(projectId);

        Task task = project.findTask(taskId);


        User user = task.getAssigner();
        if(user == null){
            System.out.println("Пользователь не найден");
            return;
        }
        user.displayInfo();
    }
}
