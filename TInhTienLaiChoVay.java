import java.util.Scanner;
public class TInhTienLaiChoVay {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập số lượng tiền muốn vay");
        double soTienVay = scanner.nextDouble();
        System.out.println("Bạn muốn vay bao nhiêu tháng");
        int soThang = scanner.nextInt();
        double laiSuatNam = 0.08;
        double laiSuatPhaiTra = 0;
        if(soTienVay > 0){
            if(soThang > 0){
                laiSuatPhaiTra = soTienVay*(laiSuatNam/12) *soThang;
            }
        }
        System.out.println("Số tiền bạn vay là : "+soTienVay);
        System.out.println("Số tháng bạn vay là : "+soThang);
        System.out.println("Lãi suất vay được tính là : " +"8%/năm");
        System.out.println("Số tiền lãi là : "+laiSuatPhaiTra);
        System.out.println("Tổng gốc và lãi phải trả là : "+soTienVay+" * ("+laiSuatNam+"/12 )"+"*"+soThang+" = "+(soTienVay+laiSuatPhaiTra));
    }
}
