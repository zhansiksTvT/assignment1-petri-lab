public class PetriTest {

    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // normal
        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        check("name is Bob", bob.getName().equals("Bob"));
        check("new microbe is generation 1", bob.getGeneration() == 1);

        Microbe daughter = bob.divide();
        check("parent energy after divide is 45", bob.getEnergy() == 45);
        check("daughter name is Bob-g2", daughter.getName().equals("Bob-g2"));
        check("daughter generation is 2", daughter.getGeneration() == 2);

        Microbe m = new Microbe("M", "E.coli", 50, 1.5);
        check("metabolism of size 1.5 is 5", m.metabolism() == 5);

        // boundary
        Microbe full = new Microbe("Full", "E.coli", 95, 1.0);
        full.eat(1000000);
        check("energy is capped at 100", full.getEnergy() == 100);

        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);
        check("energy 0 is still alive", zero.isAlive());
        zero.live();
        check("energy 0 dies after live", zero.isAlive() == false);

        Microbe m80 = new Microbe("A", "E.coli", 80, 1.0);
        check("energy 80 can divide", m80.canDivide());

        PetriDish small = new PetriDish("Small", 1);
        small.add(new Microbe("One", "E.coli"));
        check("full dish does not add", small.add(new Microbe("Two", "E.coli")) == false);

        // invalid
        Microbe wrong = new Microbe("", null, 500, -3);
        check("blank name becomes microbe", wrong.getName().equals("microbe"));
        check("null species becomes unknown", wrong.getSpecies().equals("unknown"));
        check("energy 500 becomes 50", wrong.getEnergy() == 50);
        check("size -3 becomes 1.0", wrong.getSize() == 1.0);
        check("setSize NaN returns false", wrong.setSize(Double.NaN) == false);
        check("eat -5 returns false", wrong.eat(-5) == false);

        PetriDish badDish = new PetriDish("", 500);
        check("capacity 500 becomes 10", badDish.getCapacity() == 10);
        check("add null returns false", badDish.add(null) == false);

        // removeDead
        PetriDish dish = new PetriDish("D", 5);
        Microbe dead = new Microbe("Dead", "E.coli", 0, 1.0);
        dead.live();
        dish.add(new Microbe("First", "E.coli"));
        dish.add(dead);
        dish.add(new Microbe("Second", "E.coli"));
        check("removeDead removes 1", dish.removeDead() == 1);
        check("no gap after removeDead", dish.get(1).getName().equals("Second"));

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}