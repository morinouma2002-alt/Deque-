import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Right_Deque {
		    public static void main(String[] args) {
		        // 自分の得意な言語で
		        // Let's チャレンジ！！
		        Scanner sc = new Scanner(System.in);
		        Deque <Integer> stack =new ArrayDeque<>();
		        Deque <String>  stack1 =new ArrayDeque<>();
		        Deque <String>  stack2 =new ArrayDeque<>();
		        boolean found=false;
		        boolean middle =false;
		        
		        for(int i=0;i<5;i++){
		            
		            if(sc.hasNextInt()){
		                int a =sc.nextInt();
		                stack.push(a);
		            }else if(sc.hasNext("x")){
		                String b =sc.next();
		                
		                if(i==0){
		                found=true;
		                }else if(i==2){
		                middle=true;
		                }
		                stack1.push(b);
		                
		            }else {
		                String c =sc.next();
		                stack2.push(c);
		            }
		        }
		        
		        print(stack,stack1,stack2,found,middle);
		    }
		    public static void print(Deque<Integer> stack,Deque<String> stack1,Deque<String> stack2,boolean found,boolean middle){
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
		        }else if(middle){           // a - x = c  または a + x = c
		    if(bbb.equals("-")){
		        System.out.println(a - b);
		    }else{
		        System.out.println(a - b);
		    }
		    }  else{
		        if(bbb.equals("+")){
		            System.out.println(Math.abs(a+b));
		        }else {
		            System.out.println(Math.abs(a-b));
		        }
		        }
		    
	}

}
