import os
import sys

# 请在此输入您的代码

n = int(input())
sum = 0

for i in range(1,n+1,1):
    should_add = False
    j = i
    while j != 0 and should_add ==False:
        if j % 10 == 2 or j % 10 == 0 or j % 10 == 1 or j % 10 == 9:
            should_add = True
        j = j // 10
    
    if should_add == True:
        sum = sum + i

print(sum)

            
