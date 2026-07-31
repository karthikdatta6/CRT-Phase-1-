class Solution {
    public double largestTriangleArea(int[][] p) {
        int m = p.length;

        double m1 = 0.0;

        for(int i=0;i<m;i++){
            for(int j=i+1;j<m;j++){
                for(int k=j+1;k<m;k++){
                    double area = 0.5*Math.abs(p[i][0]*(p[j][1]-p[k][1]) + p[j][0]*(p[k][1] - p[i][1]) + p[k][0]*(p[i][1]- p[j][1]));

                    m1 = Math.max(m1,area);
                }
            }
        }


        return m1;
    }
}
