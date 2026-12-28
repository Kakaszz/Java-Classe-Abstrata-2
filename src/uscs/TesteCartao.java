package uscs;
public class TesteCartao {
    public static void main(String[] args) {
        
        CartaoWeb c1 = new DiaDosNamorados ("Fernanda");
        CartaoWeb c2 = new Natal ("Carol");
        CartaoWeb c3 = new Aniversario ("Kayane");
        
        c1.showMessage();
        c2.showMessage();
        c3.showMessage();
        
        
    }
    
}
