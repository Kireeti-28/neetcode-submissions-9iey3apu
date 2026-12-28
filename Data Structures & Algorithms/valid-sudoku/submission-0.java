class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rowSets = new HashSet[board.length];
        for (int i = 0; i < rowSets.length; i++) {
            rowSets[i] = new HashSet<>();
        }

        Set<Character>[] colSets = new HashSet[board[0].length];
        for (int i = 0; i < colSets.length; i++) {
            colSets[i] = new HashSet<>();
        }

        Set<Character>[] groupSets = new HashSet[board.length];
        for (int i = 0; i < groupSets.length; i++) {
            groupSets[i] = new HashSet<>();
        }

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                char cur = board[r][c];
                if (cur == '.') continue;

                if (rowSets[r].contains(cur)) {
                    return false;
                }

                if (colSets[c].contains(cur)) {
                    return false;
                }

                int groupIdx = (r / 3) * 3 + c / 3;

                if (groupSets[groupIdx].contains(cur)) {
                    return false;
                }

                rowSets[r].add(cur);
                colSets[c].add(cur);
                groupSets[groupIdx].add(cur);
            }
        }

        return true;
    }
}
