package patterns.builder;

import java.util.ArrayList;
import java.util.List;

public class Director {
    public Builder createJunior (Builder builder) {
        List<String> hardSkills = new ArrayList<>();
        hardSkills.add("Java Core");
        hardSkills.add("Spring Boot");
        hardSkills.add("Maven");
        hardSkills.add("Hibernate");
        builder.setHardSkills(hardSkills);
        List<String> softSkills = new ArrayList<>();
        softSkills.add("Ответственный");
        softSkills.add("Общительный");
        softSkills.add("Веселый");
        softSkills.add("Внимательный");
        builder.setSoftSkills(softSkills);
        return builder;
    }
    public Builder createMiddle (Builder builder) {
        List<String> hardSkills = new ArrayList<>();
        hardSkills.add("PostgreSQL");
        hardSkills.add("Java EE");
        hardSkills.add("Spring Boot");
        hardSkills.add("Hibernate");
        hardSkills.add("Maven");
        hardSkills.add("OS Linux");
        builder.setHardSkills(hardSkills);
        List<String> softSkills = new ArrayList<>();
        softSkills.add("Спокойный");
        softSkills.add("Коммуникабельный");
        softSkills.add("Рассудительный");
        builder.setSoftSkills(softSkills);
        return builder;
    }
    public Builder createSenior (Builder builder) {
        List<String> hardSkills = new ArrayList<>();
        hardSkills.add("Java EE");
        hardSkills.add("Micro Services");
        hardSkills.add("Kafka");
        hardSkills.add("Oracle");
        builder.setHardSkills(hardSkills);
        List<String> softSkills = new ArrayList<>();
        softSkills.add("Стрессоустойчив");
        softSkills.add("Способен легко объяснять");
        softSkills.add("Шарит за маркетинг");
        builder.setSoftSkills(softSkills);
        return builder;
    }
}
