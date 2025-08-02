/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.de.aula.dss;

/**
 *
 * @author jose2
 */
class CifradoMD5 extends patronesMD5{
    public CifradoMD5() {
}
    public String cifradoCaracteres(String clave){
        
        char c;
        char cc;
        String claveCifrada="";
        
        for (int i = 0; i < clave.length(); i++) {
            c= clave.charAt(i);
            cc=cifradoDelCaracter(c,clave.length(),i);
            claveCifrada+=cc;
            
        }
 
    return claveCifrada;
    }
    
    private char cifradoDelCaracter(char c,int longitud,int i){
        int indice;
        char cc;
       if(p1.indexOf(c) !=-1){
          indice=p1.indexOf(c)+longitud+i;
          cc=p2.charAt(indice);
          return cc;
        }
        
    return ' ';
    
    }
}

    

