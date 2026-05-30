class Product4
 {
   public static void main(String[] args)
	 {   
           print(1,6);
        }
    static void print(int start,int end)
     {
       int p=1;
       for(int i=end;i>=start;i--)
       {
         if(i%2==0)
         p=p*i;
       }
          System.out.println(p);
       }
     }
