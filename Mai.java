class Sample3
{
int a=10;
}
class Demo3 extends Sample3
{
  void test()
  {
{
   System.out.println("hi");
}
}
}
class Mai
{
    public static void main(String[] args)
  
{
      Demo3 d1=new Demo3();
      System.out.println(d1.a);
      d1.test();
}
}