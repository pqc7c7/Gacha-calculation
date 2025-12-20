import random

def draw(pities):
	rate = 0.04
	count = 0
	pity = pities
	while True:
		get = random.random()
		count += 1
		pity += 1

		if pity > 79:
			return count, 1

		if get < rate:
			getup = random.random()
			if getup < 0.25:
				return count, 1
			return count, 0

		
		if count >= 39:
			rate = 1


def cal():
	n = 0
	v = 0
	pities = 0
	times = 100000
	for i in range(times):
		draws, ups = draw(pities)
		pities += draws
		if ups == 1:
			pities = 0
		n += draws
		v += ups
	return n/v

print(f"You need {cal():.2f} draws to get an up")