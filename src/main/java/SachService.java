import java.util.ArrayList;

public class SachService {
    ArrayList<Sach> listS = new ArrayList<>();
    public boolean Sua(String id,String tenmoi,int sotrangmoi,String tentacgiamoi,int lantaibanmoi){
        for (Sach s : listS){
            if(s.getId().equals(id)){
                if(tenmoi == null || tenmoi.trim().isEmpty())
                    throw new IllegalArgumentException("Ten ko hop le");
                if(!tenmoi.matches("^[a-zA-Z0-9\\s]+$"))
                    throw new IllegalArgumentException("Ten ko dc chua ky tu dac biet");
                if(sotrangmoi <1 || sotrangmoi >50)
                    throw new IllegalArgumentException("So trang ko hop le");
                if(tentacgiamoi == null || tentacgiamoi.trim().isEmpty())
                    throw new IllegalArgumentException("Ten tac gia ko hop le");
                if(!tentacgiamoi.matches("^[a-zA-Z0-9\\s]+$"))
                    throw new IllegalArgumentException("Ten tac gia ko dc chua ky tu dac biet");
                if(lantaibanmoi <0 || lantaibanmoi>10)
                    throw new IllegalArgumentException("Lan tai ban ko hop le");
                s.setTen(tenmoi);
                s.setSotrang(sotrangmoi);
                s.setTentacgia(tentacgiamoi);
                s.setLantaiban(lantaibanmoi);
                return true;
            }
        }
        throw new IllegalArgumentException("Ko tim thay ID");
    }
    public boolean Add(Sach s){
            if(s.getId().equals(s.getId())){
                if(s.getTen() == null || s.getTen().trim().isEmpty())
                    throw new IllegalArgumentException("Ten ko hop le");
                if(!s.getTen().matches("^[a-zA-Z0-9\\s]+$"))
                    throw new IllegalArgumentException("Ten ko dc chua ky tu dac biet");
                if(s.getSotrang() <1 || s.getSotrang() >50)
                    throw new IllegalArgumentException("So trang ko hop le");
                if(s.getTentacgia() == null || s.getTentacgia().trim().isEmpty())
                    throw new IllegalArgumentException("Ten tac gia ko hop le");
                if(!s.getTentacgia().matches("^[a-zA-Z0-9\\s]+$"))
                    throw new IllegalArgumentException("Ten tac gia ko dc chua ky tu dac biet");
                if(s.getLantaiban() <0 || s.getLantaiban()>10)
                    throw new IllegalArgumentException("Lan tai ban ko hop le");
        }
        for(Sach datontai : listS){
            if(datontai.getId().equals(s.getId()))
                throw new IllegalArgumentException("Ko dc them Id da ton tai");
        }
        listS.add(s);
        return true;
    }
}
