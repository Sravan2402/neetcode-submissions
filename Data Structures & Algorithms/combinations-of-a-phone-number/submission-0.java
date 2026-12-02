
class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();

        if (digits.length() == 0) {
            return res;
        }

        String[] map = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        backtrack(res, new StringBuilder(), digits, map, 0);

        return res;
    }
    public void backtrack(
        List<String> res,
        StringBuilder curr,
        String digits,
        String[] map,
        int idx
    ) {
        if (idx == digits.length()) {
            res.add(curr.toString());
            return;
        }
        String letters = map[digits.charAt(idx) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            curr.append(letters.charAt(i));
            backtrack(res, curr, digits, map, idx + 1);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
