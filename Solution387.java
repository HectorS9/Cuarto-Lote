class Solution387 {
    public int firstUniqChar(String s) {

     for (int i=0;i<s.length();i++){
        int contador =1;
        for (int j=0;j<s.length();j++){
            if(i !=j && s.charAt(i)==s.charAt(j)){
                contador++;
            }
        }
        if (contador==1){
            return i;
        }
     }   
     return -1;
    }
}