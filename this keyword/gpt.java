import java.lang.*;
    class gpt {
    int id;
    char name;
 
    // Constructor
    gpt(int id, char name) {
        this.id = 15;       // refers to instance variable
        this.name='r';   // refers to instance variable
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        gpt s1 = new gpt(14,'r');
        s1.display();
    }
}

    

