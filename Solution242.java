import java.util.Arrays;

class Solution242 {
    public boolean isAnagram(String s, String t) {
    
    if (s.length()!=t.length()){
        return false;
    }

    char[]letrasS=s.toCharArray();
    char[]letrasT=t.toCharArray();

    Arrays.sort(letrasS);
    Arrays.sort(letrasT);

    return Arrays.equals(letrasS,letrasT);
    }
}