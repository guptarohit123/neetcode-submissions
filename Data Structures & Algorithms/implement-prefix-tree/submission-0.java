class PrefixTree {

    private static final class TrieNode {
        boolean word;
        Map<Character,TrieNode> children = new HashMap<>();
    }

    private final TrieNode root;

    public PrefixTree() {
        this.root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = this.root;
        for(char ch : word.toCharArray()) {
            TrieNode node = curr.children.get(ch);
            if(node == null) {
                node = new TrieNode();
                curr.children.put(ch , node);
            }
            curr = node;
        }
        curr.word = true;
    }

    public boolean search(String word) {
        TrieNode curr = this.root;
        for(char ch : word.toCharArray()) {
            curr = curr.children.get(ch);
            if(curr == null) {
                return false;
            }
        }
        return curr.word;
    }

    public boolean startsWith(String prefix) {
        TrieNode curr = this.root; 
        for(char ch : prefix.toCharArray()) {
            curr = curr.children.get(ch);
            if(curr == null) {
                return false;
            }
        }
        return true;
    }
}
