from abc import ABC, abstractmethod

class computer(ABC):
    @abstractmethod
    def process(self):
        pass 


class Laptop(computer):
    def procss(self):
        print("its runnng")



class programmer:
    def work (self,com):
        print("solving Bugs")
        com.process()

#com=computer()
com1=Laptop()
    
#com.process()
prog1=Programmer()
prog1.work(com1)
    
