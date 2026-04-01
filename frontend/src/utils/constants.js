/**
 * Constants for frontend application.
 */

export const DIFFICULTY_COLORS = {
  EASY: '#22c55e',
  MEDIUM: '#f97316',
  HARD: '#ef4444',
}

export const DIFFICULTY_LABELS = {
  EASY: 'Easy',
  MEDIUM: 'Medium',
  HARD: 'Hard',
}

export const VERDICT_COLORS = {
  ACCEPTED: '#22c55e',
  WRONG_ANSWER: '#ef4444',
  RUNTIME_ERROR: '#ef4444',
  COMPILATION_ERROR: '#ef4444',
  TIME_LIMIT_EXCEEDED: '#f97316',
  PENDING: '#a0a0a0',
}

export const VERDICT_LABELS = {
  ACCEPTED: 'Accepted ✓',
  WRONG_ANSWER: 'Wrong Answer ✗',
  RUNTIME_ERROR: 'Runtime Error',
  COMPILATION_ERROR: 'Compilation Error',
  TIME_LIMIT_EXCEEDED: 'Time Limit Exceeded',
  PENDING: 'Pending...',
}

export const LANGUAGES = ['PYTHON', 'JAVASCRIPT', 'CPP', 'JAVA']

export const LANGUAGE_EXTENSIONS = {
  PYTHON: 'python',
  JAVASCRIPT: 'javascript',
  CPP: 'cpp',
  JAVA: 'java',
}

export const STARTER_CODE = {
  PYTHON: `# Write your code here
def solution(args):
    pass
`,
  JAVASCRIPT: `// Write your code here
function solution(args) {
    // Your code here
}
`,
  CPP: `// Write your code here
#include <bits/stdc++.h>
using namespace std;

int main() {
    // Your code here
    return 0;
}
`,
  JAVA: `// Write your code here
public class Solution {
    public static void main(String[] args) {
        // Your code here
    }
}
`,
}

export const API_BASE_URL = 'http://localhost:8010'

