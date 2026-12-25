class Solution {
    public boolean isValid(String s) {
        int n=s.length();
        Stack<Character> st=new Stack<>();
        char arr[]=s.toCharArray();
        for(int i=0;i<n;i++){
            char c=arr[i];
            if(c=='(' || c=='{' || c=='['){st.push(c);}
            else if(c==')'){
                if (st.isEmpty()) return false;
                char top=st.peek();
                if(top=='('){st.pop();}
                else return false;
            }
            else if(c=='}'){
                if (st.isEmpty()) return false;
                char top=st.peek();
                if(top=='{'){st.pop();}
                else return false;
            }
            else if(c==']'){
                if (st.isEmpty()) return false;
                char top=st.peek();
                if(top=='['){st.pop();}
                else return false;
            }
        }
        return st.isEmpty();
    }
}
