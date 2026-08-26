t = int(input())

for i in range(t):
    tamanho = int(input())
    string = input()

    index = -1

    if tamanho > 3:
        for c in range(1,tamanho-1,1):
            if string[c-1] == string[c+1] and string[c] != string[c+1]:
                index = c
                break

        if index == -1: #aabc
            for c in range(1,tamanho-1,1):
                if string[c] != string[c+1] and string[c] != string[c-1]:
                    index = c
                    break

            if index == -1:
                index = 1
    else:
        index = 1

    novaString = ''
    char = ''

    for c in range(len(string)):
        if c != index:
            if char != string[c]:
                novaString+= string[c]
            char = string[c]

    print(len(novaString))


