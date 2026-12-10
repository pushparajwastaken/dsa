public class 2301 {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        int n = s.length();
        int m = sub.length();

        HashMap<Character, HashSet<Character>> mp = new HashMap<>();

        for (char[] pair : mappings) {
            mp.putIfAbsent(pair[0], new HashSet<>());
            mp.get(pair[0]).add(pair[1]);
        }

        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                if (a == b) {
                    continue;
                }
  if (!mp.containsKey(b) || !mp.get(b).contains(a)) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }

}
