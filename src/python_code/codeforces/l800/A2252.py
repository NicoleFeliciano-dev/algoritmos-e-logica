t = int(input())

for c in range(t):
    tamanho = int(input())
    lista = list(map(int,input().split()))

    valores = {}
    novaLista = []

    for l in range(len(lista)):
        chave = str(lista[l])
        if chave not in valores:
            valores[chave] = 0
        valores[chave] += 1

    valores = dict(sorted(valores.items(), key=lambda item: item[1], reverse=True))

    grupo = 0

    while len(valores) != 0:
        index = list(valores.keys())[grupo]

        if valores[index] > 0:
            valores[index] -= 1
            novaLista.append(int(index))

        if valores[index] == 0:
            valores.pop(index,None)

        grupo += 1

        if grupo > min(1,len(valores)-1):
            grupo = 0

    soma = 0

    for i in range(len(novaLista)):
        soma += novaLista[i]
        
        if i < len(novaLista)-1:
            if novaLista[i] == novaLista[i+1]:
                soma += novaLista[i+1]
                break

    print(soma)