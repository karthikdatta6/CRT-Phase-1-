class Solution {
    public List<Integer> numOfBurgers(int t, int c) {

        if(t%2!=0){
            return new ArrayList<>();
        }
        
        int x = (t - (2*c))/2;
        int y = ((4*c)-t)/2;

        if(x<0 || y<0){
            return new ArrayList<>();
        }

        return new ArrayList<>(Arrays.asList(x,y));
        
    }
}
