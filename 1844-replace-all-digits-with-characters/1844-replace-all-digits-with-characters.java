class Solution {
    public String replaceDigits(String s) {
        char[] res = s.toCharArray();
        for (int i = 0; i + 1 < res.length; i += 2) {
            res[i + 1] = (char) (res[i] + (res[i + 1] - '0'));
        }
        return new String(res);
    }
}