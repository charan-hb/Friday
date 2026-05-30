class Sample3
{
int a=10;
}
class Demo3 extends Sample3
{
  void test()
{
   System.out.println("hi");
}
}
class tester extends Sample3
{
    void man()
{
   System.out.println("hi");
} 
}
class Mai10
{
    public static void main(String[] args)
  
{
      tester d1=new tester();
      System.out.println(d1.a);
      d1.man();
	  Demo3 d2=new Demo3();
	      d2.test();
}
}