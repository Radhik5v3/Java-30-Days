import java.rmi.*;
import java.rmi.server.*;
interface Calculator extends Remote {
int add(int a, int b) throws RemoteException;
int sub(int a, int b) throws RemoteException;
int mul(int a, int b) throws RemoteException;
int div(int a, int b) throws RemoteException;
}
class CalculatorImpl extends UnicastRemoteObject implements Calculator {
public CalculatorImpl() throws RemoteException {
    super();
}
public int add(int a, int b) throws RemoteException {
    return a + b;
}
public int sub(int a, int b) throws RemoteException {
    return a - b;
}
public int mul(int a, int b) throws RemoteException {
    return a * b;
}

public int div(int a, int b) throws RemoteException {
    if (b == 0)
        throw new ArithmeticException("Cannot divide by zero");
    return a / b;
}

}
public class RMI {
public static void main(String[] args) {
try {
Calculator c = new CalculatorImpl();
        System.out.println("RMI Calculator Started");
        System.out.println("Addition: " + c.add(10, 5));
        System.out.println("Subtraction: " + c.sub(10, 5));
        System.out.println("Multiplication: " + c.mul(10, 5));
        System.out.println("Division: " + c.div(10, 5));

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}
}