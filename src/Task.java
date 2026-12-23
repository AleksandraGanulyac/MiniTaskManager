public class Task {
    Project project;
    private int id;
    private String title;
    private String description; // описание
    private TaskStatus status;
    private User assigner;//исполнитель

    Task(Project project, String title, String description){
        this.project = project;
        this.title = title;
        this.description = description;
        id = project.getNextTaskId();
        status = TaskStatus.TODO;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public User getAssigner() {
        return assigner;
    }

    public void changeStatus(TaskStatus newStatus){
        status = newStatus;
    }

    public void setAssigner(User user){
        if(assigner != null){
            System.out.println("Исполнитель уже назначен");
            return;
        }
        assigner = user;
    }

    public void displayInfo(){
        System.out.println("ID: " + id + " Title: " + title + " Description: " + description + " Status: " + status + " assigner: " + assigner);
    }
}
