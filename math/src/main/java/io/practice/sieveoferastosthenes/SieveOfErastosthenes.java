package io.practice.sieveoferastosthenes;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// algo: start from p=2 till n -> loop from 2p till n by increment 1 and mark factors of p -> find the next smallest no
// not marked i.e., prime and add to ans otherwise all primes are found and exit outer loop
public class SieveOfErastosthenes {
    static List<Integer> solve(int n) {
        List<Integer> ans = new ArrayList<>();
        Set<Integer> marker = new HashSet<>();
        for (int p = 2; p <= n; p++) {
            if(marker.contains(p)) continue;
            ans.add(p);
            for (int i = 2*p; i <= n; i+=p) {
                marker.add(i);
            }
        }
        return ans;
    }

    // tc: inner loop does n/p work but only when p is prime
    // thus, total work done by inner is "harmonic summation of all primes till n" i.e. log(log(n))
    // hence, total tc = n*log(log(n))
}
