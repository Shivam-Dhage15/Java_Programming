/////////////////////////////////////////////////////////////
//  Class Name    :  Display
//  Function Name :  show
//  Input :          Taking Integer input from user
//  Output :         Print either Hello or Demo based on condition
//  Description :    Perform Selection using if else
//  Date :           23/11/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////


import java.util.Scanner;

class Display
{
    private int iNo;

    public Display(int A)
    {
        iNo = A;
    }

    public boolean Show()
    {
        if(iNo < 10)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

class Program2_3
{
    public static void main(String A[])
    {
        int iValue = 0;
        boolean bRet = false;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Number :");
        iValue = scanner.nextInt();

        Display display = new Display(iValue);

        bRet = display.Show();

        if(bRet == true)
        {
            System.out.println("Hello");
        }
        else
        {
            System.out.println("Demo");
        }



    }
}