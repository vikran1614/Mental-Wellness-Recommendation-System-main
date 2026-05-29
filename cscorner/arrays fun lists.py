def update(list):
     
     print(id(list))


     lst[1]=25
     print(id(lst))
     print("x",lst)

lst=[10,20,30]
print(id(lst))
update(lst)
print("lst",lst)