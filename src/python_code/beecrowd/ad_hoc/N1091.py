consultas = int(input())

while consultas != 0:
    pontos_string = input()
    pontos = pontos_string.split()

    cx = int(pontos[0])
    cy = int(pontos[1])

    for i in range(consultas):
        novos_pontos_string = input()
        novos_pontos = novos_pontos_string.split()

        x = int(novos_pontos[0])
        y = int(novos_pontos[1])

        if x == cx or y == cy:
            print("divisa")
        else:
            direcao = ""
            if x > cx:
                if y > cy:
                    direcao = "NE"
                else:
                    direcao = "SE"
            else:
                if y > cy:
                    direcao = "NO"
                else:
                    direcao = "SO"
            print(direcao)

    consultas = int(input())




