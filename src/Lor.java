public class Lor extends Doctor {
    private String specialization;

    public Lor() {
    }

    public Lor(String name, int experienceYears, String position, String specialization) {
        super(name, experienceYears, position);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getInfo() {
        return "Lor{ism='" + getName() + "', tajriba=" + getExperienceYears() +
                " yil, lavozim='" + getPosition() + "', yo'nalish='" + specialization + "'}";
    }
}
