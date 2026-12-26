texto1 = input()
texto2 = input()

parte = texto1.split()

x1 = float(parte[0]);
y1 = float(parte[1]); 

parte = texto2.split()

x2 = float(parte[0]);
y2 = float(parte[1]);

distanciaQuadrada = (x2-x1)**2 + (y2-y1)**2
distancia = distanciaQuadrada ** (1/2)

print(f"{distancia:.4f}")