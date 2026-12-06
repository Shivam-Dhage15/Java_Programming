/////////////////////////////////////////////////////////////
//  Class Name :     Arithematic
//  function name :  CheckDivisible
//  Input :          Integer
//  Output :         Divisible or Not Divisible
//  Description :    Check whether number is divisible by 5 or not
//  Date :           23/10/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////

import java.util.Scanner;

class Arithematic
{
    private int iNo1;

    public Arithematic(int A)
    {
        iNo1 = A;
    }

    public boolean  CheckDivisible()
    {
        if(iNo1 % 5 == 0)
        {
            return true;
        }
        else
        { 
            return false;
        }
    }
}

class Program1_4
{
    public static void main(String A[])
        {
            int iValue = 0;
            boolean bRet = false;

            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter the Number : ");
            iValue = scanner.nextInt();

            Arithematic arithematic = new Arithematic(iValue);

            bRet = arithematic.CheckDivisible();

            if(bRet == true)
            {
                System.out.println("It is divisible by 5");
            }
            else
            { 
                System.out.println("It is not divisible by 5"); 
            }
        }
    
}