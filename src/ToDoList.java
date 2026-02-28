import java.util.ArrayList;
import java.util.Scanner;
//-------------------------------
class Task{
    String name;
    String priority;
    Task (String name,String priority){
        this.name=name;
        this.priority=priority;
    }
    public String toString(){
        return name + "  priority : "+priority;
    }
}
public class ToDoList {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        ArrayList<Task>tasks=new ArrayList<>();
        int choice;
        do{
            System.out.println("TO DO LIST");
            System.out.println("-----------------------");
            System.out.println("1.ADD TASK");
            System.out.println("2.VIEW TASKS");
            System.out.println("3.REMOVE TASK");
            System.out.println("4.EXIT");
            System.out.print("CHOOSE : ");

            choice=input.nextInt();
            input.nextLine();
            switch (choice){
                case 1:
                    System.out.print("PLS ENTER TASK : ");
                    String name=input.nextLine();
                    System.out.print("ENTER PRIORITY (HIGH/MEDIUM/LOW) : ");
                    String priority=input.nextLine();
                    if(!priority.equalsIgnoreCase("HIGH")&&
                        !priority.equalsIgnoreCase("MEDIUM")&&
                        !priority.equalsIgnoreCase("LOW")){
                        System.out.println("INVALID PRIORITY ! SETTING TO LOW BY DEFAULT.");
                        priority="LOW";
                    }
                    Task newTask = new Task(name,priority);
                    tasks.add(newTask);
                    System.out.println("TASK ADDED");
                    System.out.println("----------------------------------");
                    break;
                case 2:
                    if(tasks.isEmpty()){
                        System.out.println("NO TASKS YET");
                    }else{
                        for(int i=0;i<tasks.size();i++){
                            System.out.println((i+1)+"."+tasks.get(i));
                        }
                    }break;
                case 3:
                    System.out.print("ENTER TASK NUMBER TO REMOVE : ");
                    int index =input.nextInt();
                    if(index>0&&index<=tasks.size()){
                        tasks.remove(index-1);
                        System.out.println("TASK REMOVED ");
                    }else{
                        System.out.println("INVALID NUMBER .");
                    } break;
                case 4:
                    System.out.println("DONE");
                    break;
                default:System.out.println("INVALID CHOICE ! ");

            }
        }while (choice!=4);
        input.close();
    }
}
