class WordDictionary {

    private final TrieNode root;

    public WordDictionary() {
        this.root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root; 
        for(int i = 0;  i < word.length(); i++) {
            char ch = word.charAt(i);
            int idx = ch - 'a';            
            if(curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.word = true;
    }

    public boolean search(String word) {
        return search(root , 0 , word);
    }

    private boolean search(TrieNode start , int index , String word) {
        TrieNode curr = start;
        for(int i = index; i < word.length(); i++) {
            char ch = word.charAt(i);
            if(ch == '.') {               
                boolean match = false;
                for(int j = 0; j < curr.children.length; j++) {
                    if(match) {
                        break;
                    }
                    if(curr.children[j] == null) {
                        continue;
                    }
                    match |= search(curr.children[j] , i + 1 ,word);
                }
                return match;
            } else {
                int idx = ch - 'a';
                if(curr.children[idx] == null) {
                    return false;
                }
                curr = curr.children[idx];
            }            
        }
        return curr.word;
    }

    private static final class TrieNode {
        boolean word;
        final TrieNode[] children = new TrieNode[26];
    }
}
