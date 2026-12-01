public class UglyNumber2 {
      public int nthUglyNumber(int n) {
        int []t=new int[n+1];
        t[1]=1;
        int t1,t2,t3;
        t1=t2=t3=1;
        for(int i=2;i<=n;i++){
            int i2ugly=t[t1]*2;
            int i3ugly=t[t2]*3;
            int i5ugly=t[t3]*5;

            int minugly=Math.min(Math.min(i2ugly,i3ugly), i5ugly);
            t[i]=minugly;
            if(minugly==i2ugly){
                t1++;
            }
            if(minugly==i3ugly){
                t2++;
            }
            if(minugly==i5ugly){
                t3++;
            }
        }
        return t[n];
    }  
}
