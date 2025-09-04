import random
from math import gcd

#RSA#

def is_prime(n: int) -> bool:
    if n < 2:
        return False
    if n in (2, 3):
        return True
    if n % 2 == 0:
        return False
    for i in range(3, int(n**0.5) + 1, 2):
        if n % i == 0:
            return False
    return True

def generate_prime(start=100, end=300):
    while True:
        p = random.randint(start, end)
        if is_prime(p):
            return p

def egcd(a: int, b: int):
    if a == 0:
        return b, 0, 1
    g, x1, y1 = egcd(b % a, a)
    return g, y1 - (b // a) * x1, x1

def modinv(a: int, m: int) -> int:
    g, x, _ = egcd(a, m)
    if g != 1:
        raise Exception("No modular inverse")
    return x % m

def rsa_demo(m: int):
    print("\n--- RSA Demo ---")

    # Key generation
    p = generate_prime()
    q = generate_prime()
    while q == p:
        q = generate_prime()

    n = p * q
    phi = (p - 1) * (q - 1)

    e = 65537
    if gcd(e, phi) != 1:
        while True:
            e = random.randrange(2, phi)
            if gcd(e, phi) == 1:
                break

    d = modinv(e, phi)

    print(f"p = {p}, q = {q}")
    print(f"n = {n}, phi(n) = {phi}")
    print(f"Public key (n={n}, e={e})")
    print(f"Private key (n={n}, d={d})")

    # Encrypt / Decrypt
    c = pow(m, e, n)
    m_decrypted = pow(c, d, n)

    print(f"\nMessage m = {m}")
    print(f"Encrypted c = m^e mod n = {c}")
    print(f"Decrypted m = c^d mod n = {m_decrypted}\n")


#Diffie-Hellman#

def diffie_hellman_demo():
    print("\n--- Diffie–Hellman Demo ---")

    # Public agreement
    p = 23   # prime modulus
    g = 5    # generator
    print(f"Public prime p = {p}, generator g = {g}")

    # Alice
    a = random.randint(2, p-2)
    A = pow(g, a, p)

    # Bob
    b = random.randint(2, p-2)
    B = pow(g, b, p)

    print(f"Alice private a = {a}, public A = {A}")
    print(f"Bob private b = {b}, public B = {B}")

    secret_alice = pow(B, a, p)
    secret_bob = pow(A, b, p)

    print(f"\nAlice computes shared secret = {secret_alice}")
    print(f"Bob computes shared secret   = {secret_bob}\n")


#main#

if __name__ == "__main__":
    try:
        m = int(input("Enter a number (message): "))
        choice = input("Choose method (RSA/DH): ").strip().lower()

        if choice == "rsa":
            rsa_demo(m)
        elif choice in ("dh", "diffie", "diffie-hellman"):
            diffie_hellman_demo()
        else:
            print("Invalid choice. Please enter 'RSA' or 'DH'.")
    except ValueError:
        print("Please enter a valid integer for the message.")
