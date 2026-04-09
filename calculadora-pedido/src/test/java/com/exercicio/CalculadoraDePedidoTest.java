import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CalculadoraDePedidoTest {

  @Mock
  private IPedido pedido;

  @Mock
  private IMotorDesconto motorDesconto;

  @Test
  void semDesconto_retornaValorBruto() {
    when(pedido.getValorBruto()).thenReturn(100.0);
    when(motorDesconto.calcularDesconto(pedido)).thenReturn(0.0);
    CalculadoraDePedido calc = new CalculadoraDePedido(motorDesconto);
    assertEquals(100.0, calc.calcularValorFinal(pedido));
  }

  @Test
  void desconto50por_retornaMetade() {
    when(pedido.getValorBruto()).thenReturn(200.0);
    when(motorDesconto.calcularDesconto(pedido)).thenReturn(0.5);
    CalculadoraDePedido calc = new CalculadoraDePedido(motorDesconto);
    assertEquals(100.0, calc.calcularValorFinal(pedido));
  }

  @Test
  void desconto100por_retornaZero() {
    when(pedido.getValorBruto()).thenReturn(150.0);
    when(motorDesconto.calcularDesconto(pedido)).thenReturn(1.0);
    CalculadoraDePedido calc = new CalculadoraDePedido(motorDesconto);
    assertEquals(0.0, calc.calcularValorFinal(pedido));
  }

  @Test
  void descontoParciall_calculaCorreto() {
    when(pedido.getValorBruto()).thenReturn(300.0);
    when(motorDesconto.calcularDesconto(pedido)).thenReturn(0.2);
    CalculadoraDePedido calc = new CalculadoraDePedido(motorDesconto);
    assertEquals(240.0, calc.calcularValorFinal(pedido));
  }
}