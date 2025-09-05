import numpy as np
import math
import matplotlib.pyplot as plt

# 你的数据（不考虑重复的那行 719）
x_data = np.array([
    436, 460, 467, 469, 493, 498, 506, 507, 509, 516,
    520, 524, 526, 532, 738, 767, 769, 771, 795, 800,
    809, 811, 815, 818, 822, 826, 828, 832
], dtype=float)
y_data = np.array([
    236, 267, 276, 279, 313, 321, 333, 335, 338, 349,
    355, 363, 366, 375, 829, 912, 918, 924, 998, 1014,
    1043, 1049, 1062, 1073, 1085, 1099, 1105, 1127
], dtype=float)

# -------------------------
# 方法：对 y = k * x^p 取对数线性回归
# 即 ln(y) = ln(k) + p * ln(x)
# -------------------------

# 1) 过滤掉 <=0 的数据，防止取 log 出错（本例都>0）
X = np.log(x_data)
Y = np.log(y_data)

# 2) 对 (X,Y) 做线性拟合   Y = (p) * X + ln(k)
p, ln_k = np.polyfit(X, Y, 1)  # slope = p, intercept= ln(k)
k = math.e ** ln_k

print(f"result:y = {k:.10f} * x^{p:.4f}")

# 3) 计算拟合后的y_pred，看一下和原值对比
y_pred = k * (x_data**p)

for x_i, y_i, y_hat in zip(x_data, y_data, y_pred):
    print(f"atk={x_i}, base={y_i}, nihe={y_hat:.2f}, error={y_hat-y_i:.2f}")

# 4) 画图对比散点与拟合曲线
plt.scatter(x_data, y_data, label="origindata")     # 散点
# 在更平滑的区间画拟合曲线
xx = np.linspace(min(x_data), max(x_data), 100)
yy = k * xx**p
plt.plot(xx, yy, label="y = k * x^p curve")

plt.title("base vs atk")
plt.xlabel("atk")
plt.ylabel("base")
plt.legend()
plt.grid(True)
plt.show()
