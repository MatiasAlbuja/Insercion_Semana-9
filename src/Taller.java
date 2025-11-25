import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;

public class Taller {
    private List<Motocicleta>motocicletas;

    public Taller(){
        motocicletas = new ArrayList<Motocicleta>();
        predefinir();
    }

    public void predefinir(){
        motocicletas.add(new Motocicleta(1,"Honda",100,2000,1500f));
        motocicletas.add(new Motocicleta(2,"Misubishi",500,2010,1800f));
        motocicletas.add(new Motocicleta(3,"Suzuki",200,2020,2500f));
        motocicletas.add(new Motocicleta(4,"Kawasaki",300,1999,980.5f));
        motocicletas.add(new Motocicleta(5,"Mercedes",280,2021,1349.57f));

    }
    public void agregar (Motocicleta moto){
        motocicletas.add(moto);
    }

    public void ordenarID (){
        Motocicleta aux;

        for (int i=0;i<motocicletas.size()-1;i++){
            for (int j=i+1;j<motocicletas.size();j++){
                if (motocicletas.get(i).getCodigo()>motocicletas.get(j).getCodigo()){
                    aux = motocicletas.get(i);
                    motocicletas.set(i,motocicletas.get(j));
                    motocicletas.set(j,aux);
                }
            }
        }

    }

    public void ordenarPrecio(){
        Motocicleta aux;
        int j;
        for (int i = 1; i<motocicletas.size(); i++){
            aux=motocicletas.get(i);
            j = i-1;

            while (j>=0 && aux.getPrecio()<motocicletas.get(j).getPrecio() ){
                motocicletas.set(j+1, motocicletas.get(j));
                j --;
            }
            motocicletas.set(j+1,aux);
        }
    }

    public void ordenarCilindraje(){
        Motocicleta aux;
        int j;
        for (int i = 1; i<motocicletas.size(); i++){
            aux=motocicletas.get(i);
            j = i-1;

            while (j>=0 && aux.getCilindraje()>motocicletas.get(j).getCilindraje() ){
                motocicletas.set(j+1, motocicletas.get(j));
                j --;
            }
            motocicletas.set(j+1,aux);
        }
    }

    public List<Motocicleta> getMotocicletas() {
        return motocicletas;
    }

}
