/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classe.guilherme.aula06;

/**
 *
 * @author Guilherme
 */
public class ContaBanco {
    // Atributos da classe ContaBanco
    public int numConta;
    protected String tipo;
    private String dono;
    private double saldo;
    private boolean status;
    
    //Métodos especiais

    public ContaBanco() {
        this.setStatus(false); 
        this.setSaldo(0);
        
    }
    

    
    //Métodos modificadores
    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int n) {
        this.numConta = n;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String t) {
        this.tipo = t;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String d) {
        this.dono = d;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double s) {
        this.saldo = s;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean st) {
        this.status = st;
    }
    
    //Métodos personalizados 
    public void estadoAtual(){
        System.out.println("------------------------------------");
        System.out.println("Titular da conta: " + this.getDono());
        System.out.println("Numero da conta: " + this.getNumConta());
        System.out.println("Conta aberta: " + this.getStatus());
        System.out.println("Tipo da conta: " + this.getTipo());
        System.out.println("Saldo: " + this.getSaldo());
        
        
        
    }
    
    
    
    public void abrirConta(String t){
        this.setTipo(t);
        this.setStatus(true);
        
        if (t == "cc") {
            this.setSaldo(50);
        } else if(t == "cp"){
            this.setSaldo(150);
        }
        System.out.println("Conta aberta com sucesso!");
       
        
    }
    public void fecharConta(){
        if (this.getSaldo() > 0){
           System.out.println("Conta não pode ser fechada porque ainda tem dinheiro"); 
        }
        else if (this.getSaldo() < 0){
            
            System.out.println("Conta não pode ser fechada porquê tem débito em aberto");
        }
        else{
            System.out.println("Conta fechada com sucesso!");
        }
        
    }
    
    public void depositar(float qtd){
        if (this.getStatus()) {
            this.setSaldo(this.getSaldo() + qtd);
            System.out.println("Deposito realizado com sucesso!");
        } else {
            System.out.println("Impossivel depositar em uma conta fechada!");
        }
        
        
    }
    public void sacar(float qtd){
        if (this.getStatus()) {
           if(this.getSaldo() >= qtd){
               this.setSaldo(getSaldo() - qtd);
               System.out.println("Saque realizado na conta de " + this.getDono());
           } else{
               System.out.println("Saldo insuficiente para saque");
           }
        } else {
            System.out.println("A conta precisa estar aberta para realizar o saque!");
        }
        
            
        
        
    }
    public void pagarMensal(){
        int v = 0;
        
        if (this.getTipo() == "cp") {
            v = 20;
           // this.setSaldo(this.getSaldo() - v);
            
        } else if (this.getTipo() == "cc"){
            v = 12;
           // this.setSaldo(this.getSaldo() - v);
        }
        if (this.getStatus()) {
            if(this.getSaldo() >= v){
                this.setSaldo(this.getSaldo() - v);
                System.out.println("Mensalidade paga com sucesso por" + this.getDono());
            } else{
                System.out.println("Saldo insuficiente para pagar mensalidade");
            }
        } else {
            System.out.println("Não é possível pagar mensalidade com a conta fechada");
        }
        
        
        
        
    }
    
    
    
}
