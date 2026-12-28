class Solution {
    public List<String> removeSubfolders(String[] folder) {
        Arrays.sort(folder);
        int n=folder.length;
        int i=0;
        List<String> list=new ArrayList<>();
        while(i<n){
            String s=folder[i]+"/";
            int j=i+1;
            while(j<n && folder[j].startsWith(s)){
                j++;
            }
            list.add(folder[i]);
            i=j;
        }
        return list;
    }
}