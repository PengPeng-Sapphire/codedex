#include <iostream>
using namespace std;

// 递归实现三分查找
int ternarySearchRecursive(int arr[], int left, int right, int target) {
    if (left > right) return -1; // 未找到

    int mid1 = left + (right - left) / 3;
    int mid2 = right - (right - left) / 3;

    if (arr[mid1] == target) return mid1;
    if (arr[mid2] == target) return mid2;

    if (target < arr[mid1]) {
        return ternarySearchRecursive(arr, left, mid1 - 1, target); // 在左段查找
    }
    else if (target > arr[mid2]) {
        return ternarySearchRecursive(arr, mid2 + 1, right, target); // 在右段查找
    }
    else {
        return ternarySearchRecursive(arr, mid1 + 1, mid2 - 1, target); // 在中间段查找
    }
}

int main() {
    int arr[] = { 1, 3, 5, 7, 9, 11, 13, 15, 17, 19 };
    int n = sizeof(arr) / sizeof(arr[0]);
    int target = 7;

    int result = ternarySearchRecursive(arr, 0, n - 1, target);
    if (result != -1)
        cout << "找到目标值 " << target << " 于索引 " << result << endl;
    else
        cout << "未找到目标值 " << target << endl;

    return 0;
}
