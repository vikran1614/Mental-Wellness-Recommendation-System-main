   
class student:

    school='chaitanya'

    def __init__(self,v1,v2,v3):
        self.v1=v1
        self.v2=v2
        self.v3=v3

    def avg(self):
        return(self.v1+self.v2+self.v3)/3

    @classmethod
    def getschool(cls):
        return cls.school

    @staticmethod
    def info():
        print("this is student class.. in vikram module")


s1=student(34,47,32)
s2=student(89,32,12)

print(s1.avg())
print(student.getschool())


student.info() 