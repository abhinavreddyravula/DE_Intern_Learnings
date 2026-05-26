from my_packages import add, multiply

print(add(2, 3))
print(multiply(4, 5))
print("Relative imports used inside package")

try:
    from my_packages import divide
except ImportError:
    print("Function does not exist")

