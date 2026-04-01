-- Insert seeded users
INSERT INTO users (username, email, password, role, subscription, created_at, updated_at) VALUES
('admin', 'admin@codearena.com', '$2a$12$JqMKhN9Zxn7GZLlpT6MQ9ej7K8LqK8LqK8LqK8LqK8LqK8LqK8Lqi', 'ADMIN', 'PAID', NOW(), NOW()),
('paid_user', 'paid@codearena.com', '$2a$12$JqMKhN9Zxn7GZLlpT6MQ9ej7K8LqK8LqK8LqK8LqK8LqK8LqK8Lqi', 'USER', 'PAID', NOW(), NOW()),
('free_user', 'free@codearena.com', '$2a$12$JqMKhN9Zxn7GZLlpT6MQ9ej7K8LqK8LqK8LqK8LqK8LqK8LqK8Lqi', 'USER', 'FREE', NOW(), NOW());

-- Insert EASY problems
INSERT INTO problems (title, slug, difficulty, tags, description, constraints, examples, hints, is_premium, acceptance_rate, is_active, created_at) VALUES
('Two Sum', 'two-sum', 'EASY', 'Array,Hash Table', 'Given an array of integers nums and an integer target, return the indices of the two numbers that add up to target. You may assume that each input has exactly one solution, and you may not use the same element twice.', 'You may not use the same element twice. Each input has exactly one solution.', '[{"input":"nums = [2,7,11,15], target = 9","output":"[0,1]","explanation":"The sum of 2 and 7 is 9"},{"input":"nums = [3,2,4], target = 6","output":"[1,2]","explanation":"The sum of 2 and 4 is 6"}]', '["Use a hash map to store seen numbers","Think about what you need to find for each number"]', false, 47.3, true, NOW()),
('Valid Parentheses', 'valid-parentheses', 'EASY', 'String,Stack', 'Given a string s containing just the characters ''('' , '')'' , ''{'' , ''}'' , ''['' and '']'', determine if the input string is valid. An input string is valid if: (1) Open brackets must be closed by the same type of brackets. (2) Open brackets must be closed in the correct order.', 'The string contains only brackets.', '[{"input":"s = \"()\"","output":"true"},{"input":"s = \"()[]{}\"","output":"true"},{"input":"s = \"(]\"","output":"false"}]', '["Use a stack data structure","Each closing bracket must match the most recent opening bracket"]', false, 40.8, true, NOW()),
('Reverse String', 'reverse-string', 'EASY', 'Two Pointers,String', 'Write a function that reverses a string. The input string is given as an array of characters s.', 'Modify the input array in-place with O(1) extra memory.', '[{"input":"s = [\"h\",\"e\",\"l\",\"l\",\"o\"]","output":"[\"o\",\"l\",\"l\",\"e\",\"h\"]"},{"input":"s = [\"H\",\"a\",\"n\",\"n\",\"a\",\"h\"]","output":"[\"h\",\"a\",\"n\",\"n\",\"a\",\"H\"]}]', '["Use two pointers, one at start and one at end","Swap elements and move pointers towards center"]', false, 87.5, true, NOW()),
('Palindrome Number', 'palindrome-number', 'EASY', 'Math,String', 'Given an integer x, return true if x is palindrome integer. An integer is a palindrome when it reads the same backward as forward. Negative numbers are not palindromes.', '1 <= x <= 2^31 - 1', '[{"input":"x = 121","output":"true"},{"input":"x = -121","output":"false"},{"input":"x = 10","output":"false"}]', '["Try reversing the number","Handle negative numbers carefully"]', false, 52.1, true, NOW()),
('Fibonacci Number', 'fibonacci-number', 'EASY', 'Math,Recursion,Memoization', 'The Fibonacci numbers, commonly denoted F(n) form a sequence, called the Fibonacci sequence, in which each number is the sum of the two preceding ones.', '0 <= n <= 30', '[{"input":"n = 2","output":"1"},{"input":"n = 3","output":"2"},{"input":"n = 4","output":"3"}]', '["F(n) = F(n-1) + F(n-2)","Consider using memoization for efficiency"]', false, 69.4, true, NOW()),
('Maximum Subarray', 'maximum-subarray', 'EASY', 'Array,Divide and Conquer,Dynamic Programming', 'Given an integer array nums, find the contiguous subarray which has the largest sum and return its sum. A subarray is a contiguous part of an array.', '-10^5 <= nums[i] <= 10^5', '[{"input":"nums = [-2,1,-3,4,-1,2,1,-5,4]","output":"6","explanation":"[4,-1,2,1] has the largest sum = 6."},{"input":"nums = [5,4,-1,7,8]","output":"29","explanation":"[5,4,-1,7,8] has the largest sum = 29."}]', '["Try Kadane''s algorithm","Keep track of max ending here and max so far"]', false, 48.7, true, NOW()),
('Climbing Stairs', 'climbing-stairs', 'EASY', 'Math,Dynamic Programming,Memoization', 'You are climbing a staircase. It takes n steps to reach the top. Each time you can climb 1 or 2 steps. In how many distinct ways can you climb to the top?', '1 <= n <= 45', '[{"input":"n = 2","output":"2","explanation":"1. 1 step + 1 step 2. 2 steps"},{"input":"n = 3","output":"3","explanation":"1. 1 step + 1 step + 1 step 2. 1 step + 2 steps 3. 2 steps + 1 step"}]', '["This is a Fibonacci-like problem","ways[n] = ways[n-1] + ways[n-2]"]', false, 51.2, true, NOW()),
('Merge Two Sorted Lists', 'merge-two-sorted-lists', 'EASY', 'Linked List,Recursion', 'You are given the heads of two sorted linked lists list1 and list2. Merge the two lists in a one sorted list and return the head of the new sorted list.', 'The number of nodes in both lists is in range [0, 50]', '[{"input":"list1 = [1,2,4], list2 = [1,3,4]","output":"[1,1,2,3,4]"},{"input":"list1 = [], list2 = []","output":"[]"},{"input":"list1 = [], list2 = [0]","output":"[0]"}]', '["Compare nodes from both lists","Always append the smaller node to result"]', false, 63.9, true, NOW()),

-- Insert MEDIUM problems
('Longest Substring Without Repeating Characters', 'longest-substring-without-repeating-characters', 'MEDIUM', 'Hash Table,String,Sliding Window', 'Given a string s, find the length of the longest substring without repeating characters.', '0 <= s.length <= 5 * 10^4', '[{"input":"s = \"abcabcbb\"","output":"3","explanation":"The answer is \"abc\", with the length of 3."},{"input":"s = \"bbbbb\"","output":"1","explanation":"The answer is \"b\", with the length of 1."}]', '["Use sliding window with two pointers","Maintain a set or map of characters in current window"]', false, 36.8, true, NOW()),
('3Sum', '3sum', 'MEDIUM', 'Array,Two Pointers,Sorting', 'Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j != k != i and nums[i] + nums[j] + nums[k] == 0. The solution set must not contain duplicate triplets.', '-10^5 <= nums[i] <= 10^5', '[{"input":"nums = [-1,0,1,2,-1,-4]","output":"[[-1,-1,2],[-1,0,1]]"},{"input":"nums = [0,1,1]","output":"[]"},{"input":"nums = [-2,0,1,1,2]","output":"[[-2,0,2],[-2,1,1],[0,0,0],[0,1,2]]}]', '["Sort the array first","Fix one number and use two pointers for the other two"]', false, 33.5, true, NOW()),
('Container With Most Water', 'container-with-most-water', 'MEDIUM', 'Array,Two Pointers,Greedy', 'You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]). Find two lines that together with the x-axis form a container, such that the container contains the most water. The area is calculated as (j - i) * min(height[i], height[j]).', '2 <= height.length <= 10^5', '[{"input":"height = [1,8,6,2,5,4,8,3,7]","output":"49","explanation":"The vertical lines are at indices 1 and 8, forming area = 7 * min(8,7) = 49"},{"input":"height = [1,1]","output":"1"}]', '["Start with widest container (both ends)","Move the pointer pointing to smaller height inward"]', false, 52.3, true, NOW()),
('Binary Search', 'binary-search', 'MEDIUM', 'Array,Binary Search', 'Given a sorted array of integers nums and an integer target, return the index of target if it is in nums, or -1 if it is not in nums. You must write an algorithm with O(log n) runtime complexity.', '-10^9 <= target <= 10^9', '[{"input":"nums = [-1,0,3,5,9,12], target = 9","output":"4"},{"input":"nums = [-1,0,3,5,9,12], target = 13","output":"-1"},{"input":"nums = [2,5], target = 5","output":"1"}]', '["Use left and right pointers","Compare mid element with target"]', false, 84.1, true, NOW()),
('Search in Rotated Sorted Array', 'search-in-rotated-sorted-array', 'MEDIUM', 'Array,Binary Search', 'There is an integer array nums sorted in ascending order (with distinct values). Prior to being passed to your function, nums is rotated at an unknown pivot index k (0 < k < nums.length). You must write an algorithm that runs in O(log n) time.', 'All values in nums are unique', '[{"input":"nums = [4,5,6,7,0,1,2], target = 0","output":"4"},{"input":"nums = [4,5,6,7,0,1,2], target = 3","output":"-1"},{"input":"nums = [1], target = 1","output":"0"}]', '["Identify which half is sorted","Binary search in the sorted half"]', false, 37.6, true, NOW()),
('Combination Sum', 'combination-sum', 'MEDIUM', 'Array,Backtracking', 'Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target. The same number may be chosen from candidates an unlimited number of times.', '1 <= candidates.length <= 30', '[{"input":"candidates = [2,3,6,7], target = 7","output":"[[2,2,3],[7]]"},{"input":"candidates = [2,3,5], target = 8","output":"[[2,2,2,2],[2,3,3],[3,5]]}]', '["Use backtracking/recursion","Try each candidate and recurse with remaining target"]', false, 63.7, true, NOW()),
('Word Search', 'word-search', 'MEDIUM', 'Array,Backtracking,Matrix', 'Given an m x n grid of characters board and a string word, return true if word exists in the grid. The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once in a word.', 'm == board.length, n = board[i].length', '[{"input":"board = [[\"A\",\"B\",\"C\",\"E\"],[\"S\",\"F\",\"C\",\"S\"],[\"A\",\"D\",\"E\",\"E\"]], word = \"ABCCED\"","output":"true"},{"input":"board = [[\"A\",\"B\",\"C\",\"E\"],[\"S\",\"F\",\"C\",\"S\"],[\"A\",\"D\",\"E\",\"E\"]], word = \"SEE\"","output":"true"}]', '["Use depth-first search (DFS) with backtracking","Mark visited cells to avoid revisiting"]', false, 42.1, true, NOW()),
('Validate Binary Search Tree', 'validate-binary-search-tree', 'MEDIUM', 'Tree,Depth-First Search,Recursion', 'Given the root of a binary tree, determine if it is a valid binary search tree (BST). A valid BST is defined as follows: The left subtree of a node contains only nodes with keys less than the node''s key. The right subtree of a node contains only nodes with keys greater than the node''s key. Both the left and right subtrees must also be binary search trees.', 'The number of nodes in the tree is in the range [1, 10^4]', '[{"input":"root = [2,1,3]","output":"true"},{"input":"root = [5,1,4,null,null,3,6]","output":"false","explanation":"The root node''s value is 5 but its right child has a value of 4."}]', '["Use recursion with min and max bounds","For left subtree, max should be parent value","For right subtree, min should be parent value"]', false, 40.2, true, NOW()),

-- Insert HARD problems
('Median of Two Sorted Arrays', 'median-of-two-sorted-arrays', 'HARD', 'Array,Binary Search,Divide and Conquer', 'Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays. The overall run time complexity should be O(log (m+n)).', '0 <= m, n <= 1000', '[{"input":"nums1 = [1,3], nums2 = [2]","output":"2.00000"},{"input":"nums1 = [1,2], nums2 = [3,4]","output":"2.50000"}]', '["Use binary search on the smaller array","Find partition such that left side has half elements"]', true, 28.3, true, NOW()),
('Trapping Rain Water', 'trapping-rain-water', 'HARD', 'Array,Dynamic Programming,Greedy,Stack,Two Pointers', 'Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.', '1 <= height.length <= 2 * 10^4', '[{"input":"height = [0,1,0,2,1,0,1,3,2,1,2,1]","output":"6"},{"input":"height = [4,2,0,3,2,5]","output":"9"}]', '["For each position, calculate max height to left and right","Water trapped = min(left_max, right_max) - current_height"]', true, 57.6, true, NOW()),
('N-Queens', 'n-queens', 'HARD', 'Array,Backtracking', 'The n-queens puzzle is the problem of placing n queens on an n × n chessboard such that no two queens attack each other. Given an integer n, return all distinct solutions to the n-queens puzzle. Each solution contains a distinct board configuration of the n-queens placement, where ''Q'' and ''.'' both indicate a queen and an empty space respectively.', '1 <= n <= 9', '[{"input":"n = 4","output":"[[[\".Q..\",\"...Q\",\"Q...\",\"..Q.\"],[\"..Q.\",\"Q...\",\"...Q\",\".Q..\"]]]}]', '["Use backtracking to place queens row by row","Check if placement is safe (no conflicts)"]', true, 61.8, true, NOW()),
('Word Ladder', 'word-ladder', 'HARD', 'Breadth-First Search,String,Graph', 'A transformation sequence from word beginWord to word endWord using a dictionary wordList is a sequence of words beginWord -> s1 -> s2 -> ... -> sk such that every si for 1 <= i <= k is in wordList, and si and si + 1 differ by only one letter. Return the number of words in the shortest transformation sequence from beginWord to endWord, or 0 if no such sequence exists.', '1 <= beginWord.length <= 10', '[{"input":"beginWord = \"hit\", endWord = \"cog\", wordList = [\"hot\",\"dot\",\"dog\",\"lot\",\"log\",\"cog\"]","output":"5","explanation":"One shortest transformation sequence is \"hit\" -> \"hot\" -> \"dot\" -> \"dog\" -> \"cog\", which is 5 words long."},{"input":"beginWord = \"hit\", endWord = \"cog\", wordList = [\"hot\",\"dot\",\"dog\",\"lot\",\"log\"]","output":"0","explanation":"The endWord \"cog\" is not in wordList, therefore there is no valid transformation sequence."}]', '["Use BFS to find shortest path","Generate neighbors by changing one letter at a time"]', true, 36.4, true, NOW());

-- Insert test cases for Two Sum
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(1, '{"nums":[2,7,11,15],"target":9}', '[0,1]', false),
(1, '{"nums":[3,2,4],"target":6}', '[1,2]', true),
(1, '{"nums":[3,3],"target":6}', '[0,1]', true);

-- Insert test cases for Valid Parentheses
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(2, '{"s":"()"}', 'true', false),
(2, '{"s":"()[]{}"}', 'true', true),
(2, '{"s":"(]"}', 'false', true);

-- Insert test cases for Reverse String
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(3, '["h","e","l","l","o"]', '["o","l","l","e","h"]', false),
(3, '["H","a","n","n","a","h"]', '["h","a","n","n","a","H"]', true),
(3, '["a"]', '["a"]', true);

-- Insert test cases for Palindrome Number
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(4, '121', 'true', false),
(4, '-121', 'false', true),
(4, '10', 'false', true);

-- Insert test cases for Fibonacci Number
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(5, '2', '1', false),
(5, '3', '2', true),
(5, '4', '3', true);

-- Insert test cases for Maximum Subarray
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(6, '[-2,1,-3,4,-1,2,1,-5,4]', '6', false),
(6, '[5,4,-1,7,8]', '29', true),
(6, '[-2]', '-2', true);

-- Insert test cases for Climbing Stairs
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(7, '2', '2', false),
(7, '3', '3', true),
(7, '5', '8', true);

-- Insert test cases for Merge Two Sorted Lists
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(8, '{"list1":[1,2,4],"list2":[1,3,4]}', '[1,1,2,3,4]', false),
(8, '{"list1":[],"list2":[]}', '[]', true),
(8, '{"list1":[],"list2":[0]}', '[0]', true);

-- Insert test cases for Longest Substring Without Repeating Characters
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(9, '{"s":"abcabcbb"}', '3', false),
(9, '{"s":"bbbbb"}', '1', true),
(9, '{"s":"pwwkew"}', '3', true);

-- Insert test cases for 3Sum
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(10, '{"nums":[-1,0,1,2,-1,-4]}', '[[-1,-1,2],[-1,0,1]]', false),
(10, '{"nums":[0,1,1]}', '[]', true),
(10, '{"nums":[-2,0,1,1,2]}', '[[-2,0,2],[-2,1,1],[0,0,0],[0,1,2]]', true);

-- Insert test cases for Container With Most Water
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(11, '{"height":[1,8,6,2,5,4,8,3,7]}', '49', false),
(11, '{"height":[1,1]}', '1', true),
(11, '{"height":[4,3,2,1,4]}', '16', true);

-- Insert test cases for Binary Search
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(12, '{"nums":[-1,0,3,5,9,12],"target":9}', '4', false),
(12, '{"nums":[-1,0,3,5,9,12],"target":13}', '-1', true),
(12, '{"nums":[2,5],"target":5}', '1', true);

-- Insert test cases for Search in Rotated Sorted Array
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(13, '{"nums":[4,5,6,7,0,1,2],"target":0}', '4', false),
(13, '{"nums":[4,5,6,7,0,1,2],"target":3}', '-1', true),
(13, '{"nums":[1],"target":1}', '0', true);

-- Insert test cases for Combination Sum
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(14, '{"candidates":[2,3,6,7],"target":7}', '[[2,2,3],[7]]', false),
(14, '{"candidates":[2,3,5],"target":8}', '[[2,2,2,2],[2,3,3],[3,5]]', true),
(14, '{"candidates":[2],"target":1}', '[]', true);

-- Insert test cases for Word Search
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(15, '{"board":[["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]],"word":"ABCCED"}', 'true', false),
(15, '{"board":[["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]],"word":"SEE"}', 'true', true),
(15, '{"board":[["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]],"word":"ABCB"}', 'false', true);

-- Insert test cases for Validate Binary Search Tree
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(16, '[2,1,3]', 'true', false),
(16, '[5,1,4,null,null,3,6]', 'false', true),
(16, '[2,2,2]', 'false', true);

-- Insert test cases for Median of Two Sorted Arrays
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(17, '{"nums1":[1,3],"nums2":[2]}', '2.0', false),
(17, '{"nums1":[1,2],"nums2":[3,4]}', '2.5', true),
(17, '{"nums1":[],"nums2":[1]}', '1.0', true);

-- Insert test cases for Trapping Rain Water
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(18, '[0,1,0,2,1,0,1,3,2,1,2,1]', '6', false),
(18, '[4,2,0,3,2,5]', '9', true),
(18, '[0,1,0,2,1,0,1,3,2,1,2,1]', '6', true);

-- Insert test cases for N-Queens
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(19, '4', 'valid', false),
(19, '1', 'valid', true),
(19, '8', 'valid', true);

-- Insert test cases for Word Ladder
INSERT INTO test_cases (problem_id, input, expected_output, is_hidden) VALUES
(20, '{"beginWord":"hit","endWord":"cog","wordList":["hot","dot","dog","lot","log","cog"]}', '5', false),
(20, '{"beginWord":"hit","endWord":"cog","wordList":["hot","dot","dog","lot","log"]}', '0', true),
(20, '{"beginWord":"a","endWord":"c","wordList":["a","b","c"]}', '2', true);

