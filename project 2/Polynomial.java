/*
 * PROJECT II: Polynomial.java
 *
 * This file contains a template for the class Polynomial. Not all methods are
 * implemented. Make sure you have carefully read the project formulation
 * before starting to work on this file.
 *
 * This class is designed to use Complex in order to represent polynomials
 * with complex co-efficients. It provides very basic functionality and there
 * are very few methods to implement! The project formulation contains a
 * complete description.
 *
 * Remember not to change the names, parameters or return types of any
 * variables in this file! You should also test this class using the main()
 * function.
 *
 * The function of the methods and instance variables are outlined in the
 * comments directly above them.
 * 
 * Tasks:
 *
 * 1) Complete this class with the indicated methods and instance variables.
 *
 * 2) Fill in the following fields:
 *
 * NAME: Qi Fan Guo
 * UNIVERSITY ID: 5603744
 * DEPARTMENT: Mathematics
 */

public class Polynomial {
    /**
     * An array storing the complex co-efficients of the polynomial.
     */
    Complex[] coeff;

    // ========================================================
    // Constructor functions.
    // ========================================================

    /**
     * General constructor: assigns this polynomial a given set of
     * co-efficients.
     *
     * @param coeff  The co-efficients to use for this polynomial.
     */
    public Polynomial(Complex[] coeff) {
        this.coeff = coeff;
    }
    
    /**
     * Default constructor: sets the Polynomial to the zero polynomial.
     */
    public Polynomial() {
        this.coeff = new Complex[] { new Complex(0, 0) };
    }

    // ========================================================
    // Operations and functions with polynomials.
    // ========================================================

    /**
     * Return the coefficients array.
     *
     * @return  The coefficients array.
     */
    public Complex[] getCoeff() {
        return coeff;
    }

    /**
     * Create a string representation of the polynomial.
     * Use z to represent the variable.  Include terms
     * with zero co-efficients up to the degree of the
     * polynomial.
     *
     * For example: (-5.000+5.000i) + (2.000-2.000i)z + (-1.000+0.000i)z^2
     */
    public String toString() {
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < coeff.length; i++) {
            if (i > 0) {
                result.append(" + ");
            }
            
            result.append(String.format("(%s)", coeff[i].toString()));
            
            if (i > 0) {
                result.append("z");
                if (i > 1) {
                    result.append("^" + i);
                }
            }
        }
        
        return result.toString();
    }

    /**
     * Returns the degree of this polynomial.
     */
    public int degree() {
        int deg = 0;
    for (int i = 0; i < coeff.length; i++) {
        if (coeff[i].abs() != 0) {
            deg = i;
        }
    }
    return deg;
    }

    /**
     * Evaluates the polynomial at a given point z.
     *
     * @param z  The point at which to evaluate the polynomial
     * @return   The complex number P(z).
     */
    public Complex evaluate (Complex z) {
        Complex result = coeff[coeff.length - 1]; // Start with highest-degree coefficient
        for (int i = coeff.length - 2; i >= 0; i--) {
            result = result.multiply(z).add(coeff[i]);
        }
        return result;
    }

    
    // ========================================================
    // Tester function.
    // ========================================================

    public static void main(String[] args) {
        Complex[] coeffs = { new Complex(1, 0), new Complex(2, 0), new Complex(1, 5) };
        Polynomial p = new Polynomial(coeffs);
        System.out.println(p.toString());

        Complex z1 = new Complex(1, 0);
        Complex z2 = new Complex(2, 0);
        Complex z3 = new Complex(0, 1); // i
        Complex z4 = new Complex(5, 3); // 2i

        Complex expected1 = new Complex(4, 5); // 1 + 2(1) + (1+5)i(1)^2 = 4+5i
        Complex expected2 = new Complex(9, 20); // 1 + 2(2) + (1+5i)(4) = 9+20i
        Complex expected3 = new Complex(-4, 2); // 1 + 2i + (1+5i)(-1) = -4+2i

        System.out.println(p.evaluate(z1).toString());
        System.out.println(p.evaluate(z2).toString());
        System.out.println(p.evaluate(z3).toString());
        System.out.println(p.evaluate(z4).toString());

        System.out.println("Expected: " + expected1.toString());
        System.out.println("Expected: " + expected2.toString());
        System.out.println("Expected: " + expected3.toString());
        
        
        

        
        
    }
}