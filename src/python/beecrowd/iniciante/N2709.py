while True:
    try:
        quantidade_de_moedas = int(input())
        moedas = []

        for i in range(quantidade_de_moedas):
            moedas.append(int(input()))

        salto = int(input())
        index = len(moedas) - 1
        soma = 0
        encontrou_ultimo_valor = False

        while not encontrou_ultimo_valor:
            soma += moedas[index]
            index -= salto

            if index < 0:
                encontrou_ultimo_valor = True

        primo = True
        limite = int(soma**.5)+1

        if soma % 2 != 0:
            if soma > 2:
                for i in range(3,limite,2):
                    if soma % i == 0:
                        primo = False
                        break
            else:
                primo = False
        elif soma != 2:
            primo = False

        if primo:
            print("You’re a coastal aircraft, Robbie, a large silver aircraft.")
        else:
            print("Bad boy! I’ll hit you.")

    except EOFError:
        break