import java.util.*;

// 👑 Concrete class Princess
class Princess {

    private String name;
    private int charm;
    private int wisdom;
    private int grace;
    private int magicPower;
    private int singingRemaining;
    private List<Course> enrolledCourses;

    public Princess(String name) {
        this.name = name;
        this.charm = 50;
        this.wisdom = 50;
        this.grace = 50;
        this.magicPower = 50;
        this.singingRemaining = 3;
        this.enrolledCourses = new ArrayList<>();
    }

    public void enrollCourse(Course course) {
        if (this.magicPower >= course.getMagicReq() && this.charm >= course.getCharmReq()) {
            enrolledCourses.add(course);
            this.charm += course.getGainCharm();
            this.wisdom += course.getGainWisdom();
            this.grace += course.getGainGrace();
            this.magicPower += course.getGainMagic();

            if (course.getCourseName().equals("🎵 Singing with Forest Spirits")) {
                if (singingRemaining > 0) {
                    singingRemaining--;
                }
            }

            System.out.println("✨ Princess has already registered " + course.getCourseName() + "!");
            System.out.println("Increasing Power: Charm+" + course.getGainCharm() + " Wisdom+" + course.getGainWisdom()
                    + " Grace+" + course.getGainGrace() + " Magic+" + course.getGainMagic());
        } else {
            System.out.println("❌ The princess’s power is not yet strong enough for this course!");
        }
    }

    public void showStatus() {
        System.out.println("\n👑 Status of princess " + name + " 👑");
        System.out.println("Charm: " + charm);
        System.out.println("Wisdom: " + wisdom);
        System.out.println("Grace: " + grace);
        System.out.println("Magic Power: " + magicPower);
        System.out.println("Course Registered:");
        if (enrolledCourses.isEmpty()) {
            System.out.println("- No course registered");
        } else {
            for (Course c : enrolledCourses) {
                System.out.println("- " + c.getCourseName());
            }
        }
        System.out.println("💖💖💖💖💖💖💖💖💖");
    }

    public int getCharm() {
        return charm;
    }

    public int getMagicPower() {
        return magicPower;
    }

    public int getSingingRemaining() {
        return singingRemaining;
    }
}

// 🌸 Superclass Course
abstract class Course {

    private String courseName;
    private int charmReq;
    private int magicReq;
    private int gainCharm;
    private int gainWisdom;
    private int gainGrace;
    private int gainMagic;

    public Course(String name, int charmReq, int magicReq,
            int gainCharm, int gainWisdom, int gainGrace, int gainMagic) {
        this.courseName = name;
        this.charmReq = charmReq;
        this.magicReq = magicReq;
        this.gainCharm = gainCharm;
        this.gainWisdom = gainWisdom;
        this.gainGrace = gainGrace;
        this.gainMagic = gainMagic;
    }

    public abstract void describe();

    // getters
    public String getCourseName() {
        return courseName;
    }

    public int getCharmReq() {
        return charmReq;
    }

    public int getMagicReq() {
        return magicReq;
    }

    public int getGainCharm() {
        return gainCharm;
    }

    public int getGainWisdom() {
        return gainWisdom;
    }

    public int getGainGrace() {
        return gainGrace;
    }

    public int getGainMagic() {
        return gainMagic;
    }
}

// 🌷 Courses of princess
class UnicornRidingCourse extends Course {

    public UnicornRidingCourse() {
        super("🦄 Advanced Unicorn Riding", 40, 60, 5, 3, 8, 4);
    }

    public void describe() {
        System.out.println("This course will teach princesses how to ride a unicorn gracefully across a rainbow!");
    }
}

class GlitterDefenseCourse extends Course {

    public GlitterDefenseCourse() {
        super("✨ Glitter Defense 101", 60, 50, 6, 4, 3, 7);
    }

    public void describe() {
        System.out.println("Learn to defend with the power of glitter from the Dark Kingdom!");
    }
}

class SingingWithSpiritsCourse extends Course {

    public SingingWithSpiritsCourse() {
        super("🎵 Singing with Forest Spirits", 30, 30, 4, 8, 5, 2);
    }

    public void describe() {
        System.out.println("This course will teach the princess to sing with the forest spirits~");
    }
}

// 🧚‍♀️ Advisor (AI)
abstract class FairyAdvisor {

    public abstract void recommendCourses(Princess p, List<Course> allCourses);
}

class SparkleFairyAdvisor extends FairyAdvisor {

    public void recommendCourses(Princess p, List<Course> allCourses) {
        System.out.println("\n🧚‍♀️ Advice from an angel Sparkle:");
        for (Course c : allCourses) {
            if (p.getCharm() >= c.getCharmReq() - 10 && p.getMagicPower() >= c.getMagicReq() - 10) {
                System.out.println("✨ Princesses can try the course: " + c.getCourseName());
            }
        }
        System.out.println("Choose with a heart of light, princess~ 💕");
    }
}

// 💫 Driver class
public class PrincessNo1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🎀 Welcome to Barbie Princess Academy 🎀");
        System.out.print("Please enter your princess name: ");
        String name = sc.nextLine();

        Princess princess = new Princess(name);
        FairyAdvisor advisor = new SparkleFairyAdvisor();

        List<Course> allCourses = new ArrayList<>();
        allCourses.add(new UnicornRidingCourse());
        allCourses.add(new GlitterDefenseCourse());
        allCourses.add(new SingingWithSpiritsCourse());

        // addition
        // Ask basic princess question
        System.out.print("Are you a princess? (yes/no): ");
        String ans = sc.nextLine();

        if (!ans.equalsIgnoreCase("yes")) {
            System.out.println("⚜️ I'm sorry, darling, but you are not the chosen one ⚜️");
            return;
        }

        // Princess questions
        String[] princessQuestions = {
                "Have you ever had a muscular prince come to help you? (yes/no): ",
                "Have you ever been poisoned by an apple? (yes/no): ",
                "Can animals talk with you? (yes/no): ",
                "Have you ever been bullied by a cruel stepmother? (yes/no): ",
                "Have you ever been kidnapped or enslaved? (yes/no): "
        };

        // Ask all 5 questions BEFORE entering menu
        for (String q : princessQuestions) {
            System.out.print(q);
            String answer = sc.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {
                System.out.println("⚜️ I'm sorry, darling, but you are not the chosen one ⚜️");
                return;
            }
        }

        System.out.println("✨ You have survived every princess hardship. Welcome to the Academy! ✨");

        // MAIN MENU (runs only AFTER passing all questions)
        while (true) {
            System.out.println("\n🌸 Main Menu 🌸");
            System.out.println("1. Check the status");
            System.out.println("2. Check list courses");
            System.out.println("3. Register courses");
            System.out.println("4. Fairy Advisor");
            System.out.println("5. Log out");
            System.out.print("Choose choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    princess.showStatus();
                    break;

                case 2:
                    for (Course c : allCourses) {
                        System.out.println("- " + c.getCourseName());
                        c.describe();
                    }
                    break;

                case 3:
                    System.out.println("Select the course you want to take (1-" + allCourses.size() + "): ");
                    for (int i = 0; i < allCourses.size(); i++) {
                        System.out.println((i + 1) + ". " + allCourses.get(i).getCourseName());
                    }

                    //get input from princess
                    int idx = sc.nextInt();

                    if (idx < 1 || idx > allCourses.size()) {
                        System.out.println("❌ The number is incorrect!");
                        break;
                    }

                    if (idx != 3 && princess.getSingingRemaining() > 0) {
                        System.out.println("❌ You must finish Singing course "
                                + princess.getSingingRemaining()
                                + " more time(s) to unlock other courses!");
                        break;
                    }

                    princess.enrollCourse(allCourses.get(idx - 1));
                    break;

                case 4:
                    advisor.recommendCourses(princess, allCourses);
                    break;

                case 5:
                    System.out.println(
                            "👑 Good bye princess " + name + ". May the light of beauty always guide you.~ 💖");
                    return;

                default:
                    System.out.println("❌ The choice is incorrect!");
            }
        }

    }
}

