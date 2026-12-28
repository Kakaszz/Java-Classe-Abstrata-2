package uscs;
public abstract class CartaoWeb {
    //Atributos
    
    protected String destinatario;
    
    public CartaoWeb(String destinatario){
        this.destinatario = destinatario;
    }
    
    public abstract void showMessage();
    
    public String getdestinatario(){
        return destinatario;
    }    
}
