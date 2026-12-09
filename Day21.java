import java.util.*;
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;
}
public class Day21 {
    static TrieNode root = new TrieNode();
    public static void insert(String word) {
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
        }
        current.isEndOfWord = true;
    }
    public static List<String> suggest(String prefix) {
        List<String> result = new ArrayList<>();
        TrieNode current = root;
        for (char ch : prefix.toCharArray()) {
            int index = ch - 'a';
            if (current.children[index] == null) {
                return result;
            }
            current = current.children[index];
        }
        findWords(current, prefix, result);
        return result;
    }
    public static void findWords(TrieNode node, String word,
                                 List<String> result) {
        if (node.isEndOfWord) {
            result.add(word);
        }
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                char ch = (char) ('a' + i);
                findWords(node.children[i], word + ch, result);
            }
        }
    }
    public static void main(String[] args) {
        insert("cricket");
        insert("crime");
        insert("cat");
        String prefix = "cri";
        System.out.println("Prefix: " + prefix);
        System.out.println("Suggestions: " + suggest(prefix));
    }
}
