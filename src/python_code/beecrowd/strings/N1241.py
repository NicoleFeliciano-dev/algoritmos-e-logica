n = int(input())

for i in range(n):
    string = input()
    partes = string.split()

    a = partes[0]
    b = partes[1]

    tamanho_a = len(a)
    tamanho_b = len(b)

    if a > b:
        a = a[tamanho_a-tamanho_b:tamanho_a]
 
    if b in a:
        print("encaixa")
    else:
        print("nao encaixa")