package app;                                 

// The Student class models a single student with a name and numeric grade.
public class Student {                        
    private String name;                      
    private double grade;                    

    // Constructor initializes Student with  name and a grade
    public Student(String name, double grade) { 
        this.name = name;                     
        this.grade = grade;                   
    }

    // Getter to read the student's name
    public String getName() {                 
        return name;                          
    }

    // Getter to read the student's grade
    public double getGrade() {                
        return grade;                        
    }

    // Setter to update the student's grade later if needed
    public void setGrade(double grade) {      
        this.grade = grade;                   
    }

    // equals allows us to treat two Students as equal if their names match (ignoring case)
    @Override                                 
    public boolean equals(Object obj) {     
        if (this == obj) return true;         
        if (obj == null) return false;        
        if (getClass() != obj.getClass())     
            return false;                     
        Student other = (Student) obj;       
        return this.name != null              
                && other.name != null        
                && this.name.equalsIgnoreCase(other.name); 
    }

    // toString returns a nice human-readable format for printing the student
    @Override                                
    public String toString() {               
        return String.format("Name: %s | Grade: %.2f", name, grade); // use formated 2 decimal point 
    }

    // it is optional but recommended when overriding equal  keep hashCode consistent with equals
    @Override                                
    public int hashCode() {                   
        return (name == null) ? 0 : name.toLowerCase().hashCode(); 
    }
}
