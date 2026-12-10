public class KiemTraHocLuc {
    public String kiemTraHocLuc(double diem){
        if (diem < 0.0|| diem>= 10){
            throw new IllegalArgumentException("diem phai nam trong khoang tu 0 den 10");
        }
        else if (diem>=8.0){
            return "Xuat Sac";
        }
        else if (diem >=6.0 && diem <8.0){
            return "Gioi";
        }
        else if (diem >=4.0 && diem <6.0){
            return "Trung Binh";
        }
        else{
            return "Yeu";
        }
    }
}
