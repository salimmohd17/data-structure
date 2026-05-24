import java.util.Scanner;

class arraylinkedlist1{
    int [] data=new int[10];
    int [] next=new int[10];
    int head=-1;
    int free=0;

    public arraylinkedlist1(){
        for(int i=0;i<9;i++){
            next[i]=i+1;
        }
        next[9]=-1;
    }
    
    void insertbeginning(int value){
        if (free==-1){
            System.out.println("list is full");
            return;
        }
        int newNode=free;
        free=next[free];
        data[newNode]=value;
        next[newNode]=head;
        head=newNode; 
    }
    void insertatposition(int value,int position){
        if(free==-1){
            System.out.println("list is full");
            return;
        }
        int newnode=free;
        free=next[free];
        data[newnode]=value;
        if(position==1){
            next[newnode]=head;
            head=newnode;
            return;
        }
        int temp=head;
        for(int i=1;i<position-1 && temp!=-1;i++){
            temp=next[temp];
        }
        if(temp==-1){
            System.out.println("position out of range");
            return;
        }
        next[newnode]=next[temp];
        next[temp]=newnode;
    }
    void deletbegining() {
        if (head == -1) {
            System.out.println("List empty");
            return;
        }

        int temp = head;
        head = next[head];

        next[temp] = free;
        free = temp;
    }

    void deletatposition(int position){
        if(head==-1){
            System.out.println("empty list");
            return;
        }
        if(position==1){
            deletbegining();
            return;
        }
        int temp=head;
        for(int i=1;i<position-1 && next[temp]!=-1;i++){
            temp=next[temp];
        }
        int deletenode=next[temp];
        if(deletenode==-1){
            System.out.println("out of range");
            return;
        }
        next[temp]=next[deletenode];
        next[deletenode]=free;
        free=deletenode;
    }
    void display(){
        int temp=head;
        while(temp!=-1){
            System.out.print(data[temp]+",");
            temp=next[temp];
        }
        System.out.println("NULL");
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        arraylinkedlist1 list = new arraylinkedlist1();
        int choice, value, position;

        do {
            System.out.println("\n1.Insert Beginning");
            System.out.println("2.Insert Position");
            System.out.println("3.Delete Beginning");
            System.out.println("4.Delete Position");
            System.out.println("5.Display");
            System.out.println("6.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Value: ");
                    value = sc.nextInt();
                    list.insertbeginning(value);
                    break;

                case 2:
                    System.out.print("Value: ");
                    value = sc.nextInt();
                    System.out.print("Position: ");
                    position = sc.nextInt();
                    list.insertatposition(value, position);
                    break;

                case 3:
                    list.deletbegining();
                    break;

                case 4:
                    System.out.print("Position: ");
                    position = sc.nextInt();
                    list.deletatposition(position);
                    break;

                case 5:
                    list.display();
                    break;
            }
        } while (choice != 6);
    }

}