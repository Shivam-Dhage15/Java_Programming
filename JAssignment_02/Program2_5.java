/////////////////////////////////////////////////////////////
//  Class Name  :    Check
//  Function Name :  CheckEven
//  Input :          integer
//  Output :         integer
//  Description :    Check whether number is even or odd
//  Date :           07/12/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////

import java.util.Scanner;

class Check
{
    private int iNo;

    public Check(int A)
    {
        iNo = A;
    }

    public boolean CheckEven()
    {
        if(iNo % 2 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

class Program2_5
{
    public static void main(String A[])
    {
        int iValue = 0;
        boolean bRet = false;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        iValue = scanner.nextInt();

        Check check = new Check(iValue);

        bRet = check.CheckEven();

        if(bRet == true)
        {
            System.out.println(iValue + "It is Even Number");
        }
        else
        {
            System.out.println(iValue + "It is an Odd Number");
        }
    }
}