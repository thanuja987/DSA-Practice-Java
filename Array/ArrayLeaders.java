Given an array arr[] of non-negative integers, find all the leaders in the array.

An element is considered a leader if it is greater than or equal to all the elements to its right side.
The rightmost element is always a leader.
Note: The leaders must be returned in the same relative order as they appear in the original array.

Examples:

Input: arr[] = [16, 17, 4, 3, 5, 2]
Output: [17, 5, 2]
Explanation: Note that there is nothing greater on the right side of 17, 5 and, 2.
Input: arr[] = [10, 4, 2, 4, 1]
Output: [10, 4, 4, 1]
Explanation: Note that both of the 4s are in output, as to be a leader an equal element is also allowed on the right. side
Input: arr[] = [5, 10, 20, 40]
Output: [40]
Explanation: When an array is sorted in increasing order, only the rightmost element is leader.
Input: arr[] = [30, 10, 10, 5]
Output: [30, 10, 10, 5]
Explanation: When an array is sorted in non-increasing order, all elements are leaders.
Constraints:

1 ≤ arr.size() ≤ 106
0 ≤ arr[i] ≤ 106

BRUTEFORCE:
// TC = O(N²)
// SC = O(N)

class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>();

        // Traverse each element
        for (int i = 0; i < arr.length; i++) {

            boolean leader = true; // Assume current element is a leader

            // Check all elements on the right side
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] < arr[j]) {
                    leader = false; // Not a leader
                    break;
                }
            }

            // If leader is true, add it to the list
            if (leader) {
                list.add(arr[i]);
            }
        }

        return list; // Return leaders in original order
    }
}




    
OPTIMALCODE:
// TC = O(N)
// SC = O(N)

class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>();

        int max = arr[arr.length - 1]; // Last element is always a leader
        list.add(max); // Add last element to the list

        // Traverse the array from right to left
        for (int i = arr.length - 2; i >= 0; i--) {

            // Check if current element is greater than or equal to max
            if (arr[i] >= max) {

                list.add(arr[i]); // Add current element to leaders list

                max = arr[i]; // Update maximum element
            }
        }

        Collections.reverse(list); // Reverse to get leaders in original order

        return list; // Return the leaders list
    }
}
