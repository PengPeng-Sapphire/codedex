import os
import sys

# 请在此输入您的代码

n = int(input())

for i in range(n):
    N, X = map(int, input().split())
    if X >= (N+1) // 2:
        print("YES")
    else:
        print("NO")


