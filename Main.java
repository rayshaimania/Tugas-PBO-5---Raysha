import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Simulasi Input Dosen
        System.out.println("--- Input Data Dosen ---");
        System.out.print("Nama Dosen: ");
        String teacherName = scanner.nextLine();
        System.out.print("Alamat Dosen: ");
        String teacherAddr = scanner.nextLine();
        Teacher teacher = new Teacher(teacherName, teacherAddr);

        System.out.print("Tambah Mata Kuliah diampu: ");
        String mk = scanner.nextLine();
        if (teacher.addCourse(mk)) {
            System.out.println("Mata kuliah " + mk + " berhasil ditambahkan.");
        }

        // Simulasi Input Mahasiswa
        System.out.println("\n--- Input Data Mahasiswa ---");
        System.out.print("Nama Mahasiswa: ");
        String studentName = scanner.nextLine();
        System.out.print("Alamat Mahasiswa: ");
        String studentAddr = scanner.nextLine();
        Student student = new Student(studentName, studentAddr);

        System.out.print("Masukkan Nama Mata Kuliah: ");
        String courseName = scanner.nextLine();
        System.out.print("Masukkan Nilai: ");
        int grade = scanner.nextInt();
        student.addCourseGrade(courseName, grade);

        // Output Hasil
        System.out.println("\n--- Hasil Ringkasan ---");
        System.out.println(teacher.toString());
        System.out.println(student.toString());
        student.printGrades();
        System.out.println("Rata-rata Nilai: " + student.getAverageGrade());

        scanner.close();
    }
}