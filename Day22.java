public class Day22 {
    public static int mostConnected(int n, int[][] friendships) {
        int[] friends = new int[n];
        for (int[] pair : friendships) {
            friends[pair[0]]++;
            friends[pair[1]]++;
        }
        int maxFriends = 0;
        int person = 0;
        for (int i = 0; i < n; i++) {
            if (friends[i] > maxFriends) {
                maxFriends = friends[i];
                person = i;
            }
        }
        return person;
    }
    public static void main(String[] args) {
        int n = 4;
        int[][] friendships = {
            {0, 1},
            {1, 2},
            {1, 3}
        };
        System.out.println("Most Connected Person: "
                + mostConnected(n, friendships));
    }
}
