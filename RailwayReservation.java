import java.util.*;
class Passenger {
    int id, age;
    String name, pref, status, berth = "-";
    char gender;
    Passenger(int id, String name, int age, char gender, String pref) {
        this.id = id; this.name = name; this.age = age;
        this.gender = gender; this.pref = pref;
    }
}
public class RailwayReservation {
    static Map<String, Integer> avail = new LinkedHashMap<>();
    static List<Passenger> all = new ArrayList<>();
    static LinkedList<Passenger> rac = new LinkedList<>();
    static LinkedList<Passenger> wl = new LinkedList<>();
    static int idCounter = 1;
    public static void main(String[] args) {
        avail.put("L", 18); avail.put("M", 18); avail.put("U", 18); avail.put("SU", 9);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Book  2. Cancel  3. Print  4. Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Name Age Gender(M/F) Preference(L/M/U/SU): ");
                String name = sc.next();
                int age = sc.nextInt();
                char g = sc.next().toUpperCase().charAt(0);
                String pref = sc.next().toUpperCase();
                book(name, age, g, pref);
            } else if (ch == 2) {
                System.out.print("Ticket ID to cancel: ");
                cancel(sc.nextInt());
            } else if (ch == 3) {
                print();
            } else break;
        }
        sc.close();
    }

    static void book(String name, int age, char g, String pref) {
        Passenger p = new Passenger(idCounter, name, age, g, pref);

        if (age < 5) {                       // child: no berth
            p.status = "CHILD";
            all.add(p);
            System.out.println("Ticket ID " + idCounter++ + " (child, no berth)");
            return;
        }

        if (age >= 60 && avail.get("L") > 0) pref = "L";   // senior citizen priority

        String berth = null;
        if (avail.get(pref) != null && avail.get(pref) > 0) berth = pref;
        else {
            for (String k : avail.keySet())
                if (avail.get(k) > 0) { berth = k; break; }
        }

        if (berth != null) {
            avail.put(berth, avail.get(berth) - 1);
            p.status = "CNF";
            p.berth = berth;
        } else if (rac.size() < 18) {
            p.status = "RAC";
            rac.add(p);
        } else if (wl.size() < 10) {
            p.status = "WL";
            wl.add(p);
        } else {
            System.out.println("No tickets available");
            return;
        }
        all.add(p);
        System.out.println("Booked. Ticket ID " + idCounter++ + " Status: " + p.status
                + (p.status.equals("CNF") ? " (" + p.berth + ")" : ""));
    }
    static void cancel(int id) {
        Passenger p = null;
        for (Passenger x : all) if (x.id == id) p = x;

        if (p == null) {
            System.out.println("Ticket not found");
            return;
        }
        all.remove(p);
        if (p.status.equals("CNF")) {
            if (!rac.isEmpty()) {
                Passenger r = rac.poll();      // RAC -> confirmed, takes freed berth
                r.status = "CNF";
                r.berth = p.berth;
                promoteWL();
            } else {
                avail.put(p.berth, avail.get(p.berth) + 1);
            }
        } else if (p.status.equals("RAC")) {
            rac.remove(p);
            promoteWL();
        } else if (p.status.equals("WL")) {
            wl.remove(p);
        }
        System.out.println("Ticket " + id + " cancelled");
    }
    static void promoteWL() {                  // WL -> RAC
        if (!wl.isEmpty()) {
            Passenger w = wl.poll();
            w.status = "RAC";
            rac.add(w);
        }
    }
    static void print() {
        System.out.println("ID\tName\tAge\tSex\tStatus\tBerth");
        for (Passenger p : all)
            System.out.println(p.id + "\t" + p.name + "\t" + p.age + "\t" + p.gender
                    + "\t" + p.status + "\t" + p.berth);

        System.out.println("\nAvailable berths: " + avail);
        System.out.println("RAC: " + rac.size() + "/18   WL: " + wl.size() + "/10");
    }
}