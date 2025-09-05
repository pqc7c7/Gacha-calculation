import random
import copy

init_position = 0
number_of_people = 2
init_time = 100
init_point = 0
christia = False
shawna = False
chivvy = False



# 设置初始地点
list2 = [
    ["auditorium", 0, [0, 7, 5, 10, 8, 4, 3], [750, 380]],
    ["casino", 0, [1, 7, 5], [420, 600]],
    ["arena", 0, [2, 3, 11, 4, 6], [1150, 200]],
    ["church", 0, [3, 0, 2, 4, 7], [950, 200]],
    ["hospital", 0, [4, 0, 2, 3, 8, 6], [1015, 430]],
    ["lecture", 0, [5, 0, 1, 10], [620, 500]],
    ["mall", 0, [6, 2, 4, 9, 11], [1255, 400]],
    ["museum", 0, [7, 0, 1, 3], [400, 170]],
    ["park", 0, [8, 0, 4, 10], [990, 650]],
    ["playland", 0, [9, 6], [1550, 720]],
    ["residence", 0, [10, 0, 5, 8], [790, 600]],
    ["stadium", 0, [11, 2, 6], [1520, 320]]
]


# 初始化最右边的数字，数字越大，随机出来的人数越多
for i in range(12):
    poss = random.randint(100, 160)
    list2[i].append(poss)

# 初始化每个地点的人数
for i in range(5000):
    x = random.randint(0, 11)
    dice = random.randint(90, 150)

    while dice > list2[x][4]:
        x = random.randint(0, 11)
        dice = random.randint(90, 140)

    y = list2[x][1]
    y += 1
    list2[x][1] = y

# 初始化结束


def timecons(a,b):
    time_x = abs(list2[a][3][0] - list2[b][3][0])
    time_y = abs(list2[a][3][1] - list2[b][3][1])
    round_time = int((time_x + time_y) / 50)
    return round_time


while init_time > 0:
    #算出获得的分数
    round_point = int(number_of_people * list2[init_position][1] / 200) + random.randint(-1, 1)

    if round_point < 0:
        round_point = 0

    init_point += round_point
    list2copy = copy.deepcopy(list2)

    # 如果一个地点的人数超过800，那么他会自动清零
    for i in range(12):
        if list2copy[i][1] > 800:
            list2[i][1] = 0
            # 大于800，人数会被平均分配到相邻的地点
            for z in list2copy[i][2][1:]:
                list2[z][1] += int(list2copy[i][1] / (len(list2copy[i][2])) - 1)

    list2copy = copy.deepcopy(list2)

    # 把自己和相邻地点的坐标的总人数相加
    for y in list2copy:
        sum = 0
        for z in y[2]:
            sum += list2copy[z][1]

        # 如果总数大于0，就按照自己本身的人数而重新分配
        for z in y[2]:
            if sum > 0:
                change = int(list2copy[z][1] / sum * y[1])
            else:
                change = 0

            list2[z][1] += change

    zsum = 0
    # 计算总人数，减少差值
    for i in range(12):
        z = list2[i][1] - list2copy[i][1]
        list2[i][1] = z
        zsum += z


    available_location = copy.deepcopy(list2[init_position][2])
    available_location.remove(init_position)

    for location in available_location:
        print(str(location) + "--人数:"+ str(list2[location][1]) + "--时间： " + str(timecons(location, init_position)))

    oldposition = init_position
    init_position = int(input("请在"+ str(available_location) + "选择要去的地方"))
    while init_position not in available_location:
        init_position = int(input("无效选择， 请在" + str(available_location) + "选择要去的地方"))

    init_time -= timecons(oldposition,init_position)

    if init_time < 90 and christia != True:
        print("-----------------你的队友在地点9出现了---------")
        if init_position == 9:
            number_of_people +=1
            christia = True
    if init_time < 70 and shawna != True:
        print("-----------------你的队友在地点7出现了---------")
        if init_position == 7:
            number_of_people += 1
            shawna = True
    if init_time < 50 and chivvy != True:
        print("-----------------你的队友在地点5出现了---------")
        if init_position == 5:
            number_of_people += 1
            chivvy = True

    time1 = str(init_time)
    point1 = str(init_point)
    print("你的链接为" + str(number_of_people))
    print("你获得了的点数为"+ str(round_point))
    print("剩下的时间是" + time1)
    print("当前的点数是" +point1)
    if init_time > 0:
        print("给出下一个你要出发的地点吧!")
    else:
        print("你输了")

    if init_point > 99:
        print("你赢了")
        print("剩下的时间是" + time1)
        print("当前的点数是" + point1)
        break
