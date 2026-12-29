class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(String s:tokens){
            if(!"*/+-".contains(s)){
                stack.push(Integer.valueOf(s));
                continue;
            }

            int num2 = stack.pop();
            int num1 = stack.pop();

            stack.push(calculate(s,num1,num2));
            
            
        }
        return stack.pop();
        
    }

    public int calculate(String operation, int num1, int num2){
        int res = 0;

        switch(operation){
            case "+":
                res = num1+num2;
                break;
            case "-":
                res = num1-num2;
                break;
            case "*":
                res = num1*num2;
                break;
            case "/":
                res = num1/num2;        
        }

        return res; 
    }
}
