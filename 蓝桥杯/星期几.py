import os
import sys

# 请在此输入您的代码


w = int(input())
n = int(input())

w = (w + n % 7 + 7) % 7

if w == 0:
    print(7)
else:
    print(w)