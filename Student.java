class Student{
    int rollNumber;
    String sName;
    int[] subjectMarks;

    Student(int r,String n ,int[] sMarks){
        rollNumber = r;
        sName = n;
        subjectMarks= sMarks;

    }
    void calculateTotalMarks(){
        int totalMarks = 0;
        for(int marks : subjectMarks){
            totalMarks+=marks;
        }
        System.out.println("Your Total Score is "+totalMarks+"out of 300");
    }

    void averagecalculation(){
        int totalMarks = 0;
        for(int marks : subjectMarks){
            totalMarks+=marks;
        }
        double average = totalMarks/3;
        System.out.println("your Average Score is "+average);
    
    }
    void storeMarks(int smarks1, int sMarks2, int sMarks3){
        subjectMarks = new int[] {smarks1,  sMarks2, sMarks3};
    }

    String findGrades(){
        int totalMarks = 0;
        for(int marks : subjectMarks){
            totalMarks+=marks;

        }
        double average = totalMarks/3;
        System.out.println("your Average Score is "+average);

        if(average>=75)
            return "Distinction";
        else if(average>=60)
            return "First calss";
        else if(average>=50)
            return "Second class";
        else if(average>=40)
            return "third class";

        else
            return "Fail";
    }

}