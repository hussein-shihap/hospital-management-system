/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.hospitalmanagementsystem;

/**
 *
 * @author Latitude 5410
 */
public class HospitalManagementSystem {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}







class Person {

    protected int id;
    protected String name;
    protected int age;
    protected String gender;
    protected String phone;
    protected String address;

    Person(int id, String name, int age, String gender, String phone, String address) {

        this.address = address;
        this.id = id;
        this.age = age;
        this.gender = gender;
        this.name = name;
        this.phone = phone;

    }

    public void setID(int id) {
        this.id = id;
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void displayDetails() {

        System.out.println("ID: " + getID());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("gender: " + getGender());
        System.out.println("Address: " + getAddress());
        System.out.println("Phone: " + getPhone());
    }
}





class Patient extends Person {

    private String illness;
    private String room;
    private String status;

    Patient(int id, String name, int age, String gender, String phone, String address, String illness, String status,String room) {

        super(id, name, age, gender, phone, address);
        this.illness = illness;
        this.status = status;
        this.room=room;
    }

    public String getIllness() {
        return illness;
    }

    public void setIllness(String illness) {
        this.illness = illness;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void updateStatus(String newStatus) {

        this.status = newStatus;
    }

    public void changeIllness(String newIllness) {

        this.illness = newIllness;

    }
    
      public void changeRoom(String newRoom) {

        this.room= newRoom;

    }
    
    
    
      
      
      

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Illness: " + getIllness());
        System.out.println("Status: " + getStatus());
        System.out.println("Room: " + room);


    }

}







class Doctor extends Person {

    private String Specialization;
    private String department;

    Doctor(String Specialization, String department, int id, String name, int age, String gender, String phone, String address) {
        super(id, name, age, gender, phone, address);
        this.Specialization = Specialization;
        this.department = department;
    }

    public String getSpecialization() {
        return Specialization;
    }

    public void setSpecialization(String Specialization) {
        this.Specialization = Specialization;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void changeDepartment(String newDepartment) {
        this.department = newDepartment;

    }

    public void updateSpecialization(String newSpecialization) {
        this.Specialization = newSpecialization;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + getSpecialization());
        System.out.println("Department: " + getDepartment());

    }

}





class Appointment {

    private int appointmentID;
    private Doctor doctor;
    private Patient patient;
    private String dateTime;
    private String status;

    Appointment(int appointmentID, String dateTime, String Status, Doctor doctor, Patient patient) {
        this.appointmentID = appointmentID;
        this.status = Status;
        this.dateTime = dateTime;
        this.patient = patient;
        this.doctor = doctor;

    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;

    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public int getAppointmentID() {
        return appointmentID;
    }

    public void setAppointmentID(int AppointmentID) {
        this.appointmentID = AppointmentID;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String Status) {
        this.status = Status;
    }

    public void reschedule(String newDateTime) {

        this.dateTime = newDateTime;
    }

    public void cancel() {

        this.status = "Cancelled";
    }

    public void displayDetails() {

        System.out.println("Doctor Details: ");
        doctor.displayDetails();
        System.out.println("Patient Details: ");
        patient.displayDetails();
        System.out.println("Appointment ID: " + getAppointmentID());
        System.out.println("Date Time: " + getDateTime());
        System.out.println("Status: " + getStatus());

    }

}






class Hospital {

    
    
    private String hospitalName;
    private String address;
    private patientDoublyLinkedList patientList;
    private doctorDoublyLinkedList  doctorList;
    private AppointmentTree  appointmentTree;
    
    
    

    public Hospital(String hospitalNname, String address) {
        this.hospitalName = hospitalNname;
        this.address = address;
        this.patientList = new patientDoublyLinkedList();
        this.doctorList = new doctorDoublyLinkedList();
        this.appointmentTree = new AppointmentTree();
    }
    
    
    
    

    public void addPatient(Patient p) {
        patientList.add(p);
    }

    
    
    
      
   public void addDoctor(Doctor d){
   
       doctorList.add(d);
   
   } 
   
   
   
   public void addAppointment(Appointment a) {
    appointmentTree.add(a);
}
   
   
   

   
   
   
   
   
    public void removePatientById(int patientID) {
    if (patientID <= 0) {
        throw new IllegalArgumentException("Doctor ID must be positive.");
    }
    
    Patient patient=patientList.findPatientById(patientID);
    
     if (patient == null) {
        throw new IllegalArgumentException("Doctor not found with ID: " + patientID);
    }
     
  
   patientList.removePatientById(patientID);
        

    }
    
    
    
    
    
    
    
    
    
   public  Patient findPatientById(int patientID){
       
        if ( patientID<= 0) {
        throw new IllegalArgumentException("Patient ID must be positive.");
    }
    
     Patient  patient=patientList.findPatientById(patientID);
    
     if (patient == null) {
        throw new IllegalArgumentException("Patient not found with ID: " +  patientID);
    }
     
    
   return patient;
   } 
   
   
   
   
   
   
   
    public Patient findPatientByName(String  patientName){
   
   return patientList.findPatientByName(patientName);
   } 
   
   
   
   
   
    
    
    
  
   
   public void removeDoctorById(int doctorID){
   
        if (doctorID <= 0) {
        throw new IllegalArgumentException("Doctor ID must be positive.");
    }
    
    Doctor doctor=doctorList.findDoctorById(doctorID);
    
     if (doctor == null) {
        throw new IllegalArgumentException("Doctor not found with ID: " + doctorID);
    }
     
  
   doctorList.removeDoctorById(doctorID);
   }
   
   
   
   
   
   
   
   
   public Appointment findAppointmentById(int appointmentID) {

    if (appointmentID <= 0) {
        throw new IllegalArgumentException("Appointment ID must be positive.");
    }

    Appointment ap = appointmentTree.findById(appointmentID);

    if (ap == null) {
        throw new IllegalArgumentException("Appointment not found with ID: " + appointmentID);
    }

    return ap;
}
   
   
   
   
   
   
   
   
   public Doctor findDoctorById(int doctorID){
   
     if (doctorID <= 0) {
        throw new IllegalArgumentException("Doctor ID must be positive.");
    }
    
    Doctor doctor=doctorList.findDoctorById(doctorID);
    
     if (doctor == null) {
        throw new IllegalArgumentException("Doctor not found with ID: " + doctorID);
    }
     
     return doctor;
     
   }
   
   
   
   
   
   public void removeAppointmentById(int appointmentID) {

    if (appointmentID <= 0) {
        throw new IllegalArgumentException("Appointment ID must be positive.");
    }

    Appointment ap = appointmentTree.findById(appointmentID);

    if (ap == null) {
        throw new IllegalArgumentException("Appointment not found with ID: " + appointmentID);
    }

    appointmentTree.remove(appointmentID);
}

   
   
   
   
   
   
   
   public void cancelAppointmentById(int appointmentID) {

    Appointment ap = appointmentTree.findById(appointmentID);

    if (ap == null) {
        System.out.println("Appointment not found!");
        return;
    }

    ap.cancel();   
    System.out.println(" Appointment cancelled successfully");
}

   
   
   
   
   
   
   
   
   public void rescheduleAppointmentById(int appointmentID, String newDateTime) {

    Appointment ap = appointmentTree.findById(appointmentID);

    if (ap == null) {
        System.out.println("Appointment not found!");
        return;
    }

    ap.reschedule(newDateTime);   
    System.out.println("Appointment rescheduled to: " + newDateTime);
}

   
   
   
   public void updatePatientStatus(int patientID, String newStatus){
       
     Patient patient= findPatientById(patientID);

   
     
     if(patient != null){
           patient.updateStatus(newStatus);}
     else {
           System.out.println("Patient not found!");
          }
    
   
   
   }
           
   
   
   
   
           
           
   public void updateDoctorDepartment(int doctorID, String newDept) {
   
      
       
     Doctor doctor= findDoctorById(doctorID);
          if(doctor != null){
              
              doctor.changeDepartment(newDept);}
          else {
               System.out.println("doctor not found!");
          }
    
     
     

    
   
   }  
   
   
   
   
   
   
   public void updatePatientRoom(int patientID, String newRoom){
       
     Patient patient= findPatientById(patientID);
     
       if(patient != null){
            patient.changeRoom(newRoom);}
     else {
           System.out.println("Patient not found!");
          }
    
    
     
}
   
   
   
   
   
   
   
   
   
   
   
   public void displayAllPatients(){
       
   
    if (patientList.isEmpty()) {
        System.out.println("No patients in the hospital.");
        return;
    }
  
   patientList.displayAllNodes();
   
   }
   
   
   
   
   
   
   
      
   public void displayAllDoctors(){
      if (doctorList.isEmpty()) {
        System.out.println("No doctors in the hospital.");
        return;
      }
      
   doctorList.displayAllNodes();
   
   }
   
   
   
   
   
   
   
   
   public void displayAllAppointments() {

    if (appointmentTree.isEmpty()) {
        System.out.println("No appointments found.");
        return;
    }

    appointmentTree.displayInOrder();
}
   
   
   
   
   

}











// Patient data structure





class patientNode {

    Patient data;
    patientNode next;
    patientNode prev;

    patientNode(Patient data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    public Patient getData() {
        return data;
    }

    public void setData(Patient data) {
        this.data = data;
    }

    public patientNode getNext() {
        return next;
    }

    public void setNext(patientNode next) {
        this.next = next;
    }

    public patientNode  getPrev() {
        return prev;
    }

    public void setPrev(patientNode prev) {
        this.prev = prev;
    }

}

class patientDoublyLinkedList {

    private patientNode head;
    private patientNode tail;

    public boolean isEmpty() {

        return head == null;
    }

    
    
    
    
    public void add(Patient data) {
        patientNode newNode = new patientNode (data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
    }

    
    
    
    public void removePatientById(int id) {
        patientNode  current = head;

        while (current != null) {

            if (current.getData().getID() == id) {

                if (current.getPrev() != null) {
                    current.getPrev().setNext(current.getNext());
                } else {
                    head = current.getNext();
                    if (head != null) {
                        head.setPrev(null);
                    }
                }

                return;
            }
            current = current.next;
        }
    }

    
    
    
    
    
    public Patient findPatientById(int id) {
        patientNode current = head;
        while (current != null) {
            if (current.getData().getID() == id) {
                return current.getData();
            }
            current = current.next;
        }
        return null;
    }
 
    
    
    
    
     public Patient findPatientByName(String name) {
        patientNode current = head;
        while (current != null) {
            if (current.getData().getName().equals(name)) {
                return current.getData();
            }
            current = current.next;
        }
        return null;
    }
 
    
    
    
    
    
    
    public void displayAllNodes() {
        patientNode current = head;
         System.out.println("All Patients Details");
        while (current != null) {
           
            current.getData().displayDetails(); 
            current = current.next;
        }
    }
}








//doctor data structure








class DoctorNode {

    Doctor data;
    DoctorNode next;
    DoctorNode prev;

    DoctorNode(Doctor data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    public Doctor getData() {
        return data;
    }

    public void setData(Doctor data) {
        this.data = data;
    }

    public DoctorNode getNext() {
        return next;
    }

    public void setNext(DoctorNode next) {
        this.next = next;
    }

    public DoctorNode getPrev() {
        return prev;
    }

    public void setPrev(DoctorNode prev) {
        this.prev = prev;
    }

}








class doctorDoublyLinkedList {

    private DoctorNode head;
    private DoctorNode tail;

    public boolean isEmpty() {
        return head == null;
    }

    
    
    
    public void add(Doctor data) {
        DoctorNode newNode = new DoctorNode(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
    }

    public void removeDoctorById(int id) {
        DoctorNode current = head;

        while (current != null) {
            if (current.getData().getID() == id) {
                if (current.getPrev() != null) {
                    current.getPrev().setNext(current.getNext());
                } else {
                    head = current.getNext();
                    if (head != null) {
                        head.setPrev(null);
                    }
                }
                return;
            }
            current = current.next;
        }
    }

    
    
    
    
    
    public Doctor findDoctorById(int id) {
        DoctorNode current = head;
        while (current != null) {
            if (current.getData().getID() == id) {
                return current.getData();
            }
            current = current.next;
        }
        return null;
    }
    
    
    
    
    
    
    

    public void displayAllNodes() {
        DoctorNode current = head;
        System.out.println("All Doctors Details");
        while (current != null) {
            current.getData().displayDetails();
            current = current.next;
        }
    }
}














//Appointment data structure


class AppointmentNode {

    private Appointment data;
    private AppointmentNode left;
    private AppointmentNode right;

    public AppointmentNode(Appointment data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

  
    public Appointment getData() {
        return data;
    }

    public void setData(Appointment data) {
        this.data = data;
    }

    public AppointmentNode getLeft() {
        return left;
    }

    public void setLeft(AppointmentNode left) {
        this.left = left;
    }

    public AppointmentNode getRight() {
        return right;
    }

    public void setRight(AppointmentNode right) {
        this.right = right;
    }
}



class AppointmentTree {

    private AppointmentNode root;

    public AppointmentTree() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

  
    public void add(Appointment data) {
        root = insert(root, data);
    }

    private AppointmentNode insert(AppointmentNode node, Appointment data) {

        if (node == null) {
            return new AppointmentNode(data);
        }

        int newID = data.getAppointmentID();
        int currentID = node.getData().getAppointmentID();

        if (newID < currentID) {
            node.setLeft(insert(node.getLeft(), data));
        } 
        else if (newID > currentID) {
            node.setRight(insert(node.getRight(), data));
        }

        return node;
    }
    
public void remove(int id) {
    root = delete(root, id);
}

private AppointmentNode delete(AppointmentNode node, int id) {

    if (node == null) return null;

    int curr = node.getData().getAppointmentID();

   
    if (id < curr) {
        node.setLeft(delete(node.getLeft(), id));
    }
    else if (id > curr) {
        node.setRight(delete(node.getRight(), id));
    }
    else {
        

       
        if (node.getLeft() == null && node.getRight() == null)
            return null;

        
        if (node.getLeft() == null)
            return node.getRight();

        
        if (node.getRight() == null)
            return node.getLeft();

        
        AppointmentNode min = findMin(node.getRight());
        node.setData(min.getData());
        node.setRight(delete(node.getRight(), min.getData().getAppointmentID()));
    }

    return node;
}

private AppointmentNode findMin(AppointmentNode node) {
    while (node.getLeft() != null) {
        node = node.getLeft();
    }
    return node;
}
    
    



    
    public Appointment findById(int id) {
        AppointmentNode current = root;

        while (current != null) {

            int currentID = current.getData().getAppointmentID();

            if (id == currentID) {
                return current.getData();
            } 
            else if (id < currentID) {
                current = current.getLeft();
            } 
            else {
                current = current.getRight();
            }
        }

        return null;
    }

  
    public void displayInOrder() {
        System.out.println("All Appointments (sorted by ID):");
        inOrder(root);
    }

    private void inOrder(AppointmentNode node) {
        if (node != null) {
            inOrder(node.getLeft());
            node.getData().displayDetails();
            inOrder(node.getRight());
        }
    }
}
