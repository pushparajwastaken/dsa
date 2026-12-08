

public class StoneRemoval {
     public boolean canAliceWin(int n) {
        int turn =(int)(21-Math.sqrt(441-8*n))/2;
        return turn %2==1;
    }
}
