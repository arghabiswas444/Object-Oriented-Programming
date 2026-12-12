# Inheritance — Revision Notes

---

## The Big Idea

Instead of rewriting the same code again and again — just inherit it.

```
Parent class → has stuff
Child class  → gets that stuff automatically + can add its own
```

Keyword: `extends`

```java
class Child extends Parent { }
```

---

## 1. Single Inheritance

One parent. One child. Simplest form.

```
Animal
  └── Lion
```

```java
class Animal {
    void breathe() { System.out.println("Breathing..."); }
}

class Lion extends Animal {
    void roar() { System.out.println("ROARRR!!!"); }
}
```

```java
Lion l = new Lion();
l.breathe(); // from Animal
l.roar();    // own method
```

> Lion didn't define breathe() but it works. That's inheritance.

---

## 2. Multilevel Inheritance

Chain. A → B → C. Each level inherits everything above it.

```
Animal
  └── Mammal
        └── Lion
```

```java
class Animal {
    void breathe() { System.out.println("Breathing"); }
}

class Mammal extends Animal {
    void warmBlooded() { System.out.println("Warm blooded"); }
}

class Lion extends Mammal {
    void roar() { System.out.println("ROARRR!!!"); }
}
```

```java
Lion l = new Lion();
l.breathe();      // from Animal (2 levels up)
l.warmBlooded();  // from Mammal
l.roar();         // own
```

> Lion gets everything from Mammal AND Animal. Chain goes up.

---

## 3. Hierarchical Inheritance

One parent. Multiple children. Each child inherits from the same parent independently.

```
       Animal
      /      \
   Lion      Deer
```

```java
class Animal {
    void breathe() { System.out.println("Breathing"); }
}

class Lion extends Animal {
    void roar() { System.out.println("ROARRR!!!"); }
}

class Deer extends Animal {
    void run() { System.out.println("Running!!!"); }
}
```

```java
Lion l = new Lion();
l.breathe(); // works
l.roar();    // works

Deer d = new Deer();
d.breathe(); // works
d.run();     // works
```

> Lion and Deer don't know about each other. Both just know Animal.

---

## 4. Method Overriding

Parent has a method. Child wants it to behave differently. Override it.

**Rules — all 3 must match:**
- Same method name
- Same parameters
- Same return type

Only the body changes.

```java
class Animal {
    void food() { System.out.println("Eats grass"); }
}

class Lion extends Animal {
    void food() { System.out.println("Eats meat"); } // overriding
}
```

```java
Lion l = new Lion();
l.food(); // "Eats meat" — child wins
```

> At runtime JVM picks the child's version. Parent's is shadowed.

**Tip:** Use `@Override` annotation — compiler will catch mistakes.

```java
@Override
void food() { System.out.println("Eats meat"); }
```

---

## 5. super Keyword

`super` = reference to the parent class. 3 uses:

**Use 1 — Call parent's method:**
```java
class Lion extends Animal {
    void food() {
        super.food(); // calls Animal's food() first
        System.out.println("Also eats meat");
    }
}
```

**Use 2 — Call parent's constructor:**
```java
class Lion extends Animal {
    Lion() {
        super(); // calls Animal()
        System.out.println("Lion created");
    }
}
```

**Use 3 — Access parent's field (when child has same field name):**
```java
class Animal { int speed = 10; }

class Lion extends Animal {
    int speed = 80;
    void show() {
        System.out.println(super.speed); // 10 — Animal's
        System.out.println(speed);       // 80 — Lion's
    }
}
```

> `super` always points one level up. Not two.

---

## 6. Constructor Inheritance

Constructors are **not inherited** — but parent constructor **always runs first**.

```java
class Animal {
    Animal() { System.out.println("Animal created"); }
}

class Lion extends Animal {
    Lion() {
        // super() inserted here automatically by Java
        System.out.println("Lion created");
    }
}
```

```java
new Lion();
// Output:
// Animal created  ← runs first always
// Lion created
```

**Calling specific parent constructor:**
```java
class Animal {
    Animal(String type) { System.out.println("Type: " + type); }
}

class Lion extends Animal {
    Lion() {
        super("Carnivore"); // must be FIRST line
        System.out.println("Lion created");
    }
}
```

> `super()` must always be the **first line** in the child constructor. Always.

---

## Quick Reference

| Type | Structure | Keyword |
|---|---|---|
| Single | A → B | `extends` |
| Multilevel | A → B → C | `extends` |
| Hierarchical | A → B, A → C | `extends` |
| Overriding | Same signature, new body | `@Override` |
| super | Access parent | `super` |
| Constructor | Parent fires first | `super()` |

---

## Mental Model

```
                    Animal
                   /      \
                Mammal    Deer        ← Hierarchical
                  |
                Lion                  ← Multilevel

Lion.food()     → Overrides Animal.food()
Lion()          → super() → Animal() runs first
super.food()    → skips Lion, goes to Animal
```