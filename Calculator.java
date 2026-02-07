public class Calculator{
	
	public static void main(String[] args){
		
		int answer1 = square(add(multiply(3,4),multiply(5,7)));
		int answer2 = add(square(add(4,7)),square(add(8,3)));
	
	    System.out.println("Answer for Question 1 is: " + answer1);
	    System.out.println("Answer for Question 2 is: " + answer2);
	}
	
    public static int add(int no1,int no2){
	    return no1+no2;
    }
 
    public static int multiply(int no1,int no2){
	    return no1*no2;
    }
 
    public static int square(int no){
	    return no*no;
    }
 
	
}










