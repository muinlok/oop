public class Introduction {
    public static void main(String[] args) {
        System.out.println("Nguyễn Nhật Anh	24020017	CTK45	muinlok	24020017@vnu.edu.vn");

        for (int i = 9; i > 0; i--) {
            System.out.println(i + " bottle" + (i > 1 ? "s" : "") + " of beer on the wall, " + i + " bottle" + (i > 1 ? "s" : "") + " of beer.");
            System.out.println("Take one down, pass it around,");
            if (i - 1 > 0) {
                System.out.println((i - 1) + " bottle" + ((i - 1) > 1 ? "s" : "") + " of beer on the wall, " + (i - 1) + " bottle" + ((i - 1) > 1 ? "s" : "") + " of beer.");
            } else {
                System.out.println("No more bottles of beer on the wall.");
            }
        }
    }
}
