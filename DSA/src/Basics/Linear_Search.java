package Basics;

public class Linear_Search {

	public static void main(String[] args) {
		int arr[] = { 12, 34, 54, 6, 78, 32, 45 };
		int target = 45;

		int result = linearSearch(arr, target);

		if (result > -1)
			System.out.println("The element is in " + result + " position");
		else
			System.out.println("Element not found");

	}

	public static int linearSearch(int[] nums, int n) {

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == n)
				return i;
		}
		return -1;

	}
}
