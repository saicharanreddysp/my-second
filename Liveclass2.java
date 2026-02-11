class Liveclass2 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println("The sum of a and b is: " + sum);
        calc c1 = new calc();
        calc c2 = new calc();   
        System.out.println("The count of objects created is: " + calc.count);
    }
}
class calc{
    static int count;
    {
        count++;
    }
    
    
    int add(int a,int b){
        return a+b;
    }
    int sub(int a,int b){
        return a-b;
    }
}