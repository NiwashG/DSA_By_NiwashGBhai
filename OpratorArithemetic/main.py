n=7
for i in range((n+4)//2):
    for j in range(n+1):
        if j==n:
            print("e",end="")
        else:
            print(" ",end='')    
        # print("|",end='')
    print()
for i in range(n//2+1):
    for j in range(i):
        print(" ",end="")
    for j in range(n-2*i):
        print("*",end='') 
    for j in range(i):
        print(" ",end="") 
    for j in range(1):
        print("e",end="")          
    print()
for i in range(n//2):
    for i in range(n):
        print(" ",end='')
    for j in range(1):
        print("e",end="")     
    print()            
print()        