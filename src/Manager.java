public class Manager extends Employee {
    public Manager(String name, int salary) {
        super(name, salary);
    }

    @Override
    public void work() {
        System.out.println(name + " Менеджер занимается планированием и управлением командой\n.");
    }
}
