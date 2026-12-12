class Solution258 {
    public int addDigits(int num) {
    
    while (num>=10){
        int suma=0;
        while (num>0){
            int digito=num%10;
            suma= suma+digito;
            num=num/10;
        }
        num=suma;
    }
    return num;
    }
}