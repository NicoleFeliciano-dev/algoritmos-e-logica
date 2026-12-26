linha = input().split('+')

numeros = {
    '1':0,
    '2':0,
    '3':0
}

for n in linha:
    numeros[n] += 1

organizado = []
for num in numeros:
    for v in range(numeros[num]):
        organizado.append(num)

print('+'.join(organizado))