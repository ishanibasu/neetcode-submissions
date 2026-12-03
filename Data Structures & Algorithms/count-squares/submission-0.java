class CountSquares {
    int[][] freq;
    List<int[]> points;

    public CountSquares() {
        freq = new int[1001][1001];
        points = new ArrayList<>();
    }

    public void add(int[] point) {
        freq[point[0]][point[1]]++;
        points.add(point);
    }

    public int count(int[] point) {
        int x = point[0];
        int y = point[1];
        int ans = 0;

        for (int[] p : points) {
            int a = p[0];
            int b = p[1];

            if (Math.abs(x-a) != Math.abs(y-b) || x == a)
                continue;

            ans += freq[x][b] * freq[a][y];
        }

        return ans;
    }
}