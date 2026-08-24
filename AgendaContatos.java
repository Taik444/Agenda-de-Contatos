package projeto2;

import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class AgendaContatos {

    public static void main(String[] args) {
        JFrame janela = new JFrame("LISTA DE CONTATOS");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setBounds(0, 0, 400, 600);
        janela.getContentPane().setBackground(new Color(135, 206, 250)); 

        GridBagLayout gb1 = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        janela.getContentPane().setLayout(gb1);

        // Espaçamento padrão entre os componentes
        gbc.insets = new Insets(8, 8, 8, 8);

        // Label
        JLabel adicionarContato = new JLabel("ADICIONAR CONTATO");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4; // ocupa a largura das 4 colunas dos botões
        gbc.fill = GridBagConstraints.NONE;
        janela.add(adicionarContato, gbc);

        // Campo de texto
        JTextField t1 = new JTextField(15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 4; // ocupa a mesma largura
        gbc.fill = GridBagConstraints.HORIZONTAL;
        janela.add(t1, gbc);

        // Reseta gridwidth pros botões, que ficam um em cada coluna
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;

        JButton adicionar = new JButton("Adicionar");
        gbc.gridx = 0;
        gbc.gridy = 2;
        janela.add(adicionar, gbc);

        JButton remover = new JButton("Remover");
        gbc.gridx = 1;
        gbc.gridy = 2;
        janela.add(remover, gbc);

        JButton listar = new JButton("Listar");
        gbc.gridx = 2;
        gbc.gridy = 2;
        janela.add(listar, gbc);

        JButton buscar = new JButton("Buscar");
        gbc.gridx = 3;
        gbc.gridy = 2;
        janela.add(buscar, gbc);
        
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        JList<String> listaContatos = new JList<>(modeloLista);
        JScrollPane scroll = new JScrollPane(listaContatos);
        listaContatos.setBackground(new Color(173, 216, 230));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 4;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        janela.add(scroll, gbc);
        
        
        adicionar.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e) {
     		String nome = t1.getText().trim();
     		if(!nome.isEmpty()) {
     			modeloLista.addElement(nome);
     			t1.setText(" ");
     		}else {
     			JOptionPane.showMessageDialog(janela, "Digite um nome antes de adicionar.");
     		}
        	}
        });
        
        remover.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int indiceSelecionado = listaContatos.getSelectedIndex();
                
                if (modeloLista.isEmpty()) {
                    JOptionPane.showMessageDialog(janela, "Não há nenhum contato para ser removido.");
                } 
                else if (indiceSelecionado == -1) {
                    JOptionPane.showMessageDialog(janela, "Selecione um contato na lista para remover.");
                } 
                else {
                    modeloLista.remove(indiceSelecionado);
                }
            }
        });
         
        listar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (modeloLista.isEmpty()) {
                    JOptionPane.showMessageDialog(janela, "A agenda está vazia!");
                } else {
                    JOptionPane.showMessageDialog(janela, "Total de contatos cadastrados: " + modeloLista.getSize());
                }
            }
        });

        // --- AÇÃO DO BOTÃO BUSCAR (Com if, else if, else) ---
        buscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String termo = t1.getText().trim();

                if (termo.isEmpty()) {
                    JOptionPane.showMessageDialog(janela, "Digite algo no campo de texto para buscar.");
                } else if (modeloLista.isEmpty()) {
                    JOptionPane.showMessageDialog(janela, "A lista está vazia, não há o que buscar.");
                } else {
                    // Percorre a lista procurando o contato
                    boolean encontrado = false;
                    for (int i = 0; i < modeloLista.getSize(); i++) {
                        if (modeloLista.getElementAt(i).equalsIgnoreCase(termo)) {
                            encontrado = true;
                            break;
                        }
                    }

                    if (encontrado) {
                        JOptionPane.showMessageDialog(janela, "Contato '" + termo + "' encontrado na agenda!");
                    } else {
                        JOptionPane.showMessageDialog(janela, "Contato não encontrado.");
                    }
                }
            }
        });

        janela.setLocationRelativeTo(null);
        
        
        janela.setVisible(true);
    }
}