import java.util.ArrayList;

public class Concessionaria {

    // Classe base Veiculo
    static class Veiculo {
        private String placa;
        private String marca;
        private String modelo;
        private int ano;
        private double valor;

        public Veiculo(String placa, String marca, String modelo, int ano, double valor) {
            this.placa = placa;
            this.marca = marca;
            this.modelo = modelo;
            this.ano = ano;
            this.valor = valor;
        }

        public String getPlaca() { return placa; }
        public void setPlaca(String placa) { this.placa = placa; }

        public String getMarca() { return marca; }
        public void setMarca(String marca) { this.marca = marca; }

        public String getModelo() { return modelo; }
        public void setModelo(String modelo) { this.modelo = modelo; }

        public int getAno() { return ano; }
        public void setAno(int ano) { this.ano = ano; }

        public double getValor() { return valor; }
        public void setValor(double valor) { this.valor = valor; }

        public double calcularIpva() {
            return valor * 0.04;
        }

        public void exibirInformacoes() {
            System.out.println("Placa: " + placa);
            System.out.println("Marca: " + marca);
            System.out.println("Modelo: " + modelo);
            System.out.println("Ano: " + ano);
            System.out.println("Valor: R$ " + valor);
            System.out.println("IPVA: R$ " + calcularIpva());
        }
    }

    // Classe Carro
    static class Carro extends Veiculo {
        private int numeroPortas;

        public Carro(String placa, String marca, String modelo, int ano, double valor, int numeroPortas) {
            super(placa, marca, modelo, ano, valor);
            this.numeroPortas = numeroPortas;
        }

        public int getNumeroPortas() { return numeroPortas; }
        public void setNumeroPortas(int numeroPortas) { this.numeroPortas = numeroPortas; }

        @Override
        public double calcularIpva() {
            return getValor() * 0.035;
        }

        @Override
        public void exibirInformacoes() {
            super.exibirInformacoes();
            System.out.println("Número de portas: " + numeroPortas);
            System.out.println("----------------------------------");
        }
    }

    // Classe Moto
    static class Moto extends Veiculo {
        private int cilindradas;

        public Moto(String placa, String marca, String modelo, int ano, double valor, int cilindradas) {
            super(placa, marca, modelo, ano, valor);
            this.cilindradas = cilindradas;
        }

        public int getCilindradas() { return cilindradas; }
        public void setCilindradas(int cilindradas) { this.cilindradas = cilindradas; }

        @Override
        public double calcularIpva() {
            return getValor() * 0.025;
        }

        @Override
        public void exibirInformacoes() {
            super.exibirInformacoes();
            System.out.println("Cilindradas: " + cilindradas);
            System.out.println("----------------------------------");
        }
    }

    // Classe Caminhao
    static class Caminhao extends Veiculo {
        private double capacidadeCarga;

        public Caminhao(String placa, String marca, String modelo, int ano, double valor, double capacidadeCarga) {
            super(placa, marca, modelo, ano, valor);
            this.capacidadeCarga = capacidadeCarga;
        }

        public double getCapacidadeCarga() { return capacidadeCarga; }
        public void setCapacidadeCarga(double capacidadeCarga) { this.capacidadeCarga = capacidadeCarga; }

        @Override
        public double calcularIpva() {
            return getValor() * (capacidadeCarga <= 5 ? 0.02 : 0.03);
        }

        @Override
        public void exibirInformacoes() {
            super.exibirInformacoes();
            System.out.println("Capacidade de carga: " + capacidadeCarga + " toneladas");
            System.out.println("----------------------------------");
        }
    }

    // Método principal
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Carro("ABC1234", "Toyota", "Corolla", 2020, 80000, 4));
        veiculos.add(new Carro("DEF5678", "Honda", "Civic", 2021, 90000, 4));
        veiculos.add(new Carro("GHI9012", "Ford", "Ka", 2019, 45000, 2));

        veiculos.add(new Moto("JKL3456", "Yamaha", "Fazer", 2022, 18000, 250));
        veiculos.add(new Moto("MNO7890", "Honda", "CG 160", 2020, 12000, 160));

        veiculos.add(new Caminhao("PQR1234", "Volvo", "FH", 2018, 250000, 6));
        veiculos.add(new Caminhao("STU5678", "Mercedes", "Atego", 2019, 180000, 4.5));

        for (Veiculo v : veiculos) {
            v.exibirInformacoes();
        }
    }
}