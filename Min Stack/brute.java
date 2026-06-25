// Problem: Min Stack
// URL: https://leetcode.com/problems/min-stack/submissions/2045714309/
// Approach: brute
// Time Complexity: O(1)
// Space Complexity: o(2n)
import java.util.*;

class MinStack {

    Stack<Long> st;
    long min;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int val) {

        if(st.isEmpty()){
            min = val;
            st.push((long)val);
        }
        else{

            if(val > min){
                st.push((long)val);
            }
            else{
                st.push(2L * val - min);
                min = val;
            }
        }
    }

    public void pop() {

        l
