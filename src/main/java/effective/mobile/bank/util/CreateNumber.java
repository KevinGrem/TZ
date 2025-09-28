package effective.mobile.bank.util;

import java.util.Random;

public class CreateNumber
{
   public String CreateNumber()
   {
       String string1="";
       String string2="";
       String string3="";
       Random rand = new Random();
       for (int i = 0; i < 3; i++)
       {
           if(i==0)
           {string1=String.valueOf(rand.nextInt(1000,9999));}
           if(i==1)
           {string2=String.valueOf(rand.nextInt(1000,9999));}
           if(i==2)
           {string3=String.valueOf(rand.nextInt(1000,9999));}

       }
       String number = " "+string1+" "+ string2+" "+string3;
       System.out.println(number);
       return number;
   }

}
