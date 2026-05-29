

def person (name,**data):

    print(name)

    for i,j in data.items():
        print(i,j)

person('vikram',age=20,city='tirupati',mob=9346834419)
