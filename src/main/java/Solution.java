public class Solution {

    public Solution() {}

    public String everyOtherChar(String str) {
        String newstr = "";
        for (int i = 0; i < str.length(); i += 2) {
            newstr += str.substring(i, i + 1);
        }
        String character = "";
        for (int i = 0; i < newstr.length(); i ++) {
            character = newstr.substring(i, i + 1);
            if (character.equals(" ")) {
                newstr = newstr.substring(0, i) + newstr.substring(i + 1);
            }
        }
        return newstr;
    }

    public int halvingSteps(int num) {
        int count = 0;
        while (num > 1) {
            count ++;
            num /= 2;
        }
        return count;
    }

    public double factorial(int num) {
        double answer = 0.0 + num;
        if (num == 0) {
            return 1.0;
        }
        while (num > 1) {
            num --;
            answer *= num;
        }
        return answer;
    }

    public String rightTriangle(int rows, String symbol) {
        String result = "";
        for (int i = 1; i <= rows; i ++) {
            for (int j = 0; j < i; j ++) {
                result += symbol; 
            }
            result += "\n";
        }
        return result;
    }

}