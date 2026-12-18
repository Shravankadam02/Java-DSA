class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int n = ransomNote.length();
        int m = magazine.length();

        HashMap<Character,Integer> need = new HashMap<>();
        HashMap<Character,Integer> avl = new HashMap<>();

        for(int i=0;i<m;i++){
            char ch = magazine.charAt(i);

            if(avl.containsKey(ch)){
                avl.put(ch,avl.get(ch)+1);
            }
            else{
                avl.put(ch,1);
            }
        }
        
        for(int i=0;i<n;i++){
            char ch = ransomNote.charAt(i);

            if(need.containsKey(ch)){
                need.put(ch,need.get(ch)+1);
            }
            else{
                need.put(ch,1);
            }
        }

        for(int i=0;i<n;i++){
            char ch = ransomNote.charAt(i);
            if(!avl.containsKey(ch)){
                return false;
            }
            if(need.get(ch) > avl.get(ch)){
                return false;
            }
                
            
        }
        return true;
    }
}