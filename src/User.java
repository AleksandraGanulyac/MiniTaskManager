public class User {
    TaskManager taskManager;
    private int id;
    private String name;
    private String email;

    User(String name, String email, TaskManager taskManager){
        this.taskManager = taskManager;
        this.name = name;
        this.email = email;
        id = taskManager.getNextUserId();
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String displayInfo(){
        return "ID: " + id + " Name: " + name + " Email: " + email;
    }
}
