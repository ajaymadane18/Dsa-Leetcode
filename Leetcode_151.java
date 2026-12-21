class Solution {
    public String reverseWords(String s) {

        if (s.trim().isEmpty()) {
            return "";
        }

        String result[] = s.trim().split("\\s+");

        int i = 0, j = result.length - 1;

        while (i < j) {
            String temp = result[i];
            result[i] = result[j];
            result[j] = temp;

            i++;
            j--;
        }

        StringBuilder sb = new StringBuilder();

        for (int m = 0; m < result.length; m++) {
            sb.append(result[m]);

            if (m < result.length - 1) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }
}