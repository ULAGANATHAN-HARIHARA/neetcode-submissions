class Solution {

    public String encode(List<String> strs) {
StringBuilder sb = new StringBuilder();
for(String s:strs){
    sb.append((char)s.length()).append(s);
}
return sb.toString();
    }

    public List<String> decode(String str) {
List<String> list = new ArrayList<>();
int i = 0;
int n= str.length();
while(i < n){
    int size = str.charAt(i++);
    list.add(str.substring(i,i+size));
    i += size;
}
return list;
    }
}
