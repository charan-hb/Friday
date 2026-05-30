class Control7
 {
    public static void main(String[] args)
     {
       int a=5000;
       int b=1500;
       int m=1000;
      if(b>m) 
      {
       if(a<b)
        {
          System.out.println("withdraw");
        }
       else
        {
          System.out.println("insufficient balance");
        }
       }
     else
       {
        System.out.println("minimum balance");
       }
     }
  }