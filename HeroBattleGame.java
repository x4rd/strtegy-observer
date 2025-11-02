import java.util.*;


public class HeroBattleGame {
    public static void main(String[] args) {
        ConsoleApp app = new ConsoleApp();
        app.run();
    }
}


class ConsoleApp {
    private final Scanner sc = new Scanner(System.in);
    private final List<Hero> heroes = new ArrayList<>();

    public void run() {
        seedExampleHeroes();

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> createHeroInteractive();
                case "2" -> listHeroes();
                case "3" -> doAttack();
                case "4" -> changeStrategyInteractive();
                case "5" -> applyBuffInteractive();
                case "6" -> manageObserversInteractive();
                case "7" -> removeDead();
                case "0" -> {
                    running = false;
                    System.out.println("Exiting. Bye!");
                }
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n==== MENU ====");
        System.out.println("1 - create hero");
        System.out.println("2 - show heroes");
        System.out.println("3 - attack");
        System.out.println("4 - change attack strategy");
        System.out.println("5 - apply buff");
        System.out.println("6 - manage observers");
        System.out.println("7 - remove dead heroes");
        System.out.println("0 - exit");
    }

    private void seedExampleHeroes() {
        Hero a = HeroFactory.createHero("warrior", "Ascelad");
        a.registerObserver(new BattleLogger());
        a.registerObserver(new Announcer());
        heroes.add(a);

        Hero b = HeroFactory.createHero("mage", "Gendalf");
        b.registerObserver(new BattleLogger());
        b.registerObserver(new Announcer());
        heroes.add(b);
    }

    private void createHeroInteractive() {
        System.out.print("Type (warrior/mage/archer): ");
        String t = sc.nextLine().trim();
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        try {
            Hero h = HeroFactory.createHero(t, name);
            h.registerObserver(new BattleLogger());
            h.registerObserver(new Announcer());
            heroes.add(h);
            System.out.println("Created: " + h);
        } catch (Exception e) {
            System.out.println("Error creating hero: " + e.getMessage());
        }
    }

    private void listHeroes() {
        if (heroes.isEmpty()) {
            System.out.println("No heroes.");
            return;
        }
        System.out.println("\nCurrent heroes:");
        for (int i = 0; i < heroes.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, heroes.get(i).getFullStatus());
        }
    }

    private void doAttack() {
        if (heroes.size() < 2) {
            System.out.println("Need at least 2 heroes.");
            return;
        }
        listHeroes();
        System.out.print("Attacker #: ");
        int a = parseIndex(sc.nextLine()) - 1;
        System.out.print("Target #: ");
        int t = parseIndex(sc.nextLine()) - 1;
        if (!validIndex(a) || !validIndex(t) || a == t) { System.out.println("Invalid selection."); return; }

        Hero attacker = heroes.get(a);
        Hero target = heroes.get(t);
        if (!attacker.isAlive() || !target.isAlive()) { System.out.println("One is already dead."); return; }

        Command cmd = new AttackCommand(attacker, target);
        cmd.execute();
    }

    private void changeStrategyInteractive() {
        listHeroes();
        System.out.print("Choose hero #: ");
        int idx = parseIndex(sc.nextLine()) - 1;
        if (!validIndex(idx)) return;

        Hero hero = heroes.get(idx);
        System.out.print("New strategy (melee/ranged/magic): ");
        String s = sc.nextLine().trim().toLowerCase();
        AttackStrategy strat = switch (s) {
            case "melee" -> new MeleeAttack();
            case "ranged" -> new RangedAttack();
            case "magic" -> new MagicAttack();
            default -> null;
        };
        if (strat == null) { System.out.println("Unknown strategy."); return; }
        Command cmd = new ChangeStrategyCommand(hero, strat);
        cmd.execute();
    }

    private void applyBuffInteractive() {
        listHeroes();
        System.out.print("Choose hero #: ");
        int idx = parseIndex(sc.nextLine()) - 1;
        if (!validIndex(idx)) return;
        Hero base = heroes.get(idx);

        System.out.print("Buff (shield/strength): ");
        String buff = sc.nextLine().trim().toLowerCase();
        switch (buff) {
            case "shield" -> {
                Hero decorated = new ShieldDecorator(base);
                heroes.set(idx, decorated);
                System.out.println(base.getName() + " got shield.");
            }
            case "strength" -> {
                Hero decorated = new StrengthDecorator(base);
                heroes.set(idx, decorated);
                System.out.println(base.getName() + " got strength buff.");
            }
            default -> System.out.println("Unknown buff.");
        }
    }

    private void manageObserversInteractive() {
        listHeroes();
        System.out.print("Choose hero #: ");
        int idx = parseIndex(sc.nextLine()) - 1;
        if (!validIndex(idx)) return;
        Hero hero = heroes.get(idx);

        System.out.println("""
            1) Add Logger
            2) Add Announcer
            3) Remove Logger
            4) Remove Announcer
            5) Remove all observers
            Choose:""");
        String c = sc.nextLine().trim();
        switch (c) {
            case "1" -> { hero.registerObserver(new BattleLogger()); System.out.println("Logger added."); }
            case "2" -> { hero.registerObserver(new Announcer()); System.out.println("Announcer added."); }
            case "3" -> { hero.removeObserver(BattleLogger.class); System.out.println("Logger removed."); }
            case "4" -> { hero.removeObserver(Announcer.class); System.out.println("Announcer removed."); }
            case "5" -> { hero.clearObservers(); System.out.println("All observers removed."); }
            default -> System.out.println("Unknown choice.");
        }
    }

    private void removeDead() {
        int before = heroes.size();
        heroes.removeIf(h -> !h.isAlive());
        int removed = before - heroes.size();
        System.out.println("Removed " + removed + " dead heroes.");
    }

    private int parseIndex(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return -1; }
    }

    private boolean validIndex(int i) { return i >= 0 && i < heroes.size(); }
}

