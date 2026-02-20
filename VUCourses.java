/*
 * VUCourses.java - Victoria University Course Information System
 * Author: edengilbert
 */
package qn2.vupay;

/**
 * VUCourses class to manage and display course information
 * for Victoria University Kampala, Uganda
 */
public class VUCourses {
    
    // Variable declarations for course information
    private String moduleCode;      // The code for the module (e.g., BSF, BIT)
    private String moduleName;      // The full name of the module
    private int tuitionFee;         // The tuition fee in Uganda Shillings
    
    // Constructor
    public VUCourses() {
        this.moduleCode = "";
        this.moduleName = "";
        this.tuitionFee = 0;
    }
    
    // Parameterized constructor
    public VUCourses(String moduleCode, String moduleName, int tuitionFee) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.tuitionFee = tuitionFee;
    }
    
    // Getter and Setter methods
    public String getModuleCode() {
        return moduleCode;
    }
    
    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }
    
    public String getModuleName() {
        return moduleName;
    }
    
    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }
    
    public int getTuitionFee() {
        return tuitionFee;
    }
    
    public void setTuitionFee(int tuitionFee) {
        this.tuitionFee = tuitionFee;
    }
    
    /**
     * Method to get course details based on module code
     * @param code The module code entered by the user
     * @return String containing course details or error message
     */
    public static String getCourseDetails(String code) {
        String result;
        
        // Convert input to uppercase for case-insensitive comparison
        String upperCode = code.toUpperCase().trim();
        
        switch (upperCode) {
            case "BSF":
                result = "\n========================================\n" +
                         "       COURSE DETAILS FOUND\n" +
                         "========================================\n" +
                         "Module Code: BSF\n" +
                         "Module Name: BSc. Software Engineering\n" +
                         "Tuition Fee: UGX 900,000\n" +
                         "========================================";
                break;
                
            case "BIT":
                result = "\n========================================\n" +
                         "       COURSE DETAILS FOUND\n" +
                         "========================================\n" +
                         "Module Code: BIT\n" +
                         "Module Name: BSc. Information Technology\n" +
                         "Tuition Fee: UGX 750,000\n" +
                         "========================================";
                break;
                
            case "BCS":
                result = "\n========================================\n" +
                         "       COURSE DETAILS FOUND\n" +
                         "========================================\n" +
                         "Module Code: BCS\n" +
                         "Module Name: BSc. Computer Science\n" +
                         "Tuition Fee: UGX 800,000\n" +
                         "========================================";
                break;
                
            case "BCE":
                result = "\n========================================\n" +
                         "       COURSE DETAILS FOUND\n" +
                         "========================================\n" +
                         "Module Code: BCE\n" +
                         "Module Name: BSc. Computer Engineering\n" +
                         "Tuition Fee: UGX 950,000\n" +
                         "========================================";
                break;
                
            default:
                result = "\n========================================\n" +
                         "Wrong Module Code details\n" +
                         "========================================";
                break;
        }
        
        return result;
    }
    
    // Display method to show course information
    public void displayCourseInfo() {
        System.out.println("Module Code: " + moduleCode);
        System.out.println("Module Name: " + moduleName);
        System.out.println("Tuition Fee: UGX " + String.format("%,d", tuitionFee));
    }
}
