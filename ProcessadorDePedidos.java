public class ProcessadorDePedidos implements Runnable {

    private Pedido pedido;

    public ProcessadorDePedidos(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void run() {
        System.out.println("Iniciando processamento do pedido...");
        try {
            Thread.sleep(1000);
            System.out.println("Processando item 1...");
            Thread.sleep(1000);
            System.out.println("Processando item 2...");
            Thread.sleep(1000);
            System.out.println("Pedido concluído!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
