class Count2
 {
   public static void main(String[] args)
	 {   
           print(1,6);
        }
    static void print(int start,int end)
     {
       int count=0;
       int count2=0;
       for(int i=end;i>=start;i--)
       { if(i%2==0)
         count++;
	 else
	 count2++;
       }
          System.out.println("even="+count+"  odd="+count2);
       }
     }
