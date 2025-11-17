package core.domain;

/**
 Domenemodell for studentinformasjon, brukes for å knytte studentstatus
 til rabattregler og identifikasjon mot institusjon.
 */

public class Studentprofile {
    private String institution;
    private String studentId;
    private boolean hasDiscount;

    public Studentprofile() {}

    public Studentprofile(String institution, String studentId, boolean hasDiscount) {
        this.institution = institution;
        this.studentId = studentId;
        this.hasDiscount = hasDiscount;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public boolean isHasDiscount() {
        return hasDiscount;
    }

    public void setHasDiscount(boolean hasDiscount) {
        this.hasDiscount = hasDiscount;
    }
}
