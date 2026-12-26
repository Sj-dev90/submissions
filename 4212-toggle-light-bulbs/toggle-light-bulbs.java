class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int freq[]=new int[101];
        Collections.sort(bulbs);
        List<Integer> res=new ArrayList<>();
        for(int i:bulbs){
            freq[i]++;
        }
        for(int i:bulbs){
            if(freq[i]%2!=0){
                res.add(i);
                freq[i]--;
            }
        }
        return res;
    }
}