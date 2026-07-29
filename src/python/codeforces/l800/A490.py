participantes = int(input())
linha = input()

partes = linha.split()

colegas = []
times = []

for i in range(participantes):
    colegas.append(int(partes[i]))

classe_atual = 1
time_atual = []

nao_encontrei = False

while not nao_encontrei:
    nao_encontrei = True
    
    for i in range(participantes):
        if colegas[i] == classe_atual:
            time_atual.append(i+1)
            classe_atual += 1

            nao_encontrei = False
            colegas[i] = 0

        if classe_atual == 4:
            times.append(time_atual)
            time_atual = []
            classe_atual = 1

print(len(times))

if len(times) > 0:
    for i in range(len(times)):
        string = str(times[i])

        string = string.replace("[","")
        string = string.replace("]","")
        string = string.replace(",","")

        print(string)