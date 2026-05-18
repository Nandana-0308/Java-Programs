package youtube.freeCodeCamp.Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class twoSum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array size ");
		int n = sc.nextInt();
		int[] nums = new int[n];
		System.out.println("Enter the elements ");

		for (int i = 0; i <= nums.length - 1; i++) {
			nums[i] = sc.nextInt();

		}

		System.out.println("Enter the target value ");
		int target = sc.nextInt();

		int[] result = twoSum(nums, target);

		if (result.length == 2) {
			System.out.println("Indices: " + Arrays.toString(result));
		} else {
			System.out.println("No pair found");
		}
	}

	public static int[] twoSum(int[] nums, int target) {

		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i <= nums.length; i++) {

			int complement = target - nums[i];
			if (map.containsKey(complement)) {
				return new int[] { map.get(complement), i

				};
			}
			map.put(nums[i], i);

		}

		return new int[] {};

	}

}
