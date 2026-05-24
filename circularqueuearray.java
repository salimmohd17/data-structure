import java.util.Scanner;

class circularqueuearray{
    int top=-1;
    int front=-1;
    int count=0;
    int size;
    int[]circularqueuearray;
    circularqueuearray(int size){
        this.size=size;
        circularqueuearray= new int[size];
    }
    void push(int value){
        if((top+1)%size==front){System.out.println("Queue is full");}
        else{ if (front==-1)front=0;
            top=(top+1)%size;
            circularqueuearray[top]=value;
            count++;
        }
    }
    void pop(){
        if(front==-1){
            System.out.println("empty queue");
        }
        else{
            if(front==top){
                front=top=-1;
            }
            else{
                front=(front+1)%size;
                count--;
            }
            
            }
        }
        void display(){
            if(front==-1){System.out.println("empty queue");}
            System.out.println("elements");
          
            while(front!=top){
                System.out.print(circularqueuearray[front]+",");
                front=(front+1)%size;
            }
            if(front!=-1){
                System.out.print(circularqueuearray[top]);
            }
            System.out.println();
        }
         public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter size:");
        int size = input.nextInt();

        circularqueuearray s = new circularqueuearray(size);

        int choice;
        do {
            System.out.println("Choose operations:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            choice = input.nextInt();

           switch (choice) {
                case 1:
                    System.out.println("Enter a value to add:");
                    int value = input.nextInt();
                    s.push(value);
                    break;
                case 2:
                    s.pop();
                    break;
                case 3:
                    s.display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);

        input.close();
    }

    } 
    