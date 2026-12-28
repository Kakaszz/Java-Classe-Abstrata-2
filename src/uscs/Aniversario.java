package uscs;
public class Aniversario extends CartaoWeb {
    public Aniversario(String destinatario){
        super(destinatario);
    }
    
    @Override
    public void showMessage(){
        System.out.println("Feliz Aniversario " + super.getdestinatario()+
                "Que Deus te abençoe sempre, felicidades!!!");
    }
}
