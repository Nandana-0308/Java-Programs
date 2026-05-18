package Basics;

public class Binary_Search {
	public static void main(String[] args) {
		int arr[] = { 12, 34, 54, 6, 78, 32, 45 };
		int target = 45;

		int result = binarySearch(arr, target, 0, arr.length - 1);

		if (result > -1)
			System.out.println("The element is in " + result + " position");
		else
			System.out.println("Element not found");

	}

	public static int binarySearch(int[] nums, int n, int low, int high) {

		// Repeat until the pointers low and high meet each other
		while (low <= high) {

			// get index of mid element
			int mid = low + (high - low) / 2;

			// if element to be searched is the mid element
			if (nums[mid] == n)
				return mid;

			// if element is greater than mid element
			// search only the right side of mid
			if (n > nums[mid])
				low = mid + 1;

			// if element is less than mid element
			// search only the left side of mid
			else
				high = mid - 1;
		}

		return -1;

	}
}
