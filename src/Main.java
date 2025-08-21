import br.com.dio.desafio.dominio.ClientePf;

public class Main {
    public static void main(String[] args) {


        ClientePf cliente1 = new ClientePf();
        cliente1.setCpf("48177720847");
        cliente1.setAge(18);
        cliente1.setIncome(4000.0);
        cliente1.setName("Lucas Amaral");
        System.out.println("Parabens " + cliente1.getName() + " por se cadastrar." );
        cliente1.regraNegocio();

        ClientePf cliente2 = new ClientePf();
        cliente2.setCpf("48188820847");
        cliente2.setAge(18);
        cliente2.setIncome(2000.0);
        cliente2.setName("João");
        System.out.println("Parabens " + cliente2.getName() + " por se cadastrar." );
        cliente2.regraNegocio();






    }

}
