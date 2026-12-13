public class Doctor {
    private String name;
    private int experienceYears;
    private String position;

    public Doctor() {
    }

    public Doctor(String name, int experienceYears, String position) {
        this.name = name;
        this.experienceYears = experienceYears;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getInfo() {
        return "Doctor{ism='" + name + "', tajriba=" + experienceYears + " yil, lavozim='" + position + "'}";
    }

    public void printInfo() {
        System.out.println(getInfo());
    }
}
