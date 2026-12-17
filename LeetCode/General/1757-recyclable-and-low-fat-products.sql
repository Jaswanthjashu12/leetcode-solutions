-- LeetCode: Recyclable and Low Fat Products
-- URL: https://leetcode.com/problems/recyclable-and-low-fat-products/
-- Difficulty: Easy
-- Synced by CodeSync AI
# Write your MySQL query statement 
SELECT product_id
FROM Products
WHERE low_fats='Y'
    AND recyclable='Y';