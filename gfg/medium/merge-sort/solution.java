class Solution {
    void mergeSort(int arr[], int l, int r) {
        if (l >= r) return;

        int mid = (l + r) / 2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid + 1, r);

        int[] temp = new int[r - l + 1];
        int i = l, j = mid + 1, k = 0;

        while (i <= mid || j <= r) {
            if (j > r || (i <= mid && arr[i] <= arr[j])) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        for (int p = 0; p < temp.length; p++) {
            arr[l + p] = temp[p];
        }
    }
}
