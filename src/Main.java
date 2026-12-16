public class Main {

    public static void main(String[] args) {
        Microbe bad = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + bad);

        PetriDish dish = new PetriDish("Dish A", 20);
        dish.add(new Microbe("Kirill", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 90, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 40, 0.5));
        dish.add(new Microbe("Big", "Bacillus", 85, 4.0));
        dish.add(new Microbe("Rod", "Bacillus", 60, 2.0));
        dish.add(new Microbe("Spore", "Bacillus", 75, 1.5));
        dish.add(bad);

        dish.printReport();

        for (int i = 1; i <= 10; i++) {
            if (i <= 3) {
                dish.feedAll(20);
            }
            int born = dish.tick();
            dish.printReport();

            int removed = dish.removeDead();
            System.out.println("Born: " + born + ", removed dead: " + removed);

            System.out.println();
        }
        System.out.println(dish);

        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));

    }
}
