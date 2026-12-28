
class Solution {
    public int dayOfYear(String date) {

        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        int[] days = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        // Check leap year
        if (year % 400 == 0 || 
           (year % 4 == 0 && year % 100 != 0)) {
            days[1] = 29;
        }

        int count = 0;

        // Add previous months
        for (int i = 0; i < month - 1; i++) {
            count += days[i];
        }

        return count + day;
    }
}
