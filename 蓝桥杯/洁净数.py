import os
import sys

# 请在此输入您的代码

n = int(input())
count = 0

for i in range(1,n+1,1):
  flag = True
  while i != 0 and flag:
    if i % 10 == 2:
      flag = False
    i = i // 10
  if flag == True:
    count += 1


print(count)