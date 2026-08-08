class Solution {
    public int minCostSetTime(int s, int m, int p, int t) {
        int m1 = Integer.MAX_VALUE;

        int t1 = t/60;
        int t2 = t % 60;

        if(t1<=99){
            m1 = Math.min(m1,cost(s,m,p,t1,t2));
        }

        if(t1>0 && t2+60<=99){
            m1 = Math.min(m1,cost(s,m,p,t1-1,t2+60));
        }
        return m1;
    }

    public int cost(int s,int m,int p,int t1,int t2){
        int []a = {t1/10,t1%10,t2/10,t2%10};

        int i = 0;

        while(i<3 && a[i]==0){
            i++;
        }

        int p1 = s;
        int sum = 0;

        while(i<4){
            if(p1!=a[i]){
                sum += m;
                p1 = a[i];
            }
            sum += p;
            i++;
        }

    return sum;   
    }
}
