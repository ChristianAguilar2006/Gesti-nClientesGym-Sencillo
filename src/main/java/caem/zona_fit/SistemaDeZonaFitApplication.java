package caem.zona_fit;

import caem.zona_fit.modelo.Cliente;
import caem.zona_fit.servicio.ClienteServicio;
import caem.zona_fit.servicio.IclienteServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;


@SpringBootApplication
public class SistemaDeZonaFitApplication implements CommandLineRunner {

    @Autowired
    private IclienteServicio iclienteServicio;

    private static final Logger logger = LoggerFactory.getLogger
            (SistemaDeZonaFitApplication.class);
    private Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        logger.info("INICIANDO");

        SpringApplication.run(SistemaDeZonaFitApplication.class, args);


        logger.info("FINALIZANDO");

    }

    @Override
    public void run(String... args) throws Exception {

        boolean seguir = true;

        while (seguir) {

            System.out.println();
            logger.info("=====================================");
            logger.info("      SISTEMA ZONA FIT GYM");
            logger.info("=====================================");


            var opcion = menu();
            scanner.nextLine();
            switch (opcion) {

                case 1 -> {
                    var clientes = iclienteServicio.listaraClientes();
                    clientes.forEach(cliente -> {
                        System.out.println("\n" + cliente.toString());
                    });
                }
                case 2 -> {
                    Cliente cliente = buscarCliente();
                    String message = (cliente != null ? "\nENCONTRADO" : "\nNO ENCONTRADO");
                    logger.info(message);
                    logger.info("\n CLIENTE " + cliente);
                }
                case 3 -> {
                    guardarCliente();
                }
                case 4 -> {
                    modificarCliente();
                }
                case 5 -> {
					eliminarCliente();
                }
				case  6->{
					seguir=false;
				}
            }
        }

    }

    public int menu() {
        int opc;
        logger.info("\n1) LISTAR CLIENTES");
        logger.info("\n2) BUSCAR CLIENTE");
        logger.info("\n3) GUARDAR CLIENTE");
        logger.info("\n4) MODIFIFICAR CLIENTE");
        logger.info("\n5) ELIMINAR CLIENTE");
        logger.info("\n6) SALIR");
        return opc = scanner.nextInt();
    }

    public Cliente buscarCliente() {
        logger.info("INGRESE EL ID ");
        var Id = scanner.nextInt();
        scanner.nextLine();
        Cliente cliente = iclienteServicio.buscarClientePorId(Id);

        return cliente;
    }

    public void guardarCliente() {
        logger.info("INGRESE EL NOMBRE");
        var nombre = scanner.nextLine();
        logger.info("INGRESE EL APELLIDO");
        var apellido = scanner.nextLine();
        logger.info("INGRESE LA MEMEBRESIA");
        Integer membresia = scanner.nextInt();
        Cliente cliente = new Cliente(nombre, apellido, membresia);
        iclienteServicio.guardarCliente(cliente);
    }

    public void eliminarCliente() {
        logger.info("INGRESE EL (ID) DEL CLIENTE");
        Integer Id = scanner.nextInt();
        Cliente cliente = new Cliente(Id);
        iclienteServicio.eliminarCliente(cliente);
        var clientes = iclienteServicio.listaraClientes();
        clientes.forEach(cliente2 -> {
            System.out.println("\n" + cliente2.toString());
        });

    }

	public void modificarCliente(){


        Cliente cliente=buscarCliente();
        if (cliente==null){
            logger.info("NO ENCONTRADO");
            return;
        }
        logger.info("\nENCONTRADO");
		logger.info("\nINGRESE EL NUEVO NOMBRE");
        var nombre=scanner.nextLine();
        logger.info("\nINGRESE EL APELLIDO");
        var apellido=scanner.nextLine();
        logger.info("\nINGRESE LA MEMBRESIA");
        Integer memebresia=scanner.nextInt();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setMembresia(memebresia);
    iclienteServicio.modificarCliente(cliente);
	}
}
