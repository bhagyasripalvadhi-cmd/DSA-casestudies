import java.util.Scanner;

class FenwickTree {
    int[] tree;
    int n;

    FenwickTree(int size) {
        n = size;
        tree = new int[n + 1];
    }

    // Update marks
    void update(int index, int value) {
        while (index <= n) {
            tree[index] += value;
            index += index & (-index);
        }
    }

    // Prefix sum query
    int query(int index) {
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= index & (-index);
        }
        return sum;
    }

    // Range sum query
    int rangeQuery(int left, int right) {
        return query(right) - query(left - 1);
    }
}

public class StudentMarksManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n + 1];
        FenwickTree ft = new FenwickTree(n);

        System.out.println("Enter marks of students:");
        for (int i = 1; i <= n; i++) {
            marks[i] = sc.nextInt();
            ft.update(i, marks[i]);
        }

        while (true) {
            System.out.println("\n1. Update Marks");
            System.out.println("2. Total Marks of Range");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter student index: ");
                    int index = sc.nextInt();

                    System.out.print("Enter new marks: ");
                    int newMarks = sc.nextInt();

                    int diff = newMarks - marks[index];
                    marks[index] = newMarks;
                    ft.update(index, diff);

                    System.out.println("Marks updated successfully.");
                    break;

                case 2:
                    System.out.print("Enter start index: ");
                    int left = sc.nextInt();

                    System.out.print("Enter end index: ");
                    int right = sc.nextInt();

                    int total = ft.rangeQuery(left, right);
                    System.out.println("Total Marks = " + total);
                    break;

                case 3:
                    System.out.println("Program Ended.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}