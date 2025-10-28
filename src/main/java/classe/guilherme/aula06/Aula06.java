/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package classe.guilherme.aula06;

/**
 *
 * @author Guilherme
 */
public class Aula06 {

    public static void main(String[] args) {
        ContaBanco c1 = new ContaBanco();
        ContaBanco c2 = new ContaBanco();
        
        //c1.depositar(45);
        //c1.sacar(45);
        
        c1.abrirConta("cc");
        c2.abrirConta("cp");
        
        
        c1.setDono("Fabiana");
        c1.setNumConta(2222);
        
        c2.setDono("Guilherme");
        c2.setNumConta(1111);
        
        
        c1.depositar(400);
        c2.depositar(100);
        
        c1.estadoAtual();
        c2.estadoAtual();
        
        c1.sacar(50);
        c2.sacar(100);
        
        c1.pagarMensal();
        c2.pagarMensal();
        
         c1.estadoAtual();
        c2.estadoAtual();
        
        c1.sacar(388);
        c2.sacar(130);
        
        c1.fecharConta();
        c2.fecharConta();
        
         c1.estadoAtual();
        c2.estadoAtual();
        
        
        
        
        
        
        
        
        
        
    }
}
