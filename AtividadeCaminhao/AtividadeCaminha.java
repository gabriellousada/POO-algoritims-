import java.util.*;

class Encomenda { 
  private String descricao;
  private double peso;
  private double frete;

  public Encomenda(String descricao, double peso, double frete) {
    this.descricao = descricao;
    this.peso = peso;
    this.frete = frete;
  }

  public String getDescricao(){return this.descricao;}

  public double getPeso(){return this.peso;}

  public double getFrete(){return this.frete;}


  @Override
  public String toString(){
    StringBuilder c = new StringBuilder();
    c.append(descricao).append("| ").append(peso).append(" Kg ").append("| ").append("Frete: ").append(frete);
    return c.toString();
  }

}

class Caminhao {
  private String placa;
  private double capacidade;
  private ArrayList<Encomenda> carga;

  public Caminhao(String placa, double capacidade) {
    this.placa = placa;
    this.capacidade = capacidade;
    this.carga = new ArrayList<>();
  }

  public String getPlaca() {return this.placa;}

  public double getCapacidade() {return this.capacidade;}

  public void carrega(Encomenda encomenda){
    if(calcularpesoTotal()+ encomenda.getPeso() <= capacidade) {
      carga.add(encomenda);
      System.out.println("Encomenda carregada: " + encomenda.toString());
    }else{
      System.out.println("Capacidade insuficiente para: " + encomenda.toString());
    }
  }

   public void descarregar(String descricao) {
    boolean removido = carga.removeIf(
        encomenda -> encomenda.getDescricao().equals(descricao)
    );
    if (removido) {
        System.out.println("\nEncomenda descarregada: " + descricao);
    } else {
        System.out.println("\nEncomenda não encontrada: " + descricao);
    }
}

  private double calcularpesoTotal(){
    double total = 0; 

    for(Encomenda encomenda : carga){
      total+= encomenda.getPeso();
    }
    return total;
  }

  public double calcularFreteTotal() {
    double total = 0;
    for (Encomenda encomenda : carga) {
      total += encomenda.getFrete();
    }
     return total;
    }

    @Override
    public String toString(){
      StringBuilder c = new StringBuilder();
      c.append("Caminhao: ").append(getPlaca()).append("(capacidade: ").append(getCapacidade()).append(" KG)\n");
      for (Encomenda encomenda : carga) {
        c.append(" - ").append(encomenda).append("\n");
    }
      c.append("Peso carregado: ").append(calcularpesoTotal()).append("kg").append("\n");
      c.append("Frete total: ").append(calcularFreteTotal());
      return c.toString();
    }

}
public class AtividadeCaminha {
    public static void main(String[] args) {
      Encomenda notebook = new Encomenda("Notebook Dell", 2.5, 35.0);
      Encomenda cadeira = new Encomenda("Cadeira gamer", 18.0, 80.0);
      Encomenda geladeira = new Encomenda("Geladeira", 60.0, 150.0);
      Encomenda micro_ondas = new Encomenda("Micro-ondas", 12.0, 60.0);

      Caminhao caminhao = new Caminhao("OKT-4821",80.0 );

      caminhao.carrega(notebook);
      caminhao.carrega(cadeira);
      caminhao.carrega(geladeira);
      caminhao.carrega(micro_ondas);

      System.out.print(caminhao.toString());

      caminhao.descarregar(cadeira.getDescricao());
      
      System.out.println(cadeira);

      caminhao.carrega(geladeira);

      System.out.print(caminhao.toString());


    }
}