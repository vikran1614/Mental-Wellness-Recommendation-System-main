def count(lst):
    even=0
    odd=0

    for i in lst:
        if i%2==0:
            even+=1
        else:
            odd+=1

    return even,odd

lst=[2,4,17,29,60,12,23,61]

even,odd=count(lst)

print("even:{} and odd:{}".format(even,odd))