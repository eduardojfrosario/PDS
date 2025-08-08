// PDS, lab03 

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JToggleButton;

public class JGalo extends JFrame implements ActionListener {
	private static final long serialVersionUID = -3780928537820218865L;
	private JPanel jPanel = null;
	private JToggleButton bt[];
	JGaloInterface jogo ; 

	public JGalo(JGaloInterface myGreatGame) {
		// título
		super("Jogo da Galinha");
		jogo = myGreatGame;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(300,300);		// tamanho da janela
        setLocation(100,100);	// posição da janela


        jPanel = new JPanel();
		jPanel.setLayout(new GridLayout(3,3));	// matriz 3x3
		bt = new JToggleButton[9];
		for (int i=0; i<9; i++) {
			bt[i] = new JToggleButton();		// cria botão
			bt[i].setFont(new Font("Tahoma", Font.BOLD, 50));	// fonte da letra
			bt[i].setForeground(Color.BLUE);					// cor   da letra
			bt[i].addActionListener(this);		// botão conecta ao listener
			jPanel.add(bt[i]);					// adiciona o botão ao painel
		}
		  
		this.setContentPane(jPanel);		// define como conteúdo principal
		setVisible(true);					// torna janela visivel
	}

	public void actionPerformed(ActionEvent e) {
		// getSource -> quem originou o evento -> clicar num dos botões
		// getClass -> retorna class -> javax.swing.JToggleButton
		// getSimpleName -> Retorna apenas o nome da classe -> JToggleButton
		if (e.getSource().getClass().getSimpleName().equals("JToggleButton")){
			((JToggleButton)e.getSource()).setText(String.valueOf(jogo.currentPlayer()));	// Mostra o símbolo do jogador atual (X ou O)
			((JToggleButton)e.getSource()).setEnabled(false);	// Desativa o botão para não ser clicado outra vez
		}
		for (int i=0; i<9; i++)
			if (e.getSource()==bt[i]) {
				jogo.play(i/3+1,i%3+1);		// Converte o índice para coordenadas
			}

		if (jogo.finished()) {
			char result = jogo.result();
			if (result == ' ')
				JOptionPane.showMessageDialog(getContentPane(), "O jogo terminou empatado!");
			else
				JOptionPane.showMessageDialog(getContentPane(), "Venceu o jogador " + result);
			System.exit(0);
		}
	}

	public static void main(String args[]) {
		new JGalo(new JGaloGame());
	}
} 
