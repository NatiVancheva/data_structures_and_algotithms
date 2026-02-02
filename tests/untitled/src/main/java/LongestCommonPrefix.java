public class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        String first = strs[0];

        for (int i = 0; i < first.length(); i++) {
            char currentChar = first.charAt(i);

            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != currentChar) {
                    return first.substring(0, i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) {
        LongestCommonPrefix solution = new LongestCommonPrefix();

        System.out.println("Longest Common Prefix:");

        String[] strs1 = {"flower", "flow", "flight"};
        System.out.println("Input: [\"flower\", \"flow\", \"flight\"]");
        System.out.println("Output: \"" + solution.longestCommonPrefix(strs1) + "\""); // "fl"

        String[] strs3 = {"apple", "ape", "april"};
        System.out.println("Input: [\"apple\", \"ape\", \"april\"]");
        System.out.println("Output: \"" + solution.longestCommonPrefix(strs3) + "\""); // "ap"

    }
}
