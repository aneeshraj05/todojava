    import java.util.ArrayList;
    import java.util.List;
    import java.util.Scanner;

    class Todo{

        String title;
        boolean isCompleted;
        public Todo(String title){
            this.title=title;
            this.isCompleted=false;
        }



    }
    class TodoApp{
        private List<Todo> tasks;
        public TodoApp(){
            tasks=new ArrayList<>();
        }
        public void addTask(String title){
            tasks.add(new Todo(title));
            System.out.println("Task Added");
        }
        public void deleteTask(int index){
            if(index >= 0 && index < tasks.size()){
                tasks.remove(index);
                System.out.println("Task deleted successfully");
            } else {
                System.out.println("Invalid index");
            }
        }
        public void completed(int index){
            if(index >= 0 && index < tasks.size()){
                tasks.get(index).isCompleted = true;
                System.out.println("Task marked completed");
            } else {
                System.out.println("Invalid index");
            }      }

        public void listTask(){
            if(tasks.size()==0){
                System.out.println("no Tasks");
            }
            for(int i=0;i<tasks.size();i++){
                Todo t=tasks.get(i);
                System.out.println(t.title + " " + "[" +(t.isCompleted?" Done" :" pending") + "]");

            }
            return;
        }

    }
    public class TOD {






        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);

            TodoApp app=new TodoApp();
            while(true){
                System.out.println("\n1. Add Task");
                System.out.println("2. Delete Task");
                System.out.println("3. List Task");
                System.out.println("4. Mark Completed");

                int choice =sc.nextInt();
                sc.nextLine();

                switch(choice){
                    case 1:
                        System.out.println("Enter Task");
                        String title=sc.nextLine();
                        app.addTask(title);
                        break;
                    case 2:
                        System.out.println("Enter Task no to Delete");
                        int index=sc.nextInt();
                        sc.nextLine(); // ✅ added

                        app.deleteTask(index);
                        break;
                    case 3:

                        app.listTask();
                        break;
                    case 4:
                        System.out.println("Task no u completed");
                        int ind=sc.nextInt();
                        sc.nextLine(); // ✅ added

                        app.completed(ind);
                        break;
                }

            }


        }
    }
