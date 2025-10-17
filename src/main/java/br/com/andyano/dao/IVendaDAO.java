/**
 * 
 */
package br.com.andyano.dao;

import br.com.andyano.dao.generic.IGenericDAO;
import br.com.andyano.domain.Venda;
import br.com.andyano.exceptions.DAOException;
import br.com.andyano.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author anderson.salviano
 *
 */
public interface IVendaDAO extends IGenericDAO<Venda, String> {

	public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
	
	public void cancelarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
}
