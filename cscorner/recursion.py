import sys

sys.setrecursionlimit(2500)

print(sys.getrecursionlimit())

i=1

def greet():
    global i
    i+=1
    print("vikram",i)
    greet()


greet()    