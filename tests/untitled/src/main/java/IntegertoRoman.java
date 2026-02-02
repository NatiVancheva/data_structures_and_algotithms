public class IntegertoRoman {
    public String intToRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                num -= values[i];
                result.append(symbols[i]);
            }
        }

        return result.toString();
    }
    public static void main(String[] args) {
        IntegertoRoman solution = new IntegertoRoman();

        System.out.println("Integer to Roman:");
        System.out.println("3 -> " + solution.intToRoman(3));
        System.out.println("58 -> " + solution.intToRoman(58));
        System.out.println("1994 -> " + solution.intToRoman(1994));
    }
}

