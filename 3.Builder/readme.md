## Think of it like this

### STEPS TO DO IT

1. Make a separate builder class (so that Original Class me multiple constructor combinations naa banana pade)
2. Paste all the attributes into the builder class
3. Generate setters for all the attribues
4. Setters will have void return type by default, change it to builder type and also do "return this" at the of each setter
5. Have a build function which does "return new OGClass(this)" and also have the return type as the OGClass object
6. HOW TO USE = Make builder object then obj.setAge(20).setHeight(10)..........build();
7. So if you ever were to add a new attribute in the OGClass then, 
  1.  OGClass : Add it in the constructor of 
  2.  BuilderClass :  Add this attribute at the top + create a setter for this attribute 

The "return this" inside of the setter  : refers to returning the current object 

### Remember

Product + ProductBuilder 

```
ProductBuilder = 
1. copy same variables of product class
2. have a constructor(req fields) + make setters(for optional fields) 
3. build() method create a new product ka obj and return it
```

```
How to Use :
Product p1 = new ProductBuilder().set().set().set().build();
```

```
┌─────────────────────────────┐                       ┌─────────────────────────────┐
│      Builder Class          │                       │       Product Class         │
│                             │                       │                             │
├─────────────────────────────┤                       ├─────────────────────────────┤
│ - name                      │                       │ - name                      │
│ - age                       │ ─────── build() ────► │ - age                       │
│ - job                       │                       │ - job                       │
│ - location                  │                       │ - location                  │
├─────────────────────────────┤                       └─────────────────────────────┘
│ + setJob()                  │
│ + setLocation()             │
│ + build() : User            │
└─────────────────────────────┘

```

---



### With Builder

Now, we use setter methods like setJob and setLocation rather than blindly putting loads of parameters into constructor 
**We rely on setters than on constructors**

```cpp
User u = UserBuilder("Arush", 22)
            .setJob("Software Engineer")
            .setLocation("Mumbai")
            .build();
```



#### Benefits

- Much more readable
- Each field is clearly named (Thanks to the setters)
- Optional fields can be set only when needed or else they have default values
- Avoids constructor overload explosion

---



### Without Builder

The **user of the class** must remember the order of all parameters and too much reliance of constructor for obj creation.

Also MAINLY : You will need a lot of constructor combination !!!

```
User u = new User("Arush", "NotSet", "NotSet", "NotSet", "NotSet", "Mumbai");

            |||

User u = UserBuilder("Arush", 22)
            .setJob("Software Engineer")
            .setLocation("Mumbai")
            .build();
```



#### Problems

- Forced to mention even the all parameters even if they are unset
- Builder pattern me u dont need to forcefully mention that as builder class will handle it 
- Hard to read && Easy to swap parameters accidentally
- Leads to multiple overloaded constructors

---



### What actually happens?

```
Builder = temporary object that collects data
                         ↓
                      .build() at the very end 
                         ↓
                 final Product object
```

