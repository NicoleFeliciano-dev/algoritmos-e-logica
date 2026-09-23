t = int(input())

for i in range(t):
    tamanho = int(input())
    array = list(map(int,input().split()))

    turno = 1

    while len(array) > 1:
        possivel_novo_turno = False

        for k in range(len(array)-1):
            if array[k] != array[k+1]:
                possivel_novo_turno = True

                array[k] = turno
                array.pop(k+1)

                if turno == 1:
                    turno = 0
                else:
                    turno = 1

                break

        if not possivel_novo_turno:
            break

    if array[0] == 1:
        print("Bessie")
    else:
        print("Elsie")

                

