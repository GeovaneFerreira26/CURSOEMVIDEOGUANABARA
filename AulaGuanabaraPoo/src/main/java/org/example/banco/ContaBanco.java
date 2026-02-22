package org.example.banco;

public class ContaBanco {
        // Variaveis da Classe ContaBanco
        public int numConta;
        protected String tipoConta;
        private String donoConta;
        private float saldoConta;
        private boolean status;

        public void estadoAtual(){
            System.out.println("-----------------------------");
            System.out.println("Conta: " + this.getNumConta());
            System.out.println("Tipo: " + this.getTipoConta());
            System.out.println("Dono: " + this.getDonoConta());
            System.out.println("Saldo: " + this.getSaldoConta());
            System.out.println("Status: " + this.getStatus());
        }

        // Métodos da Classe Personalizados ContaBanco

        public void abrirConta(String t){
            this.setTipoConta(t);
            this.setStatus(true); // método modificador
            if (t == "CC"){
                this.setSaldoConta(50);
            }else if (t == "CP"){
                this.setSaldoConta(150);
            }
            System.out.println("Conta Aberta com Sucesso ✅");
        }
        public void fecharConta(){
            if (this.getSaldoConta() > 0){
                System.out.println("Conta não pode ser fechada, ainda há saldo!! ❌");
            } else if (this.getSaldoConta() < 0) {
                System.out.println("Conta não pode ser fechada, há saldo Negativo!! ❌");
            }else{
                this.setStatus(false);
                System.out.println("Conta fechada com sucesso!! ✅");
            }
        }

        public void depositar(float v){
            if (this.getStatus()){
                this.setSaldoConta(this.getSaldoConta() + v);
                System.out.println("Depósito efetuado na Conta de " + this.getDonoConta());
            }else{
                System.out.println("Impossível depositar em uma Conta Fechada! ❌");
            }

        }

        public void sacar(float v){
            if (this.getStatus()){
                if (this.getSaldoConta() >= v){
                    this.setSaldoConta(this.getSaldoConta() - v);
                    System.out.println("Saque realizado na conta de " + this.getDonoConta());
                }else{
                    System.out.println("Saldo insuficiente para Saque! ❌");
                }
            }else{
                System.out.println("Impossível sacar de uma conta fechada!❌");
            }
        }
        public void pagarMensal(){
            int v = 0;
            if (this.getTipoConta() == "CC"){
                v = 12;
            } else if (this.getTipoConta() == "CP") {
                v = 20;
            }
            if (this.getStatus()){
                this.setSaldoConta(this.getSaldoConta() - v);
                System.out.println("Mensalidade paga com sucesso por " + this.donoConta);
            }else {
                System.out.println("Impossível pagar uma conta fechada! ❌");
            }


        }

        // Métodos Especiais

        public ContaBanco(){
            this.setSaldoConta(0);
            this.setStatus(false);
        }

        public int getNumConta() {
            return numConta;
        }

        public void setNumConta(int numConta) {
            this.numConta = numConta;
        }

        public String getTipoConta() {
            return tipoConta;
        }

        public void setTipoConta(String tipoConta) {
            this.tipoConta = tipoConta;
        }

        public String getDonoConta() {
            return donoConta;
        }

        public void setDonoConta(String donoConta) {
            this.donoConta = donoConta;
        }

        public float getSaldoConta() {
            return saldoConta;
        }

        public void setSaldoConta(float saldoConta) {
            this.saldoConta = saldoConta;
        }

        public boolean getStatus() {
            return status;
        }

        public void setStatus(boolean status) {
            this.status = status;
        }


}

