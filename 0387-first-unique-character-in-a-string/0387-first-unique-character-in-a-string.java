class Solution {
    public int firstUniqChar(String s) {
        char[] a=s.toCharArray();
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<a.length;i++){
            map.put(a[i],map.getOrDefault(a[i],0)+1);
        }
        for(int i=0;i<a.length;i++){
            if(map.get(a[i])==1){
                return i;
            }
        }
        return -1;
    }
}