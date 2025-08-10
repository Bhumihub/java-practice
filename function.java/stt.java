import java.io.*;
import java.util.*;

public class stt {
    public static List<Integer> getMax(List<String> operations) {
        Stack<Integer> stack = new stack<>();
        Stack<Integer> maxStack = new Stack<>();
        List<Integer> result = new ArrayList<>();

        for (String operation : operations) {
            String[] parts = operation.split(" ");
            int type = Integer.parseInt(parts[0]);
            
            if (type == 1) { // Push operation
                int value = Integer.parseInt(parts[1]);
                stack.push(value);
                if (maxStack.isEmpty() || value >= maxStack.peek()) {
                    maxStack.push(value);
                }
            } else if (type == 2) { // Pop operation
                if (!stack.isEmpty()) {
                    int removed = stack.pop();
                    if (!maxStack.isEmpty() && removed == maxStack.peek()) {
                        maxStack.pop();
                    }
                }
            } else if (type == 3) { // Get max operation
                if (!maxStack.isEmpty()) {
                    result.add(maxStack.peek());
                }
            }
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bufferedReader.readLine().trim());
        List<String> operations = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            operations.add(bufferedReader.readLine());
        }
        
        List<Integer> result = getMax(operations);
        for (int res : result) {
            System.out.println(res);
        }
    }
}

