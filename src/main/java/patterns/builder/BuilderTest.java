package patterns.builder;

public class BuilderTest {
    public static void main(String[] args) {
        Director director = new Director();

        Builder builderFirst = new ProgrammerBuilder();
        director.createJunior(builderFirst);
        builderFirst.setFirstName("Максим");
        builderFirst.setLastName("Виноградов");
        builderFirst.setAge(22);

        Builder builderSecond = new ProgrammerBuilder();
        director.createSenior(builderSecond);
        builderSecond.setFirstName("Иван");
        builderSecond.setLastName("Петров");
        builderSecond.setAge(28);

        System.out.println(builderFirst.createProgrammer());
        System.out.println(builderSecond.createProgrammer());
    }
}
