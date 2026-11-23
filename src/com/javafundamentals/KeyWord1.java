
package com.javafundamentals;

public class KeyWord1 {

    static KeyWord1 d1 = new KeyWord1();
    static KeyWord1 d2 = new KeyWord1();
    static KeyWord1 d3 = new KeyWord1();
    static KeyWord1 d4 = new KeyWord1();

    // Customer details
    static long Account_number;
    String Holder_Name;
    long Mobile_Number;
    int Balance;
    String Branch;
    int Age;
    String Email;
    String Account_Type;
    String IFSC_Code;
    int Pin_Code;
    byte Gender_Code;
    byte Nominee_Age;
    short Branch_Code;
    boolean Is_Active;
    
  
    static void increment() {
    	Account_number++;
    }

    public static void main(String[] args) {

        setDetails();

    }

    static void setDetails() {

        // Customer 1
        Account_number = 1234567890L;
        d1.Holder_Name = "Pavan";
        d1.Mobile_Number = 8897937067L;
        d1.Balance = 10000;
        d1.Branch = "Medak";
        d1.Age = 22;
        d1.Email = "pavan@gmail.com";
        d1.Account_Type = "Savings";
        d1.IFSC_Code = "SBIN0001234";
        d1.Pin_Code = 502110;
        d1.Gender_Code = 1;
        d1.Nominee_Age = 45;
        d1.Branch_Code = 101;
        d1.Is_Active = true;

        // Customer 2
//        Account_number = 987654321L;
        d2.Holder_Name = "Devaa";
        d2.Mobile_Number = 8097937067L;
        d2.Balance = 100000;
        d2.Branch = "Medchal";
        d2.Age = 25;
        d2.Email = "devaa@gmail.com";
        d2.Account_Type = "Current";
        d2.IFSC_Code = "HDFC0001234";
        d2.Pin_Code = (short) 501401;
        d2.Gender_Code = 1;
        d2.Nominee_Age = 50;
        d2.Branch_Code = 102;
        d2.Is_Active = true;

        // Customer 3
//        Account_number = 1234567891L;
        d3.Holder_Name = "Raj";
        d3.Mobile_Number = 8897937068L;
        d3.Balance = 10;
        d3.Branch = "MZL";
        d3.Age = 30;
        d3.Email = "raj@gmail.com";
        d3.Account_Type = "Savings";
        d3.IFSC_Code = "ICIC0001234";
        d3.Pin_Code = 502001;
        d3.Gender_Code = 1;
        d3.Nominee_Age = 40;
        d3.Branch_Code = 103;
        d3.Is_Active = true;

        // Customer 4
//        Account_number = 1234567892L;
        d4.Holder_Name = "Ram";
        d4.Mobile_Number = 8897937069L;
        d4.Balance = 100;
        d4.Branch = "Mysore";
        d4.Age = 28;
        d4.Email = "ram@gmail.com";
        d4.Account_Type = "Salary";
        d4.IFSC_Code = "AXIS0001234";
        d4.Pin_Code = (short) 570001;
        d4.Gender_Code = 1;
        d4.Nominee_Age = 48;
        d4.Branch_Code = 104;
        d4.Is_Active = false;

        // Printing customer details
        d1.printDetails();
        d2.printDetails();
        d3.printDetails();
        d4.printDetails();
    }

    void printDetails() {
        System.out.println("Account Number : " + Account_number);
        System.out.println("Holder Name    : " + Holder_Name);
        System.out.println("Mobile Number  : " + Mobile_Number);
        System.out.println("Balance        : " + Balance);
        System.out.println("Branch         : " + Branch);
        System.out.println("Age            : " + Age);
        System.out.println("Email          : " + Email);
        System.out.println("Account Type   : " + Account_Type);
        System.out.println("IFSC Code      : " + IFSC_Code);
        System.out.println("Pin Code       : " + Pin_Code);
        System.out.println("Gender Code    : " + Gender_Code);
        System.out.println("Nominee Age    : " + Nominee_Age);
        System.out.println("Branch Code    : " + Branch_Code);
        System.out.println("Active Status  : " + Is_Active);
        System.out.println("--------------------------------------------");
         increment();
    }
}
