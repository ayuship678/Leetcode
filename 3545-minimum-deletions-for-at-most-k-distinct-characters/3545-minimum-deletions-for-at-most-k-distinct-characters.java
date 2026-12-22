class Solution {
    public int minDeletion(String s, int k) {
        int freq[]=new int[26];

        for(char c:s.toCharArray())
        freq[c-'a']++;

        int distinct=0;

        for(int f:freq) {
            if(f==0)
            continue;

            else
            distinct++;
        }

       if(distinct<=k)
       return 0;

       int remove=distinct-k;

         Arrays.sort(freq);
         int cnt=0,ans=0;

         for(int f:freq) {
            if(f==0)
            continue;

            if(cnt==remove)
            break;

            ans+=f;
            cnt++;
         }
         return ans;
 
    }
}