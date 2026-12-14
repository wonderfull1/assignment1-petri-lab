public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        // --- Normal cases ---
        Microbe m1 = new Microbe("Bob", "E.coli", 70, 1.5);
        check("normal: valid constructor fields",
                m1.getName().equals("Bob")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 70
                        && m1.getSize() == 1.5
                        && m1.getGeneration() == 1
                        && m1.isAlive());

        check("normal: metabolism rounds up (1.5 -> 5)", m1.metabolism() == 5);

        Microbe parent = new Microbe("Bob", "E.coli", 81, 1.0);
        Microbe daughter = parent.divide();
        check("normal: divide splits energy (81 -> 40/40) and increments generation",
                daughter != null
                        && parent.getEnergy() == 40
                        && daughter.getEnergy() == 40
                        && daughter.getGeneration() == 2
                        && daughter.getName().equals("Bob-g2")
                        && daughter.getSpecies().equals("E.coli"));

        PetriDish d1 = new PetriDish("Lab", 5);
        Microbe a = new Microbe("A", "E.coli", 50, 1.0);
        Microbe b = new Microbe("B", "E.coli", 1, 1.0);
        Microbe c = new Microbe("C", "E.coli", 60, 1.0);
        d1.add(a);
        d1.add(b);
        d1.add(c);
        b.live(); // dies
        int removed = d1.removeDead();
        check("normal: removeDead compacts order and updates count",
                removed == 1
                        && d1.getCount() == 2
                        && d1.get(0) == a
                        && d1.get(1) == c
                        && d1.get(2) == null);

        // --- Boundary cases ---
        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 1.0);
        boolean aliveBeforeTick = zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0;
        zeroEnergy.live();
        check("boundary: energy 0 starts alive and dies on first live()",
                aliveBeforeTick && !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe capped = new Microbe("Cap", "E.coli", 90, 1.0);
        boolean ateHuge = capped.eat(Integer.MAX_VALUE);
        check("boundary: eat caps at 100 without int overflow",
                ateHuge && capped.getEnergy() == 100);

        Microbe b79 = new Microbe("B79", "E.coli", 79, 1.0);
        Microbe b80 = new Microbe("B80", "E.coli", 80, 1.0);
        check("boundary: canDivide false at 79, true at 80",
                !b79.canDivide() && b80.canDivide());

        PetriDish fullDish = new PetriDish("Small", 1);
        Microbe crowded = new Microbe("Solo", "E.coli", 90, 1.0);
        fullDish.add(crowded);
        boolean addedExtra = fullDish.add(new Microbe("Extra", "E.coli"));
        int addedInTick = fullDish.tick(); // 90 - 3 = 87 -> divides to 43, daughter lost
        check("boundary: full dish rejects add and loses daughter while parent still splits energy",
                !addedExtra && addedInTick == 0 && crowded.getEnergy() == 43 && fullDish.getCount() == 1);

        // --- Invalid cases ---
        Microbe bad = new Microbe("   ", null, 500, -3.0);
        check("invalid: constructor replaces invalid values with defaults",
                bad.getName().equals("microbe")
                        && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50
                        && bad.getSize() == 1.0);

        Microbe m2 = new Microbe("Valid", "E.coli", 50, 2.0);
        boolean setBadName = m2.setName("   ");
        boolean setNaNSize = m2.setSize(Double.NaN);
        check("invalid: setName(blank) and setSize(NaN) return false and keep old values",
                !setBadName && !setNaNSize
                        && m2.getName().equals("Valid")
                        && m2.getSize() == 2.0);

        boolean eatNeg = m2.eat(-10);
        boolean eatZero = m2.eat(0);
        check("invalid: eat rejects non-positive food",
                !eatNeg && !eatZero && m2.getEnergy() == 50);

        PetriDish badDish = new PetriDish("", 0);
        check("invalid: dish defaults, add(null), and out-of-bounds get",
                badDish.getLabel().equals("dish")
                        && badDish.getCapacity() == 10
                        && !badDish.add(null)
                        && badDish.get(-1) == null
                        && badDish.get(0) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}