/*
 * Question: Order generic tasks so prerequisites occur before dependent tasks.
 * Input: Test depends on Build; Build depends on Compile
 * Output: [Compile, Build, Test]
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class DependencyOrder {
    static <T> void visit(T task, Map<T,List<T>> deps, Set<T> active,
                          Set<T> done, List<T> result) {
        if (done.contains(task)) return;
        // Detect circular dependencies during traversal.
        if (!active.add(task)) throw new IllegalArgumentException("Cycle");
        for (T dependency : deps.getOrDefault(task, Collections.emptyList()))
            visit(dependency, deps, active, done, result);
        active.remove(task);
        done.add(task);
        result.add(task);
    }
    public static void main(String[] args) {
        Map<String,List<String>> deps = new LinkedHashMap<>();
        deps.put("Test", List.of("Build"));
        deps.put("Build", List.of("Compile"));
        List<String> result = new ArrayList<>();
        // Visit every task and its prerequisites.
        Set<String> done = new HashSet<>();
        for (String task : deps.keySet()) visit(task, deps, new HashSet<>(), done, result);
        System.out.println(result);
    }
}
