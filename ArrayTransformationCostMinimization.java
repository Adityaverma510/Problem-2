import java.util.*;

public class ArrayTransformationCostMinimization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        for (int i = 0; i < N; i++)
            A[i] = sc.nextInt();
        int K = sc.nextInt();
        sc.close();

        System.out.println(minOperations(A, K));
    }

    private static long minOperations(int[] A, int K) {
        int N = A.length;
        int mod = A[0] % K;
        for (int i = 1; i < N; i++) {
            if (A[i] % K != mod)
                return -1;
        }

        long[] normalized = new long[N];
        for (int i = 0; i < N; i++)
            normalized[i] = A[i] / K;

        Arrays.sort(normalized);
        long median = normalized[N / 2];

        long operations = 0;
        for (long val : normalized)
            operations += Math.abs(val - median);

        return operations;
    }
}
