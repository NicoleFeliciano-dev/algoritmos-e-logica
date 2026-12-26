import math
import sys

def main():
    dados = sys.stdin.read().split()
    if not dados:
        return
    
    n = int(dados[0])
    numeros = []

    for i in range(n):
        numeros.append(int(dados[i+1]))

    limite = math.isqrt(max(numeros))
    primos = [True] * (limite + 1)

    primos[0] = False
    primos[1] = False

    for i in range(2,len(primos)):
        if primos[i]:
            for j in range(i*2,len(primos),i):
                primos[j] = False

    for num in numeros:
        quadrado = math.isqrt(num)
        vale = False

        if quadrado*quadrado == num:
            vale = primos[quadrado]

        if vale:
            print('YES')
        else:
            print('NO')

if __name__ == '__main__':
    main()