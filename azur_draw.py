import random




def draw():
	rate = 0.01
	count = 0
	while True:
		get = random.random()
		count += 1

		if get < rate:
			return count
		
		if count > 66:
			rate += 0.15


def cal():
	n = 0
	times = 100000
	for i in range(times):
		n += draw()
	return n/times

print(f"You need {cal():.2f} draws to get an ssr")