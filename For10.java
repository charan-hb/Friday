class For10
 {
   public static void main(String[] args)
	 {   
           print(1,6);
        }
    static void print(int start,int end)
     {
       for(int i=end;i>=start;i--)
       {
          if(i%2!=0)
	   {
             System.out.println(i);
	    }
       }
     }
 }