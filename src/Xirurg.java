public class Xirurg extends Doctor {
    private int operationsCount;

    public Xirurg() {
    }

    public Xirurg(String name, int experienceYears, String position, int operationsCount) {
        super(name, experienceYears, position);
        this.operationsCount = operationsCount;
    }

    public int getOperationsCount() {
        return operationsCount;
    }

    public void setOperationsCount(int operationsCount) {
        this.operationsCount = operationsCount;
    }

    @Override
    public String getInfo() {
        return "Xirurg{ism='" + getName() + "', tajriba=" + getExperienceYears() +
                " yil, lavozim='" + getPosition() + "', operatsiyalarSoni=" + operationsCount + "}";
    }
}
