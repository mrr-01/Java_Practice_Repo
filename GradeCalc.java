//INPUT
// CLASS GRADECALC
// SWITCH CASE
//
public class GradeCalc{
    public static void main(String [] args){
        int grade;
        grade = 0;
        if (grade >=70){
            System.out.println("Your Grade is A.");
        }else if(grade < 70 & grade >= 60){
            System.out.println("Your Grade is B.");
        }else if(grade < 60 & grade >=50 ){
            System.out.println("Your Grade is C.");
        } else if(grade < 50 & grade >= 45){
            System.out.println("Your Grade is D.");
        }else{
            System.out.println("Your Grade is F.");
        }
    }
}
