class student:

    def __init__(self,name,rollno):
        self.name=name
        self.rollno=rollno
        self.lap=self.laptop()


    def show(self):
        print(self.name,self.rollno)
        self.lap.show()

    class laptop:

        def __init__(self):
            self.brand='hp'
            self.cpu='i3'
            self.ram='4'


        def show(self):
            print(self.brand,self.cpu,self.ram)

s1=student('vikram',7)
s2=student('sreelatha',2)


s1.show()


