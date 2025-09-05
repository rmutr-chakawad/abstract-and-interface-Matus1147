public class TestEmployee {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("เมธัส", 30000);
        Employee emp2 = new ContractEmployee("วรรณชัย", 160, 200); // 160 ชม. * 200 บาท

        emp1.showSalary();
        emp2.showSalary();
    }
}