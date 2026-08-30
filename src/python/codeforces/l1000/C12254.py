t = int(input())

for i in range(t):
    n = int(input())

    aString = input()
    bString = input()
    
    if aString != bString:

        if n < 3:
            print("NO")

        else:
            lenA = aString.count("1")
            lenB = bString.count("1")

            if lenA != lenB:
                print("NO")

            else:
                paresA = 0
                paresB = 0
                
                for l in range(n):
                    if aString[l] == '1':
                        if l % 2 == 0:
                            paresA += 1
                    if bString[l] == '1':
                        if l % 2 == 0:
                            paresB += 1

                if paresA == paresB:
                    print("YES")
                else:
                    print("NO")
    else:
        print("YES")