package org.oramnixe.year2026;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {
    static void main() throws IOException {
        /*var inputTest = Utils.readInputFile("inputs/year2026/day1/day1-test.txt");
        solve(inputTest);*/

        var input = Utils.readInputFile("inputs/year2026/day1/day1.txt");
        solve(input);
    }

    private static void solve(List<String> input) {
        var ids = new HashMap<Integer, Integer>();

        for (var string : input) {
            var value = Integer.valueOf(string);
            ids.put(value, ids.getOrDefault(value, 0) + 1);
            //System.out.println(value);
        }

        get3Most(ids);
        get3Least(ids);
    }

    private static void get3Most(HashMap<Integer, Integer> ids) {
        var value = 1;
        var i = 0;
        for (var test : ids.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).toList()) {
            if (i >= 3) { break; }
            value *= test.getKey();
            i++;
            //System.out.println("One of the 3 most : " + test.getKey() + " => " + test.getValue());
        }
        System.out.println("Value for the 3 most => " + value);
    }

    private static void get3Least(HashMap<Integer, Integer> ids) {
        var value = 1;
        var i = 0;
        for (var test : ids.entrySet().stream().sorted(Map.Entry.comparingByValue()).toList()) {
            if (i >= 3) { break; }
            value *= test.getKey();
            i++;
            //System.out.println("One of the 3 least : " + test.getKey() + " => " + test.getValue());
        }
        System.out.println("Value for the 3 least => " + value);
    }
}
