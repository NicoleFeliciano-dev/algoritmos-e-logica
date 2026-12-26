while True:
    try:
        linha = input()
        partes = linha.replace(" ","")

        print(partes)

    except EOFError:
        break