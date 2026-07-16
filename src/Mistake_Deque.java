import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class Mistake_Deque {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Deque <Integer> stack =new ArrayDeque<>();
	        Deque <String>  stack1 =new ArrayDeque<>();
	        Deque <String>  stack2 =new ArrayDeque<>();
	        boolean found=false;
	        
	        for(int i=0;i<5;i++){
	            
	            if(sc.hasNextInt()){
	                int a =sc.nextInt();
	                stack.push(a);
	            }else if(sc.hasNext("x")){
	                String b =sc.next();
	                
	                if(i==0){
	                stack1.push(String.valueOf(i));//xが0番目に来たら　計算式を変える
	                stack1.push(b);
	                found=true;
	              
	                }else{
	                stack1.push(b);
	                }
	                
	            }else {
	                String c =sc.next();
	                stack2.push(c);
	            }
	        }
	        
	        print(stack,stack1,stack2,found);
	    }
	    public static void print(Deque<Integer> stack,Deque<String> stack1,Deque<String> stack2,boolean found){
	        int b =stack.pop();
	        int a =stack.pop();
	        stack2.pop();
	        
	        String bbb="";
	        if(stack2.contains("+")||stack2.contains("-")){
	             bbb =stack2.pop();
	        }
	        
	        if(stack1.contains("x")&&stack1.contains("0")){
	            stack1.pop();
	            String x =stack1.pop();
	        }
	        
	        if(found){
	            if(bbb.equals("-")){
	                System.out.println(Math.abs(a+b));
	            }else {
	                System.out.println(Math.abs(a-b));
	            }
	        }else{
	        if(bbb.equals("+")){
	            System.out.println(Math.abs(a+b));
	        }else {
	            System.out.println(Math.abs(a-b));
	        }
	        }
	    }
}
		
