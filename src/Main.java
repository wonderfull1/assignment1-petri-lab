public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Zhangir", "E.coli", 70, 1.0));
        dish.add(new Microbe("Alpha", "E.coli", 85, 1.5));
        dish.add(new Microbe("Giant", "B.subtilis", 40, 8.0));
        dish.add(new Microbe("Tiny", "B.subtilis", 60, 0.5));
        dish.add(new Microbe("Nova", "S.aureus", 75, 2.0));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t == 1) {
                System.out.println(">> Feeding all microbes (+15 energy)");
                dish.feedAll(15);
            }

            int born = dish.tick();
            System.out.println(">> Tick " + t + " completed (daughters added: " + born + ")");
            dish.printReport();

            if (t == 4) {
                int removed = dish.removeDead();
                System.out.println(">> Removed dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("=== Final Summary ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
