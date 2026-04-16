package co.edu.poli.examen2_Moreno.servicios;

import java.util.List;

public interface CRUD<S> {

	String create(S s) throws Exception;

	<K> S readone(K id) throws Exception;
	
	List<S> readall() throws Exception;
}