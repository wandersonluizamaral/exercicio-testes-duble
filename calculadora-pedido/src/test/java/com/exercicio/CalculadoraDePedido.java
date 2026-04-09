public class CalculadoraDePedido {

  private IMotorDesconto motorDesconto;

  public CalculadoraDePedido(IMotorDesconto motor) {
    this.motorDesconto = motor;
  }

  public double calcularValorFinal(IPedido pedido) {
    double valorBruto = pedido.getValorBruto();
    double desconto = motorDesconto.calcularDesconto(pedido);
    return valorBruto - (valorBruto * desconto);
  }
}