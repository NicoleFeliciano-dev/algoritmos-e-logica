n = int(input())

for _ in range(n):
    palavra = input()

    if len(palavra) > 10:
        palavra = palavra[0] + str(len(palavra)-2) + palavra[-1]

    print(palavra)