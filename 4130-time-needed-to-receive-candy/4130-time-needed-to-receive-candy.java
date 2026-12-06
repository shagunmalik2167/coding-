
class Solution {
    public int candyDistribution(int numAdults, int numChildren) {

        int adults = numAdults;
        int children = numChildren + 1; 

        int time = 0;

        while (children > 0) {

            int giveAdults = Math.min(adults, 4);
            int giveChildren = Math.min(children, 8);

            int remaining = 12 - giveAdults - giveChildren;

            adults -= giveAdults;
            children -= giveChildren;

            if (adults > 0) {
                int extra = Math.min(adults, remaining);
                adults -= extra;
                remaining -= extra;
            }

            if (children > 0) {
                int extra = Math.min(children, remaining);
                children -= extra;
            }

            if (children == 0) {
                return time;
            }

            time += 5;
        }

        return time;
    }
}
