package view;

import br.edu.fateczl.fila.Fila;
import controller.ImpressoraController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		
		ImpressoraController m = new ImpressoraController();
		Fila fila = new Fila();
		int opcao = 0;
		while (opcao != 9) {
			opcao = Integer.parseInt(JOptionPane.showInputDialog("MENU PRINICPAL\n\n1 - Enviar p/impressão\n2 - Imprimir\n9 - Sair"));
			switch (opcao) {
				case 1:
					String arquivo = JOptionPane.showInputDialog("Digite o nome do arquivo que deseja enviar à impressão:\n\nFORMATO: ID_PC;Nome_Arquivo");
					validarDocumento(arquivo, fila);
					break;
				case 2:
					try {
						m.imprime(fila);
					}
					catch (Exception e) {
						e.printStackTrace();
					}
					break;
				case 9:
					JOptionPane.showMessageDialog(null, "Saindo...");
					break;
				default:
					JOptionPane.showMessageDialog(null, "Opção inválida!");
			}
		}

	}
		
	public static void validarDocumento(String arquivo, Fila fila) {
		ImpressoraController m = new ImpressoraController();
		if (arquivo.contains(";")) {
			m.insereDocumento(fila, arquivo);
		} else {
			JOptionPane.showMessageDialog(null, "O formato do arquivo não é válido!");
		}
	}

}
