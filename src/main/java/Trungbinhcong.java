public class Trungbinhcong {
   public double Trungbinh(int phepchia, double toan, double ly, double hoa){
       if(toan <1 || toan>10 || ly <1 || ly>10 || hoa <1 || hoa>10)
           throw new IllegalArgumentException("Diem ko hop le");
       if(phepchia == 0)
           throw new IllegalArgumentException("Phep chia phai khac 0");
       return (toan + ly + hoa) / phepchia;
   }
}
