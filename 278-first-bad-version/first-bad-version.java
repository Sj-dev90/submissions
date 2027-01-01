/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long bad=0;
        long ub=n;
        long lb=1;
        long mid=1;
        while(lb<=ub){
            mid=(lb+ub)/2;
            System.out.println(mid);
            if(isBadVersion((int)mid)){
                ub=mid-1;
                bad=mid;
            }else{
                lb=mid+1;
            }
        }
        return (int)bad;
    }
}