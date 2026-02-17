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
interface animal{
    void eat();
    void sleep();

}
interface bird{
    void fly();
}
class eagle implements bird,animal{
    public void fly(){
        System.out.println("Eagle can fly");
    }
    public void eat(){
        System.out.println("Eagle eats meat");
    }
    public void sleep(){
        System.out.println("Eagle sleeps at night");
    }
}
class inheritance{
    public static void main(String args[]){
        child c1 = new child();
        c1.display();
        eagle e1 = new eagle();
        e1.fly();
        System.out.println("Comparison result: " + e1.equals(c1));

    }
}