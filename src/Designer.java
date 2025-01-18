public class Designer extends Employee {
    public Designer(String name, double salary) {
        super(name, (int) salary);
    }

    @Override
    public void work() {
        System.out.println(name + " Дизайнер занимается созданием и оформлением визуальных эффектов.");
    }
}
