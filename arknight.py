import random

def draw():
	rate = 0.02
	count = 0
	while True:
		get = random.random()
		count += 1

		if get < rate:
			return count
		
		if count > 50:
			rate += 0.02


def cal():
	n = 0
	times = 100000
	for i in range(times):
		n += draw()
	return n/times

print(f"You need {cal():.2f} draws to get an ssr")