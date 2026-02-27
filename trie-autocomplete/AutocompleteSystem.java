import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isWord = false;

    // Top 5 frequent words
    PriorityQueue<Word> top =
            new PriorityQueue<>((a, b) ->
                    a.freq == b.freq ?
                            b.word.compareTo(a.word)
                            : a.freq - b.freq);
}

class Word {
    String word;
    int freq;

    Word(String w, int f) {
        word = w;
        freq = f;
    }
}

public class AutocompleteSystem {

    private TrieNode root = new TrieNode();

    public void insert(String word, int freq) {
        TrieNode node = root;

        for(char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);

            node.top.offer(new Word(word, freq));
            if(node.top.size() > 5)
                node.top.poll();
        }
        node.isWord = true;
    }

    public List<String> search(String prefix) {
        TrieNode node = root;

        for(char c : prefix.toCharArray()) {
            if(!node.children.containsKey(c))
                return new ArrayList<>();
            node = node.children.get(c);
        }

        List<String> res = new ArrayList<>();
        for(Word w : node.top)
            res.add(w.word);

        Collections.reverse(res);
        return res;
    }
}