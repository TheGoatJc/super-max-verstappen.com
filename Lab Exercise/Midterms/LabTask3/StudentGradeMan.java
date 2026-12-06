import java.util.Scanner;
 
public class StudentGradeMan {
    public static double getAverage(double grade1, double grade2, double grade3) {
      return (grade1 + grade2 + grade3) / 3.0;
     
    }
      public static String getRemarks(double average) {
       return average >= 60 ? "Passed" :  "Failed";
    }
   
     public static void displayResult(double average, String remark) {
        System.out.println("Remarks                 :" + remark);
        System.out.println("--------------------------------");
     
    }

 
    public static void studInfo(String Num, String Name, String Course, String Level) {
      //System.out.println("Student Number: " + Num);
      //System.out.println("Student Name: " + Name);
      //System.out.println("Course: " + Course);
      //System.out.println("Year Level: " + Level);
    System.out.println("Student Details: " + Num + " " + Course + " " + Level);
      System.out.println("Full Name: " + Name);
      System.out.println("--------------------------------");
    }

 
    public static void getEquiv(double ave, char choice) {
        switch(choice)
        {
            case 'L': case 'l':
            {
                if(ave >= 90 && ave <= 100)
                {
                    System.out.println("Letter Grade is         :A");
                }
                    //continue code here....
               
 
                 else if(ave >= 83 && ave <= 89)
                {
                    System.out.println("Letter Grade is         :B");
                }
                    //continue code here....
               
 
                else if(ave >= 75 && ave <= 82)
                {
                    System.out.println("Letter Grade is         :C");
                }
               
 
                else if(ave >= 60 && ave <= 74)
                {
                    System.out.println("Letter Grade is         :D");
                }
                    //continue code here....
               
                else if(ave < 60)
                {
                    System.out.println("Letter Grade is         :F");
                }
                 break;
            }
               
            case 'N':case 'n':
            {
                if(ave >= 96 && ave <= 100)
                {
                    System.out.println("Letter Grade is         :4.00");
                }
               
           
                else if(ave >= 90 && ave <= 95)
                {
                    System.out.println("Letter Grade is         :3.50");
                }
               
           
 
                 else if(ave >= 84 && ave <= 89)
                {
                    System.out.println("Letter Grade is         :3.00");
                }
               
 
                 else if(ave >= 77 && ave <= 83)
                {
                    System.out.println("Letter Grade is         :2.50");
                }
               
 
                 else if(ave >= 70 && ave <= 76)
                {
                    System.out.println("Letter Grade is         :2.00");
                } else {
                
                    System.out.println("Letter Grade is        :1.00");
                }
                break;
            }
            
            default:
           
                System.out.println("No Match!!!");
                break;
            }
       
    }  

         public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--------------------------------");
        System.out.println("Sample Output:");
        System.out.println("--------------------------------");
 
       System.out.print("Enter Student Number    :");
       String num = scanner.nextLine();
 
        System.out.print("Enter Student Name      :");
        String name = scanner.nextLine();
 
        System.out.print("Enter Course            :");
        String course = scanner.nextLine();
 
        System.out.print("Enter Year Level        :");
        String level = scanner.nextLine();
        System.out.println("--------------------------------");
 
        System.out.println("Enter Grade....");
        System.out.print("Grade 1                 :");
        double grade1 = scanner.nextDouble();
 
        System.out.print("Grade 2                 :");
        double grade2 = scanner.nextDouble();
 
        System.out.print("Grade 3                 :");
        double grade3 = scanner.nextDouble();
        System.out.println("--------------------------------");
        double average = StudentGradeMan.getAverage(grade1, grade2, grade3);
       
        String remark = StudentGradeMan.getRemarks(average);
        
       
       
        System.out.println("Display Letter Grade or Numeric Grade[L|N]?");
        char choice = scanner.next().charAt(0);
        System.out.println("--------------------------------");
        StudentGradeMan.studInfo(num, name, course, level);
        System.out.printf("Average is              :%.2f%n", average);
        getEquiv(average, choice);
        displayResult(average, remark);
    
       
 
        scanner.close();
 
 
    }
}
 
 