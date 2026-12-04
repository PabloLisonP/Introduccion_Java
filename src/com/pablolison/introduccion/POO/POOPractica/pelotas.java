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

public int getNumero(){
    return numero;
}
}
public class pelotas {
    public static void main(String[] args) {
    tienda miTienda=new tienda();
        Producto[] productos={

        new Producto("Bufanda",15),
        new Producto("Gorra",12),
        new Producto("Balon Firmado", 40),
        new Producto("Llavero",3)
    };
    

    for(int i = 0;i< productos.length;i++){
        if(miTienda.exponer(productos[i])){
            System.out.println("Expuesto: "+ productos[i].getNombre() + " cuesta"+ productos[i].getPrecio() );
        }else{
            System.out.println("Vitrina llena: no cabe " + productos[i].getNombre());
        }
    }System.out.println("Valor total: " + miTienda.valorTotal() + " euros en " + miTienda.getNumero() + " productos.");
}}
