class NamingConventionsEx{
    
    static String collageName="GPCET";
    
    String studentName;
    
    static final int STUDENT_AGE=21;
    
    public static void main(String[] args){
        
        int studentRollNo=25;
        
        NamingConventionsEx nc=new NamingConventionsEx();
        
        nc.studentName="Veeram Jaya Kumar Reddy";
        
        System.out.println("Student Name:" + nc.studentName);
        System.out.println("Student Age:" + STUDENT_AGE);
        System.out.println("Student RollNo:" + studentRollNo);
    }
    
    
    
}