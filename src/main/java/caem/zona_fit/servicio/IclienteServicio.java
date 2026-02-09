package caem.zona_fit.servicio;

import caem.zona_fit.modelo.Cliente;

import java.util.List;

public interface IclienteServicio {
     List<Cliente>listaraClientes();
     Cliente buscarClientePorId(Integer id);
     void guardarCliente(Cliente cliente);
     void modificarCliente(Cliente cliente);
     void eliminarCliente(Cliente cliente);


}
