import java.util.Random;

public class Mytestingclass {
    private int id;
    private String name;

    public Mytestingclass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int hashCode() {
        int hash = 0;

        hash = hash * 31 + id;

        if (name != null) {
            for (int i = 0; i < name.length(); i++) {
                hash = hash * 31 + name.charAt(i);
            }
        }

        if (hash < 0) hash = hash * -1;

        return hash;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mytestingclass)) return false;
        Mytestingclass other = (Mytestingclass) o;
        return this.id == other.id && this.name.equals(other.name);
    }

    public String toString() {
        return "Mytestingclass { id=" + id + ", name=" + name + " }";
    }

    public static void main(String[] args) {
        Myhashtable<Mytestingclass, Student> table = new Myhashtable<>(100);

        String[] names = {"Alice", "Bob", "Carol", "Dave", "Eve",
                          "Frank", "Grace", "Heidi", "Ivan", "Judy"};

        Random random = new Random();

        for (int i = 0; i < 10000; i++) {
            int randomId = random.nextInt(100000);
            String randomName = names[random.nextInt(names.length)];
            double randomGpa = 2.0 + random.nextDouble() * 2.0;

            Mytestingclass key = new Mytestingclass(randomId, randomName);
            Student value = new Student(randomName, randomGpa);

            table.put(key, value);
        }

        System.out.println("Total elements stored: " + table.getSize());
        System.out.println();
        table.printBucketSizes();
    }
}
