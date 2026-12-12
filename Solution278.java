/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution278 extends VersionControl {
    public int firstBadVersion(int n) {

    int izquierda=1;
    int derecha=n;

    while (izquierda<derecha){
        int medio =izquierda+(derecha-izquierda)/2;
        if (isBadVersion(medio)){
            derecha=medio;
        }else{
            izquierda=medio+1;
        }
    } 
    return izquierda;
    }
}