class Demo
 {
    void area()
      {
         int w=10;
         int h=10;
         int area=w*h;
         System.out.println("area="+area);
      }
 }
 class Rectangle
 {
 
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
		 Demo Area=new Demo();
         Area.area();
         System.out.println("--Mainend--");
     }
     
  }