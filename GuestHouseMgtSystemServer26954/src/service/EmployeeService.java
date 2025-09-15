package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Employee;

/**
 *
 * @author Hp
 */
public interface EmployeeService extends Remote{
    Employee recordEmployee(Employee employeeObj) throws RemoteException;
    Employee updateEmployee(Employee employeeObj) throws RemoteException;
    Employee deleteEmployee(Employee employeeObj) throws RemoteException;
    Employee findEmployeebyName(Employee employeeObj) throws RemoteException;
    List<Employee> allEmployees() throws RemoteException;
    
}