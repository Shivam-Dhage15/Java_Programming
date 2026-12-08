/////////////////////////////////////////////////////////////////////
// 
//  Accept one character from user and check whether that character
//  is vowel or not.
//  
//////////////////////////////////////////////////////////////////////

/////////////////////////////////////////////////////////////
//  Class Name :     Check
//  Function Name :  CheckVowel
//  Input :          charachter
//  Output :         charachter
//  Description :    Check whether character is vowel or not
//  Date :           24/11/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////

import java.util.Scanner;

class Check
{
    private char cValue;

    public Check(char chh)
    {
        cValue = chh;
    }

    public boolean CheckVowel()
    {
        if(cValue == 'a' || cValue == 'e' || cValue == 'i' || cValue == 'o' || cValue == 'u')
    {
        return true;
    }
    else if(cValue == 'A' || cValue == 'E' || cValue == 'I' || cValue == 'O' || cValue == 'U')
    {
        return true;
    }
    else
    {
        return false;
    }
    }

}

class Program3_5
{
    public static void main(String A[])
    {
        char ch = '\0';
        boolean bRet = false;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Character");
        ch = scanner.next().charAt(ch);

        Check check = new Check(ch);

        bRet = check.CheckVowel();

        if(bRet == true)
        {
            System.out.println("It is Vowl");
        }
        else 
        {
            System.out.println("It is not a vowel");
        }

        check = null;

        System.gc();

    }
}