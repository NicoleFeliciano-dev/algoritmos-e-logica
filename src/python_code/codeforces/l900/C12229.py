n = int(input())

for i in range(n):
    tamanho = int(input())
    vetor = []

    array = input()
    partes = array.split()

    valor_positivo = -1

    for j in range(tamanho):
        part_int = int(partes[j])
        vetor.append(part_int)

        if part_int > 0:
            valor_positivo = j
            
    operacoes = 0

    lista_alteracoes = ""
    indices = []

    indice_atual = 0
    indice_anterior = indice_atual

    if valor_positivo != -1:
        for v in range(len(vetor)-1,-1,-1):
            if v <= valor_positivo:
                if vetor[v] > 0:
                    indice_atual = 1
                else:
                    indice_atual = -1

                if indice_atual != indice_anterior:
                    operacoes += 1
                    indices.append(v+1)

                indice_anterior = indice_atual

    lista_alteracoes = str(indices)
    lista_alteracoes = lista_alteracoes.replace("[","")
    lista_alteracoes = lista_alteracoes.replace("]","")
    lista_alteracoes = lista_alteracoes.replace(",","")

    print(operacoes)
    print(lista_alteracoes)



