import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Project {
    private int id;
    private String name;
    private String description;
    private List <Task> tasks = new ArrayList<>();

    private int nextTaskId = 1;

    public int getNextTaskId() {
        return nextTaskId;
    }

    public void addTask(String title,String description){
        tasks.add(new Task(this, title, description));
        nextTaskId++;
    }

    public void removeTask(int ID){
        Iterator<Task> task = tasks.iterator();
        while(task.hasNext()){
            Task nowTask = task.next();
            if(nowTask.getId() == ID){
                task.remove();
            }
        }
    }

    public Task findTask(int id){
        for(Task task: tasks){
            if(task.getId() == id){
                return task;
            }
        }
        return null;
    }

    public void allTask(){
        for(Task task : tasks){
            task.displayInfo();
        }
    }

    public void statusFilter(TaskStatus taskStatus){
        for(Task task : tasks){
            if(task.getStatus() == taskStatus){
                task.displayInfo();
            }
        }
    }
}
