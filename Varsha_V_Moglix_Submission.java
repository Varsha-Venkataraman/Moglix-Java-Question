import java.util.Scanner;
import java.util.Stack;

class Main{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String x = sc.nextLine();
        int maxLength = 0;
        
        Stack <Integer> st = new Stack<>();
        st.push(-1);

        for (int i = 0; i < x.length(); i++) {
            if (x.charAt(i) == '('){
                st.push(i);
            }
            else {
                st.pop();
                
                if (st.isEmpty()) {
                    st.push(i);
                }
                if (!st.isEmpty()) {
                    int currentLength = i - st.peek();
                    maxLength = Math.max(maxLength, currentLength);
                }
            }
        }
        System.out.println(maxLength);
        
        sc.close();
    }
}