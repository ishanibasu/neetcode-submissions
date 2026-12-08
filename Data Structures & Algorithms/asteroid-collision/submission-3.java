
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i : asteroids) {
            if (i > 0) {
                stack.push(i);
            }
            else {
                boolean alive = true;
                while (!stack.isEmpty() && stack.peek() > 0) {
                    int top = stack.peek();
                    if (top > Math.abs(i)) {
                        alive = false;
                        break;
                    }
                    else if (top == Math.abs(i)) {
                        stack.pop();
                        alive = false;
                        break;
                    }
                    else {
                        stack.pop();
                    }
                }
                if (alive) {
                    stack.push(i);
                }
            }
        }
        int cnt = 0;
        for (int i : stack) {
            cnt++;
        }
        int[] res = new int[cnt];
        for (int i = cnt - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }
        return res;
    }
}
