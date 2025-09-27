package controller;

import br.edu.fateczl.fila.Fila;

public class ImpressoraController {

	public ImpressoraController() {
		super();
	}
	
	public void insereDocumento(Fila fila, String documento) {
		fila.insert(documento);
	}
	
	public void imprime(Fila fila) throws Exception {
		String arquivo = "";
		int tempo = 0;
		if (fila.isEmpty()) {
			throw new Exception ("Nao ha arquivos para imprimir");
		}
		else {
			while (!fila.isEmpty()) {
				try {
					arquivo = (String) fila.remove();
					String[] vetor = arquivo.split(";");
					System.out.println("#PC: " +vetor[0]+ " - Arquivo: " +vetor[1]);
					tempo = (int) (Math.random() * (2000 - 1000 + 1)) + 1000;
					System.out.println("Imprimindo...");
					Thread.sleep(tempo);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			System.out.println("Todos os arquivos foram impressos :)");
		}
	}
	
}
