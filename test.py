import math
import random

def trial(x):
	a = 116
	b = 108
	vm = a + math.floor(a * (0.3 + 0))
	vt = b + math.floor(b * 0.3)

	moveValueForM = math.floor(10000/vm)
	moveValueForT = math.floor(10000/vt)

	m = moveValueForM
	t = moveValueForT

# 	print(m)
# 	print(t)

# trial(0)

	count = 0

	for i in range(2000):
		m = m - 1
		t = t - 1

		if t == 0:
			t = moveValueForT
			count = count + 1


		if m == 0:
			m = moveValueForM
			rand_float = random.random()
			if rand_float < 1:
				m = max(0, math.floor(m - 0.2 * moveValueForM))
				t = max(0, math.floor(t - 0.2 * moveValueForT))

			rand_float2 = random.random()
			if rand_float2 < x:
				m = max(0, math.floor(m - 0.2 * moveValueForM))
				t = max(0, math.floor(t - 0.2 * moveValueForT))


			if t == 0:
				t = moveValueForT
				count = count + 1

			print(f"m is {m}")
			print(f"t is {t}")
			print(f"count is {count}")




	return count


def run():
	origin = trial(0)
	withPortrait = trial(0.2)

	# print(origin)
	# print(withPortrait)
	x = withPortrait/origin
	x = x - 1

	return x

# run()

print(f"Increasing {run():.4f} times")


