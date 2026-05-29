

class pycharm:

    def execute(self):
        print("compiling")
        print("return")
    
class myeditor:

    def execute(self):
        print("spell check")
        print("convertion check")
        print("running")

class Laptop:

   def code(self,ide):
       ide.execute()


ide=myeditor()

lap1=Laptop()
lap1.code(ide)     