

class computer:

    def __init__(self):
        self.name="vikram"
        self.age=20


    def compare(self,other):
        if self.age==other.age:
            return True
        else:
            return False

c1=computer()
c1.age=22
c2=computer()

if c1.compare(c2):
    print("they are same")
else:
    print("the are different")


print(c1.name) 
print(c2.name)
