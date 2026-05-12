import java.util.Collections;
import java.util.Scanner;
import java.util.Arrays;
public class HW1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int chon;
        int count = 0;
        int[] diem = new int[100];
        float diemtrungbinh;
        int count_success=0, count_failed=0;
        int count_good_excelent=0;
        do {
            for(int i = 0; i < 8; i++)
                System.out.print("*");
            System.out.print("QUẢN LÝ ĐIỂM SV");
            for(int i = 0; i < 8; i++)
                System.out.print("*");
            System.out.println();
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            chon = sc.nextInt();
            switch (chon) {

                case 1:
                    int i = 0;
                    while (true) {
                        System.out.print("Nhập vào điểm sinh viên (nhập -1 để dừng): ");
                        int diem_nhap = sc.nextInt();

                        if (diem_nhap == -1) {
                            break;
                        }

                        diem[i] = diem_nhap;
                        i++;
                        count++;
                    }
                    break;
                case 2:
                    for (i = 0; i < count ; i++){
                        System.out.println(diem[i]);
                    }
                    break;
                case 3:
                    int sum = Arrays.stream(diem).sum();
                    diemtrungbinh = sum/count;
                    System.out.println("Điểm trung bình là: " + diemtrungbinh);
                    break;
                case 4:
                    int max = -1;
                    int min = 11;
                    for (i = 0; i < count; i++) {
                        if (diem[i] > max) max = diem[i];
                        if (diem[i] < min) min = diem[i];
                    }
                    System.out.println("Điểm cao nhất là: " + max);
                    System.out.println("Điểm thấp nhất là: " + min);
                    break;
                case 5:
                    for(i = 0; i < count ; i++){
                        if (diem[i] >= 5)
                            count_success++;
                        else count_failed++;
                    }
                    System.out.println("Số sinh viên đạt là: " +  count_success);
                    System.out.println("Số sinh viên trượt là: " + count_failed);
                    break;
                case 6:
                    Arrays.sort(diem);
                    break;
                case 7:
                    for(i = 0; i < count ; i++){
                        if(diem[i] >= 8){
                            count_good_excelent++;
                        }
                    }
                    break;
                case 8:
                    System.exit(0);
            }
        }while (chon > 0 && chon < 9);
    }
}
