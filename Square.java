class Demo
 {
     void area()
      {
         int a=5;
         
         int area=a*a;
         System.out.println("area="+area);
      }
 }
 class Square
 {
 
    public static void main(String[] args)
     {
         System.out.println("--Mainstart--");
         Demo Area=new Demo();
		 Area.area();
         System.out.println("--Mainend--");
     }
     
  }