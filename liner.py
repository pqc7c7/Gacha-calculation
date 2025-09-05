import matplotlib.pyplot as plt

# 你的数据
atk = [
    436, 460, 467, 469, 493, 498, 506, 507, 509, 516,
    520, 524, 526, 532, 738, 767, 769, 771, 795, 800,
    809, 811, 815, 818, 822, 826, 828, 832
]
base = [
    236, 267, 276, 279, 313, 321, 333, 335, 338, 349,
    355, 363, 366, 375, 829, 912, 918, 924, 998, 1014,
    1043, 1049, 1062, 1073, 1085, 1099, 1105, 1127
]

# 将 (攻击力, 基础值) 打包并按攻击力升序排序
pairs = list(zip(atk, base))
pairs.sort(key=lambda x: x[0])  # 按攻击力 x[0] 排序

# 拆开排序后的结果
atk_sorted  = [p[0] for p in pairs]
base_sorted = [p[1] for p in pairs]

print("相邻点之间的斜率 (DeltaY / DeltaX):")
for i in range(len(atk_sorted) - 1):
    dx = atk_sorted[i+1] - atk_sorted[i]
    dy = base_sorted[i+1] - base_sorted[i]
    slope = dy / dx
    print(f"Between x={atk_sorted[i]} and x={atk_sorted[i+1]}, slope = {slope:.3f}")
# 画出所有点并连线
plt.plot(atk_sorted, base_sorted, marker='o')
plt.title("Attack vs. BaseValue")
plt.xlabel("Attack")
plt.ylabel("Base Value")
plt.grid(True)
plt.show()

