public class SmallestSubarray {

    // Menghitung jumlah elemen subarray dari index start sampai end (inklusif)
    public int sumSubarray(int[] arr, int start, int end) {
        int sum = 0;
        for (int i = start; i <= end; i++) {
            sum += arr[i];
        }
        return sum;
    }

    // Mencari panjang subarray terkecil mulai dari index start yang jumlahnya = target
    // Mengembalikan panjang subarray, atau Integer.MAX_VALUE jika tidak ditemukan
    public int findSmallestFrom(int[] arr, int start, int target) {
        int minLen = Integer.MAX_VALUE;
        for (int end = start; end < arr.length; end++) {
            if (sumSubarray(arr, start, end) == target) {
                int len = end - start + 1;
                if (len < minLen) minLen = len;
                break; // karena semua elemen positif, tidak perlu lanjut
            }
        }
        return minLen;
    }

    // Mencari panjang subarray terkecil yang jumlahnya = target
    public int smallestSubarrayLength(int[] arr, int target) {
        if (arr == null || arr.length == 0) return 0;

        int minLen = Integer.MAX_VALUE;
        for (int start = 0; start < arr.length; start++) {
            int len = findSmallestFrom(arr, start, target);
            if (len < minLen) minLen = len;
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}