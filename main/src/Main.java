public class Main {
    public static void main(String[] args) {
        Student studentFarkhat = new Student();
        studentFarkhat.name = "Farkhat";
        studentFarkhat.age = 17;
        studentFarkhat.group = "SE-2607";
        studentFarkhat.toStudy();

        System.out.println(studentFarkhat.name);
        System.out.println(studentFarkhat.age);
        System.out.println(studentFarkhat.group);

        Student studentVictor = new Student("Victor", 18, "SE-2607");
        System.out.println(studentVictor.name);
        System.out.println(studentVictor.age);
        System.out.println(studentVictor.group);
        studentVictor.toStudy();

        Student studentIlyas = new Student("Ilyas",17, "SE-2607");
        System.out.println(studentIlyas.name);
        System.out.println(studentIlyas.age);
        System.out.println(studentIlyas.group);
        studentIlyas.toStudy();
    }
}