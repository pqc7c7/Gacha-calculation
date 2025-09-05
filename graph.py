import matplotlib.pyplot as plt

# 数据
attack = [840, 740, 719, 630, 501, 419]
base_value = [434, 316, 293, 214, 124, 72]
arr1 = [
    436, 460, 467, 469, 493, 498, 506, 507, 509, 516,
    520, 524, 526, 532, 738, 767, 769, 771, 795, 800,
    809, 811, 815, 818, 822, 826, 828, 832
]
attack.extend(arr1)
arr2 = [
    236, 267, 276, 279, 313, 321, 333, 335, 338, 349,
    355, 363, 366, 375, 829, 912, 918, 924, 998, 1014,
    1043, 1049, 1062, 1073, 1085, 1099, 1105, 1127
]
base_value.extend(arr2)

# 绘制折线图（用 marker='o' 展示各点）
plt.plot(attack, base_value, marker='o')

plt.title(" ATK and DMG Base")
plt.xlabel("ATK")
plt.ylabel("DMG Base")
plt.grid(True)  # 可选，用来让背景带网格

plt.show()
