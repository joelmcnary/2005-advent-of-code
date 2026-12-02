/*
 * Created on Dec 17, 2025
 */
package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class PartitionCalculator {

	public static int totalNumberOfPartitions(int n) {
		return numberOfPartitionsOfAtMostPartCount(n, n);
	}

	public static int numberOfPartitionsOfAtMostPartCount(int n, int k) {
		int totalPartitions = 0;
		for (int index = 1; index <= k; index++) {
			totalPartitions += numberOfPartitionsWithExactPartCount(n, index);
		}

		return totalPartitions;
	}

	private static int numberOfPartitionsWithExactPartCount(int n, int k) {
		if (k == 1 || k == 0) {
			return 1;
		}

		if (k > n || k < 1) {
			return 0;
		}
		return numberOfPartitionsWithExactPartCount(n - 1, k - 1) + numberOfPartitionsWithExactPartCount(n - k, k);
	}

	// Returns all partitions of a number n
	public static List<Partition> partition(int n) {
		return partitionWithMaxPartCount(n, n, false);
	}

	public static List<Partition> partitionWithMaxPartCount(int n, int j) {
		return partitionWithMaxPartCount(n, j, false);
	}

	//Non-standard for regular integer partitions.
	//However, for the case where the partition components correspond to choices
	//and those choices are not equivalent, pad with 0s so that anagrams are
	//calculated correctly for all choices.
	//For exaple. to distribute 5 over three coices A,B,and C (only considering the 5 partition)
	//You need to anagram over 3 parts, so it needs to return (5, 0, 0), so that it produces the
	//anagrams (5,0,0), (0,5,0), and (0,0,5), corresponding to choising A, B, and C those many times
	//Likewise, (4,1) needs to be (4,1,0) to anagram to (4,1,0), (4,0,1), (0,4,1), (0,1,4), (1,0,4), and (1,4,0)
	public static List<Partition> partitionWithMaxPartCount(int n, int j, boolean padToMax) {
		List<Partition> retVal = new ArrayList<>();

		List<List<Integer>> partitions = doPartitionWithMaxPartCount(n, j);
		for (List<Integer> partition : partitions) {
			if(padToMax && partition.size() < j) {
				partition = new ArrayList<>(partition);
				while(partition.size() < j) {
					partition.add(Integer.valueOf(0));
				}
			}
			retVal.add(new Partition(partition));
		}

		return retVal;
	}
	
	public static List<Partition> partitionWithExactPartCount(int n, int j){
		return doPartitionWithMaxPartCount(n, j).stream().filter(p -> p.size() == j).map(p->new Partition(p)).toList();
	}

	private static List<List<Integer>> doPartitionWithMaxPartCount(int n, int j) {
		if (j == 0) {
			return Collections.emptyList();
		}
		List<List<Integer>> retVal = new ArrayList<>();
		for (int y = 0; y < n; y++) {
			List<Integer> basisList = new ArrayList<>();
			basisList.add(Integer.valueOf(n - y));
			if (y == 0) {
				retVal.add(basisList);
			} else {
				List<List<Integer>> yPartitions = doPartitionWithMaxPartCount(y, j - 1);
				for (List<Integer> yPartition : yPartitions) {
					// Ignore everything with a partition component > n-y, as that
					// has already been covered
					if (canInclude(yPartition, n - y)) {
						List<Integer> toAdd = new ArrayList<>(basisList);
						toAdd.addAll(yPartition);
						retVal.add(toAdd);
					}
				}
			}
		}
		return retVal;
	}

	private static boolean canInclude(List<Integer> partition, int max) {
		for (Integer part : partition) {
			if (part > max) {
				return false;
			}
		}
		return true;
	}

	public static void main(String argv[]) {
		testMost(9, 3);
		testExact(8, 4);
		testExact(9, 3);
		testExact(9, 2);
		testExact(9, 1);
		testMost(54, 3);
		testCount(5);
		testPartitions(5);
		testPartitionsOfMax(5, 2);
		testPartitionsOfMax(5, 3);
		
		testPartitionAnagrams(List.of(1,2,3));
		testPartitionAnagrams(List.of(5,0,0));
	}

	private static void testPartitionAnagrams(List<Integer> roots) {
		Partition partition = new Partition(roots);
		List<List<Integer>> allAnagrams = partition.getAllAnagrams();
		System.out.printf("There are %d anagrams of partition %s%n", partition.getNumberOfAnagrams(), partition);
		for(List<Integer> anagram : allAnagrams) {
			System.out.printf("\t%s%n", anagram);
		}
		
	}

	private static void testPartitionsOfMax(int n, int j) {
		List<Partition> partitions = partitionWithMaxPartCount(n, j);
		for (Partition partition : partitions) {
			System.out.printf("%s%n", partition.getCanonicalPlusString());
		}
	}

	private static void testPartitions(int n) {
		List<Partition> partitions = partition(n);
		for (Partition partition : partitions) {
			System.out.printf("%s%n", partition.getCanonicalPlusString());
		}

	}

	private static void testExact(int n, int k) {
		System.out.printf("p_%d(%d) = %d%n", k, n, numberOfPartitionsWithExactPartCount(n, k));
	}

	private static void testCount(int n) {
		System.out.printf("p(%d) = %d%n", n, totalNumberOfPartitions(n));
	}

	private static void testMost(int n, int k) {
		System.out.printf("E(p_%d(%d)) = %d%n", k, n, numberOfPartitionsOfAtMostPartCount(n, k));

	}
}
