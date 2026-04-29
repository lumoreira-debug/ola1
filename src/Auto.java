public class Auto {
    //atributos
    private String patente;
    private int año;
    private String marca;
    private String modelo;
    //constructor

    public Auto() {
    }
    //accesadores y mutadores

    public void setPatente(String patente) {

        this.patente = patente;
    }

    public String getPatente() {
        return patente;
    }

    public int getAño() {
        return año;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setAño(int año) {
        if (año>=2018 && año<=2026) {
            this.año = año;
        }else{
            System.out.println("error en ingreso año");
        }

        this.año = año;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
