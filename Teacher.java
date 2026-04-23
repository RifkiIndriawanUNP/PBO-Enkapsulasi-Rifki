public class Teacher extends Person {
    private int numCourses;
    private String[] courses;
    private static final int MAX_COURSES = 30;

    // Constructor
    public Teacher(String name, String address) {
        super(name, address);
        this.numCourses = 0;
        this.courses = new String[MAX_COURSES];
    }

    // Mengembalikan format "Teacher: name(address)"
    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }

    public boolean addCourse(String course) {
        // Cek apakah matkul sudah ada
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                return false; // Return false jika course sudah ada
            }
        }
        
        // Tambahkan jika belum ada dan masih belum max
        if (numCourses < MAX_COURSES) {
            courses[numCourses] = course;
            numCourses++;
            return true;
        }
        return false;
    }

    // method hapus matkul
    public boolean removeCourse(String course) {
        int courseIndex = -1;
        
        // Cari posisi index dari matkul yang ingin dihapus
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                courseIndex = i;
                break;
            }
        }

        // Return false jika matkul tidak ditemukan
        if (courseIndex == -1) {
            return false; 
        }

        // Hapus dengan cara menggeser elemen array setelahnya ke kiri
        for (int i = courseIndex; i < numCourses - 1; i++) {
            courses[i] = courses[i + 1];
        }
        courses[numCourses - 1] = null; // Kosongkan elemen terakhir
        numCourses--;
        return true;
    }
    // print matkul
    public void printCourses() {
        System.out.print("Mata Kuliah yang diampu: ");
        for (int i = 0; i < numCourses; i++) {
            System.out.print(courses[i] + " | ");
        }
        System.out.println(); // Pindah baris di akhir
    }
}