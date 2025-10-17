/**
 * 
 */
package br.com.andyano.services;

import br.com.andyano.domain.Cliente;
import br.com.andyano.exceptions.DAOException;
import br.com.andyano.exceptions.TipoChaveNaoEncontradaException;
import br.com.andyano.services.generic.IGenericService;

/**
 * @author anderson.salviano
 *
 */
public interface IClienteService extends IGenericService<Cliente, Long> {

//	Boolean cadastrar(Cliente cliente) throws TipoChaveNaoEncontradaException;
//
	Cliente buscarPorCPF(Long cpf) throws DAOException;
//
//	void excluir(Long cpf);
//
//	void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;

}
