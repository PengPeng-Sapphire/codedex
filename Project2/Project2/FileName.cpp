#include <iostream>

bool isPrime(int n) {
    if (n <= 1) return false;  // 1 和负数不是素数
    for (int i = 2; i < n; i++) {
        if (n % i == 0) {
            return false;  // 存在因数，说明不是素数
        }
    }
    return true;  // 没有因数，说明是素数
}

int main() {
    int n;
    std::cout << "请输入一个整数：";
    std::cin >> n;

    if (isPrime(n)) {
        std::cout << n << " 是素数" << std::endl;
    }
    else {
        std::cout << n << " 不是素数" << std::endl;
    }

    return 0;
}
