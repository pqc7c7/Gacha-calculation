import random

rate = 0.015


def draw():
	count = 0
	up = 0
	while up < 5:
		get = random.random()
		count += 1

		if get < rate:
			up += 1
		
		if count % 200 == 0:
			up += 1

	return count

def cal():
	n = 0
	times = 100000
	for i in range(times):
		n += draw()
	return n/times

print(f"You need {cal():.2f} draws to get an up")