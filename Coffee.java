class Coffee
 {
   static void bill(int cofy_qut)
    {
       int cofy_price=12;
       int total=cofy_qut*cofy_price;
       System.out.println(total);
    }
    public static void main(String[] args)
     {
       bill(12);
       bill(2);
     }
  }