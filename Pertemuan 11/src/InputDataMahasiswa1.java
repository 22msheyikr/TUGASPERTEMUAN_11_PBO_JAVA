import java.util.ArrayList;

public class InputDataMahasiswa1 {

    private ArrayList<Mahasiswa1> dataMahasiswa;

    public InputDataMahasiswa1() {
        dataMahasiswa = new ArrayList<>();
    }

    public void insertData(Mahasiswa1 mhs) {
        dataMahasiswa.add(mhs);
    }

    public ArrayList<Mahasiswa1> getALL() {
        return dataMahasiswa;
    }

    public void deleteData(int index) {
        dataMahasiswa.remove(index);
    }
}