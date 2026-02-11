class parent{
    int age;
    void display(){
        age=15;
    System.out.println("The age is: " + age);
    }
}
class child extends parent{
    void display(){
        super.display();
        System.out.println("The age is: " + age);
    }
}
class inheritance{
    public static void main(String args[]){
        child c1 = new child();
        c1.display();
    }
}