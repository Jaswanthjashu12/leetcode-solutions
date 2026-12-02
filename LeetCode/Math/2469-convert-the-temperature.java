// LeetCode: Convert the Temperature
// URL: https://leetcode.com/problems/convert-the-temperature/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public double[] convertTemperature(double celsius) {
        double[] h = new double[2];

h[1] = (celsius * 9/5) + 32;   // Celsius to Fahrenheit
h[0] = (celsius + 273.15);     // Celsius to Kelvin

return h;
    }
}