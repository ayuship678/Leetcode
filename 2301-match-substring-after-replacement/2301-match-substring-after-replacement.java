class Solution {
    public boolean matchReplacement(String s, String sub, char[][] map) {
        
        int n=s.length();
        int m=sub.length();
        int i=0;
        boolean present=false;
        while(i<n-m+1){
            int j=i,k=0;
            boolean flag=true;
            while(k<m){
                char sc=s.charAt(j);
                char sh=sub.charAt(k);

                if(sc==sh){
                    j++;
                    k++;
                }
                else{
                    boolean b=false;
                    for(int x=0;x<map.length;x++){
                        if(map[x][1]==sc && map[x][0]==sh){
                            b=true;
                            break;
                        }
                    }

                    if(b){
                        j++;
                        k++;
                    }
                    else{
                        flag=false;
                        break;
                    }
                }

            }
            if(flag){
                present=true;
                break;
            }
            else i++;
        }

        return present;
    }
}