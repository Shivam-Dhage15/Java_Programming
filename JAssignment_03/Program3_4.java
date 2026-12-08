////////////////////////////////////////////////////////
//  Accept one character from user and convert it into 
//  another Case.
////////////////////////////////////////////////////////

/// ////////////////////////////////////////////////////////
//  Class Name :     Display
//  Function Name :  DisplayConvert
//  Input :          charachter
//  Output :         charachter
//  Description :    Print upper Case 
//  Date :           24/11/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////

import java.util.Scanner;

class Display
{   
    private char ch;

    public Display(char cha)
    {
        ch = cha;
    }

    public void DisplayConvert()
    {
        if(ch >= 'a' && ch <= 'z')
        {
           System.out.println((char)('A' + (ch - 'a')));
        }
        else
        {
            System.out.println("Invalid Output");
        }
    }
}

class Program3_4
{
    public static void main(String A[])
    {
        char ch = '\0';

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Character : ");
        ch = scanner.nextLine().charAt(ch);

        Display display = new Display(ch);

        display.DisplayConvert();

        display = null;

        System.gc();

    }
}
