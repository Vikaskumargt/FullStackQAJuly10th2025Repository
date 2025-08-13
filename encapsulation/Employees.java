package com.sgtesting.program.encapsulation;

import java.net.SocketOption;
import java.net.StandardSocketOptions;

class Employee {
    String name;
}
class Department {
    int deptnumber;
}
class Insurance {
    String insurancepolicy;
    int insuranceid;
}
public class Employees {
    public static void main(String[] args) {
        Employee emp=new Employee();
        emp.name = "vikas";

        Department dept=new Department();
        dept.deptnumber = 1;

        Insurance Insure=new Insurance();
        Insure.insuranceid=1001;
        Insure.insurancepolicy="bajaj";


        System.out.println("Employees  name is:"+emp.name);
        System.out.println("Department number:"+dept.deptnumber);
        System.out.println("Insurance policy name:"+Insure.insurancepolicy);
        System.out.println("Insurance id :"+Insure.insuranceid);

    }
}
