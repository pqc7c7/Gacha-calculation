import random
import copy



def cal(x):
    utility = 0
    for i in range(x - 2):
        utility += 1 / (i + 1)
    return utility

x = 20
print(f"你的utility 是：{cal(x)}")


