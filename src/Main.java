//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    System.out.println("AUTOMOTORA");
    int año = 0;
    String patente= "";
    String marca,modelo;
    try {
        Auto papu=new Auto();

        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese año");
        año = teclado.nextInt();
        System.out.println("Ingrese Patente:");
        patente = teclado.next();
        System.out.println("Ingrese Modelo:");
        modelo = teclado.next();
        System.out.println("Ingrese marca:");
        marca = teclado.next();
        papu.setAño(año);
        papu.setPatente(patente);
        papu.setModelo(modelo);
        papu.setMarca(marca);


    } catch (Exception e) {
        System.out.println("no simio :v");
    }finally {
        System.out.println("fin proceso");
    }

}
