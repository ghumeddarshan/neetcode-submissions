class Solution {

    public String encode(List<String> strs) {
            String s="`";
            for(int i=0;i<strs.size();i++)
            {
                s+=strs.get(i)+"`";
            }
            return s;
    }

    public List<String> decode(String str) {
        char []strc=str.toCharArray();
        ArrayList<String>strs=new ArrayList<>();
          String s="";
          for(int i=0;i<strc.length;i++)
          {
            if(strc[i]!='`')
            {
                s=s+strc[i];
            }
            if(strc[i]=='`')
            {
                strs.add(s);
                s="";
            }
          }
          strs.remove(0);
          return strs;
    }
}
