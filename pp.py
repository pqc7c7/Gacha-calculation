import matplotlib.pyplot as plt

# 表中数据（只保留不重复的）
attack_list = [419, 501, 630, 719, 740, 840]
base_list   = [ 72, 124, 214, 293, 316, 434]

# 选取“最小攻击力 419、基础值 72”这一行当参考点
ref_attack = 419
ref_base   = 72

# 准备计算增幅后的 (x,y)
x_data = []  # 攻击力增幅%
y_data = []  # 基础值增幅%

for atk, val in zip(attack_list, base_list):
    # 攻击力增幅%
    inc_atk = (atk - ref_attack) / ref_attack * 100
    # 基础值增幅%
    inc_base = (val - ref_base) / ref_base * 100
    x_data.append(inc_atk)
    y_data.append(inc_base)

# 绘图
plt.plot(x_data, y_data, marker='o')  # 也可用 plt.scatter(x_data, y_data)
plt.title("ATKup% vs. BASEup%（ 419 → 72）")
plt.xlabel("ATKup(%)")
plt.ylabel("BASEup(%)")
plt.grid(True)

# 为了直观，可把各点标注一下原始(Atk,Base)数据
for i, (xa, ya) in enumerate(zip(x_data, y_data)):
    plt.annotate(f"{attack_list[i]}->{base_list[i]}", (xa, ya))

plt.show()
