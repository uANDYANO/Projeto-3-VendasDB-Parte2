/**
 * 
 */
package br.com.andyano.services;

import br.com.andyano.dao.IProdutoDAO;
import br.com.andyano.domain.Produto;
import br.com.andyano.services.generic.GenericService;

/**
 * @author anderson.salviano
 *
 */
public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

	public ProdutoService(IProdutoDAO dao) {
		super(dao);
	}

}
