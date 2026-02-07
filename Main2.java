class Counter{
    //static variable
    static int num=546;
    //try to increase the number by 2
    void increment(){
        num=num/2;
    }
    public static void main(String[] args) {
        //create 3 objects 
        Counter obj1=new Counter();
        Counter obj2=new Counter();
        Counter obj3=new Counter();
        Counter obj4=new Counter();
        Counter obj5=new Counter();
        //execute my method 3 lines
        obj1.increment();
        obj2.increment();
        obj3.increment();
        obj4.increment();
        obj5.increment();
        //run all the objects
        System.out.println(obj1.num);
        System.out.println(obj2.num);
        System.out.println(obj3.num);
        System.out.println(obj4.num);
        System.out.println(obj5.num);
    }
}