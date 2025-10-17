/**
 * 
 */
package br.com.andyano.services;

import br.com.andyano.dao.IClienteDAO;
import br.com.andyano.domain.Cliente;
import br.com.andyano.exceptions.DAOException;
import br.com.andyano.exceptions.MaisDeUmRegistroException;
import br.com.andyano.exceptions.TableException;
import br.com.andyano.exceptions.TipoChaveNaoEncontradaException;
import br.com.andyano.services.generic.GenericService;

/**
 * @author anderson.salviano
 *
 */
public class ClienteService extends GenericService<Cliente, Long> implements IClienteService {
	
	//private IClienteDAO clienteDAO;
	
	public ClienteService(IClienteDAO clienteDAO) {
		super(clienteDAO);
		//this.clienteDAO = clienteDAO;
	}

//	@Override
//	public Boolean salvar(Cliente cliente) throws TipoChaveNaoEncontradaException {
//		return clienteDAO.cadastrar(cliente);
//	}

	@Override
	public Cliente buscarPorCPF(Long cpf) throws DAOException {
		try {
			return this.dao.consultar(cpf);
		} catch (MaisDeUmRegistroException | TableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

//	@Override
//	public void excluir(Long cpf) {
//		clienteDAO.excluir(cpf);
//	}
//
//	@Override
//	public void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException{
//		clienteDAO.alterar(cliente);
//	}

}
