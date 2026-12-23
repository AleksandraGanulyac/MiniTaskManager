import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        boolean work = true;
        while(work){
            int choice = 0;
            boolean valid = false;
            System.out.println("================================");
            System.out.println("          TASK MANAGER");
            System.out.println("================================");
            System.out.println();
            System.out.println("1. Create project");
            System.out.println("2. Показать все проекты");
            System.out.println("3. Открыть проект");
            System.out.println("4. Найти задачу");
            System.out.println("5. Фильтр заданий по статусу");
            System.out.println("6. Удалить проект");
            System.out.println("7. Создать пользователя");
            System.out.println("8. Показать всех пользователей");
            System.out.println("9. Найти пользователя");
            System.out.println("10. Удалить пользователя");
            System.out.println("0. Exit");
            System.out.println();
            System.out.print("Select option: ");

            while(!valid){
                try{
                    choice = Integer.parseInt(scanner.nextLine());

                    valid = true;
                }catch (Exception e){
                    System.out.println("Ошибка! Попробуйте снова!");

                }
            }

            switch (choice){
                case 1 -> createProject(scanner, taskManager);
                case 2 -> taskManager.allProjects();
                //Лень дописывать
                //Лень дописывать
                //Лень дописывать
                case 6 -> removeProject(scanner, taskManager);
                case 7 -> createUser(scanner, taskManager);
                case 8 -> taskManager.allUser();
                case 9 -> findUser(scanner, taskManager);
                case 10 -> removeUser(scanner, taskManager);
                case 0 -> work = false;
            }

        }


    }

    //Создать проект
    public static void createProject(Scanner scanner, TaskManager taskManager){

        boolean titleValid = false;
        String title = null;
        boolean descriptionValid = false;
        String description = null;

        System.out.print("Project name: ");
        while(!titleValid){
            try{
                title = scanner.nextLine();
                titleValid = true;
            }catch (Exception e){
                System.out.println("Ошибка! Попробуйте снова!");
            }
        }

        while(!descriptionValid){
            try{
                description = scanner.nextLine();
                descriptionValid = true;
            }catch (Exception e){
                System.out.println("Ошибка! Попробуйте снова!");
            }
        }

        taskManager.addProject(title, description);

    }

    public static void removeUser(Scanner scanner, TaskManager taskManager){
        boolean valid = false;
        int id = 0;

        System.out.println("Введите ID пользователя: ");

        while(!valid){
            try{
                id = scanner.nextInt();
                valid = true;
            }catch (Exception e){
                System.out.println("Ошибка! Попробуйте снова!");
            }
        }

        taskManager.removeUser(id);
    }

    public static void findUser(Scanner scanner, TaskManager taskManager){
        boolean valid = false;
        int id = 0;

        System.out.println("Введите ID пользователя: ");

        while(!valid){
            try{
                id = scanner.nextInt();
                valid = true;
            }catch (Exception e){
                System.out.println("Ошибка! Попробуйте снова!");
                scanner.nextLine();
            }
        }
        System.out.println(taskManager.findUser(id).displayInfo());

    }


    public static void createUser(Scanner scanner, TaskManager taskManager){
        String name = null;
        String email = null;
        boolean nameValid = false;
        boolean emailValid = false;

        while(!nameValid){
            try{
                name = scanner.nextLine();
                nameValid = true;
            }catch (Exception e){
                System.out.println("Ошибка! Попробуйте снова!");
            }
        }

        System.out.println("Введите email: ");
        while(!emailValid){
            try{
                email = scanner.nextLine();
                emailValid = true;
            }catch (Exception e){
                System.out.println("Ошибка! Попробуйте снова!");
            }
        }

        taskManager.createUser(name, email);
    }

    public static void removeProject(Scanner scanner, TaskManager taskManager){
        boolean valid = false;
        int id = 0;
        System.out.println("Введите ID пользователя: ");

        while(!valid){
            try{
                id = scanner.nextInt();
                valid = true;
            }catch (Exception e){
                System.out.println("Ошибка! Попробуйте снова!");
                scanner.nextLine();
            }
        }

        taskManager.removeProject(id);
    }
}
