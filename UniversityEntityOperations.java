interface UniversityEntityOperations {
    void registerToSystem();
    //void enrollCourse(String courseCode, int units);
    //void dropCourse(String courseCode);
    double calculateTuitionOrStipend();
    void processPayment(double amount);
    void applyScholarshipOrGrant(double percentage);
    void issueTranscriptOrRecord();
    void approveClearance();
}