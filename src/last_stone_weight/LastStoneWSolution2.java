package last_stone_weight;

import static java.util.stream.Collectors.toList;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class LastStoneWSolution2 {
	public static int lastStoneWeight(List<Integer> weights) {
		// Write your code here
		int lastIndex = weights.size() - 1;
		for (int i = 0; i < lastIndex; i++) {
			Collections.sort(weights);
			weights.set(lastIndex, weights.get(lastIndex) - weights.get(lastIndex - 1));
			weights.set(lastIndex - 1, -1);
		}
		return weights.get(lastIndex);
		
	}

	public static void main(String[] args) throws IOException {
		List<Integer> weights = new ArrayList<Integer>();
		weights.add(2); // 2, 7, 4, 1, 8, 1
		weights.add(7);
		weights.add(4);
		weights.add(1);
		weights.add(8);
		weights.add(1);

		System.out.println(LastStoneWSolution2.lastStoneWeight(weights));

	}
}
