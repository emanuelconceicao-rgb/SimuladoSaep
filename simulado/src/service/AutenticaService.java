package service;
import java.util.List;

import model.Usuario;

public class AutenticaService {
	
	public Usuario login(
			String login,
			String senha,
			List<Usuario>usuarios) {
		for (Usuario usuario:usuarios) {
			if(usuario.getLogin().equals(login) && usuario.getSenha().equals(senha)){
				return usuario;
			}
		}
		return null;
	}
}
