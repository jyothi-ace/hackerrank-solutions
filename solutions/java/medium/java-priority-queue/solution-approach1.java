// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-priority-queue/problem?isFullScreen=true
// Problem     Java Priority Queue
// Difficulty  Medium
// Subdomain   Data Structures
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-29, 12:03 p.m.
// ──────────────────────────────────────────────────


class Student {
    private final int id;
    private final String name;
    private final double cgpa;

    public Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCGPA() {
        return cgpa;
    }
}

class Priorities {
    public List<Student> getStudents(List<String> events) {
        java.util.Comparator<Student> comparator = new java.util.Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                int cgpaCompare = Double.compare(s2.getCGPA(), s1.getCGPA());
                if (cgpaCompare != 0) {
                    return cgpaCompare;
                }
                int nameCompare = s1.getName().compareTo(s2.getName());
                if (nameCompare != 0) {
                    return nameCompare;
                }
                return Integer.compare(s1.getID(), s2.getID());
            }
        };

        java.util.PriorityQueue<Student> queue =
            new java.util.PriorityQueue<Student>(Math.max(1, events.size()), comparator);

        for (String event : events) {
            String[] parts = event.trim().split("\\s+");
            if (parts[0].equals("ENTER")) {
                String name = parts[1];
                double cgpa = Double.parseDouble(parts[2]);
                int id = Integer.parseInt(parts[3]);
                queue.add(new Student(id, name, cgpa));
            } else if (parts[0].equals("SERVED")) {
                queue.poll();
            }
        }

        List<Student> remaining = new ArrayList<Student>();
        while (!queue.isEmpty()) {
            remaining.add(queue.poll());
        }
        return remaining;
    }
}


