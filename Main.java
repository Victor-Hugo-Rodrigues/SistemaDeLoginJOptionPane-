import javax.swing.JOptionPane;

public class Main
{
	public static void main(String[] args) {
		String login= JOptionPane.showInputDialog("Digite seu e-mail:");
		String senha = JOptionPane.showInputDialog("Digite a sua senha");

		if(login.equals("admin") && senha.equals("1313")) {
			JOptionPane.showMessageDialog(null, "Login realizado com sucesso");
		} else{
			JOptionPane.showConfirmDialog(null, "E-mail ou senha invalidos." ) ;
		}
	}
}