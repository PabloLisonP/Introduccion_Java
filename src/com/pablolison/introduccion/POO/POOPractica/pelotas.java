package com.pablolison.introduccion.POO.POOPractica;
class Producto{

    private String nombre;
    private int precio;

    Producto(String nombre,int precio){
        this.nombre=nombre;
        this.precio=precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }
}

class tienda{

        private Producto[] vitrina= new Producto[3];
        private int numero=0;
    
    public boolean exponer(Producto p){
        if(numero < vitrina.length){
            vitrina[numero]=p;
            numero++;
            return true;
        }
        return false;
    }
     public int valorTotal() {
        int total = 0;
        for (int i = 0; i < numero; i++) {
            total += vitrina[i].getPrecio();
        }
        return total;
    }


}



public class pelotas {
    public static void main(String[] args) {
    Producto[] productos={
        new Producto("Bufanda",35),
        new Producto("Gorra",12)
    };
    valorTotal(total);
}}
