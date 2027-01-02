class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                set.add((int)s.charAt(i)-'0');
            }
        }
        return (set.size()<2)? -1 : set.lower(set.last());
    }
}