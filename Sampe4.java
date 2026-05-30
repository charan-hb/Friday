class Sampe4
 {
   public static void main(String[] args)
	 {   
           sum(1,6);
        }
    static void sum(int start,int end)
     {
       int sum=0;
       for(int i=start;i<=end;i++)
       {  
          if(i%2==0)
	  {
          sum=sum+i;
       }
         
    }
	 System.out.println(sum);
 }
 }