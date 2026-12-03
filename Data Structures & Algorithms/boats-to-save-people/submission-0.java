class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int n = people.length;
        Arrays.sort(people);

        int minBoats = 0;
        int left = 0, right = n - 1;
        while (left <= right) {
            int totalWeight = people[left] + people[right];
            if (totalWeight <= limit) {
                left++;
            }

            minBoats++;    
            right--;
        }

        return minBoats;
    }
}