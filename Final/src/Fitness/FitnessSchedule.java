package Fitness;


import java.util.*;

public class FitnessSchedule {
    private Set<Schedule> classes = new HashSet<>();
    private Map<Member, Set<Schedule>> memberSchedule = new HashMap<>();

    // เพิ่มคลาสใหม่เข้าในระบบ
    public void addClass(Schedule schedule) {
        classes.add(schedule);
    }

    // ลงทะเบียนสมาชิกในคลาสที่กำหนด
    public void enrollMember(Member member, Schedule schedule) {
        if (!classes.contains(schedule)) {
            System.out.println("Class not found in system!");
            return;
        }

        memberSchedule.putIfAbsent(member, new HashSet<>());
        memberSchedule.get(member).add(schedule);
        System.out.println(member.getName() + " enrolled in " + schedule.toString());
    }

    // แสดงตารางเรียนของสมาชิก
    public void viewMemberSchedule(Member member) {
        System.out.println(member.getName() + "'s Schedule:");
        Set<Schedule> schedules = memberSchedule.getOrDefault(member, new HashSet<>());
        for (Schedule s : schedules) {
            System.out.println(s.getDay() + " at " + s.getTime() + " (" + s.getClass().getSimpleName() + ")");
        }
    }

    // แสดงรายชื่อสมาชิกที่ลงทะเบียนในคลาส
    public void viewClassParticipants(Schedule schedule) {
        System.out.println("Participants in " + schedule.toString() + ":");
        for (Map.Entry<Member, Set<Schedule>> entry : memberSchedule.entrySet()) {
            if (entry.getValue().contains(schedule)) {
                System.out.println(entry.getKey().getName());
            }
        }
    }

    // main สำหรับทดสอบ
    public static void main(String[] args) {
        System.out.println("Creating Classes:");
        Schedule yoga = new YogaClass("Monday", "9:00 AM", "Alice");
        Schedule zumba = new ZumbaClass("Tuesday", "6:00 PM", "Bob");
        Schedule boxing = new BoxingClass("Wednesday", "7:00 PM", "Cindy");
        System.out.println(yoga);
        System.out.println(zumba);
        System.out.println(boxing);

        System.out.println("\nCreating Members:");
        Member john = new Member("John", "123");
        Member jane = new Member("Jane", "456");
        System.out.println(john);
        System.out.println(jane);

        FitnessSchedule fs = new FitnessSchedule();

        // เพิ่มคลาส
        fs.addClass(yoga);
        fs.addClass(zumba);
        fs.addClass(boxing);

        // ลงทะเบียนสมาชิก
        System.out.println("\nEnrolling Members:");
        fs.enrollMember(john, yoga);
        fs.enrollMember(jane, zumba);
        fs.enrollMember(john, boxing);

        // แสดงตารางเรียน
        System.out.println();
        fs.viewMemberSchedule(john);

        System.out.println();
        fs.viewClassParticipants(yoga);
        fs.viewClassParticipants(zumba);
        fs.viewClassParticipants(boxing);
    }
}
