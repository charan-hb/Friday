class Count
 {
   public static void main(String[] args)
	 {   
           print(1,6);
        }
    static void print(int start,int end)
     {
       int count=0;
       for(int i=end;i>=start;i--)
       {
         count++;
       }
          System.out.println(count);
       }
     }
