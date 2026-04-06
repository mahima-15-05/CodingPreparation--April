public class RemoveDuplicateLetters {

    static String removeDuplicates(String s){
        StringBuilder sb = new StringBuilder();
        int[] freq = new int[26];
        boolean[] visited = new boolean[26];

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }

        for(char ch : s.toCharArray()){
            freq[ch - 'a']--;

            // if already in result - skip;
            if(visited[ch - 'a']) continue;

            // greedy
            while(sb.length()>0 && ch< sb.charAt(sb.length()-1) && freq[sb.charAt(sb.length()-1) - 'a'] > 0){
                visited[sb.charAt(sb.length()-1) - 'a'] = false;
                sb.deleteCharAt(sb.length()-1);
            }

            sb.append(ch);
            visited[ch - 'a'] = true;
        }


        return sb.toString();
    }

    public static void main(String[] args){
        System.out.println("Result: "+removeDuplicates("cbacdcbc"));
    }
}
