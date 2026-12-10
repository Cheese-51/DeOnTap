public class KiemTraTuoi {
    public boolean kiemTraDoTuoi( int tuoi){
        if (tuoi <18|| tuoi > 60) {
            throw new IllegalArgumentException("do tuoi phai nam trong khoang 18 - 60");
        }
        return true;
    }
}
