class student {
    String name;
    int age;
    int marks;
    student(String n,int a,int b){
        name=n;
        age=a;
        marks=b;
    }
    void display(){
        System.out.println("name:"+name);
        System.out.println(age);
        System.out.println(marks);
        

    }

        public static void main(String[] args) {
        student s1=new student("radhik sapalapalli",19,99);
        s1.display();

        
            
        
        
    }
    
}
