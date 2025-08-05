import javax.swing.*;
import java.awt.*;

public class interfaceGrafica {

    public static void main(String[] args){

        JFrame frame = new JFrame("Janela Sonora"); 
        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setBackground(Color.decode("#FFDDEE")); // rosa bebe

        JButton button1 = new JButton("Mensagem 1");
        button1.setBackground(Color.decode("#FF69B4")); // rosa hot pink
        button1.setForeground(Color.WHITE);
        button1.addActionListener(e -> {
            ImageIcon img = new ImageIcon("golden.jpg");
            Image image = img.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            ImageIcon imgRedimensionada = new ImageIcon(image);
            JOptionPane.showMessageDialog(null, 
                "Brilha mais que o sol, nao ha tempo que volte, amor...\nCharlie Brown Jr.\nReflexao: Que hoje voce brilhe como o sol, mesmo nos dias nublados.",
                "Imagem", 
                JOptionPane.PLAIN_MESSAGE, 
                imgRedimensionada);
        });

        JButton button2 = new JButton("Mensagem 2");
        button2.setBackground(Color.decode("#EC407A")); /// rosa fucsia
        button2.setForeground(Color.WHITE);
        button2.addActionListener(e -> {
            ImageIcon img2 = new ImageIcon("gato.jpg"); 
            Image image2 = img2.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            ImageIcon imgRedimensionada2 = new ImageIcon(image2);
            JOptionPane.showMessageDialog(null,
                "Liberdade eh pouco. O que eu desejo ainda nao tem nome...\nGal Costa (Cazuza).\nReflexao: Busque o que te move alem do obvio. A vida eh mais do que se contentar.",
                "Imagem",
                JOptionPane.PLAIN_MESSAGE,
                imgRedimensionada2);
        });

        JButton button3 = new JButton("Mensagem 3");
        button3.setBackground(Color.decode("#FF91A4")); // rosa salmão
        button3.setForeground(Color.WHITE);
        button3.addActionListener(e -> 
            JOptionPane.showMessageDialog(frame,
                "Todo dia ela faz tudo sempre igual...\nChico Buarque.\nReflexao: Mesmo na rotina, cabe um novo comeco. Basta um passo diferente.",
                "Terceira mensagem", JOptionPane.INFORMATION_MESSAGE));

        JButton button4 = new JButton("Mensagem 4");
        button4.setBackground(Color.decode("#FF6EC7")); // rosa neon
        button4.setForeground(Color.WHITE);
        button4.addActionListener(e -> 
            JOptionPane.showMessageDialog(frame,
                "...tenho sangrado demais, tenho chorado pra cachorro...\nHoje eu acordei com a certeza de que so vou colher o que eu plantar.\nBelchior.\nReflexao: Chega uma hora em que a vida vira, mas so pra quem insiste em plantar, mesmo na tempestade. A colheita vem.",
                "Quarta mensagem", JOptionPane.INFORMATION_MESSAGE));

        JButton button5 = new JButton("Mensagem 5");
        button5.setBackground(Color.decode("#E0218A"));  // rosa barbie
        button5.setForeground(Color.WHITE);
        button5.addActionListener(e -> 
            JOptionPane.showMessageDialog(frame,
                "Somos tao jovens... e o tempo nao para.\nLegiao Urbana. \nReflexao: O tempo passa, mas viver de verdade eh estar inteiro no agora. Nada eh tempo perdido quando se esta presente.",
                "Quinta mensagem", JOptionPane.INFORMATION_MESSAGE));

        JButton button6 = new JButton("Mensagem 6");
        button6.setBackground(Color.decode("#F2A6B3")); // rosa ballet
        button6.setForeground(Color.WHITE);
        button6.addActionListener(e -> 
            JOptionPane.showMessageDialog(frame,
                "Quero que se cure dessa pessoa que te aconselha, Ha um desencontro, veja por esse ponto, ha tantas pessoas especiais.\nVanessa da Mata.\nReflexao: Nem todo conselho eh para o seu bem. Escolha ouvir quem te reconecta, nao quem te confunde..",
                "Sexta mensagem", JOptionPane.INFORMATION_MESSAGE));

        JButton button7 = new JButton("Mensagem 7");
        button7.setBackground(Color.decode("#FF6FFF")); // rosa shock
        button7.setForeground(Color.WHITE);
        button7.addActionListener(e -> {
            ImageIcon img7 = new ImageIcon("macaco.jpg"); 
            Image image7 = img7.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            ImageIcon imgRedimensionada7 = new ImageIcon(image7);

            JOptionPane.showMessageDialog(null,
                "Comece o dia com curiosidade e um olhar atento.\nAssim voce vai descobrir coisas incriveis no seu caminho!",
                "Imagem",
                JOptionPane.PLAIN_MESSAGE,
                imgRedimensionada7);
        });

        JButton button8 = new JButton("Mensagem 8");
        button8.setBackground(Color.decode("#FF7F9F")); // rosa shock
        button8.setForeground(Color.WHITE);
        button8.addActionListener(e -> {
            ImageIcon img8 = new ImageIcon("chorao.jpg"); 
            Image image8 = img8.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            ImageIcon imgRedimensionada8 = new ImageIcon(image8);

            JOptionPane.showMessageDialog(null,
                "...Eu nao preciso de promessas e acho que voce tambem\n nao tento ser perfeito e acho que voce tambem...\nCharlie Brown Jr\nReflexao:\n" + //
                                        "Muitas vezes, buscamos nos relacionar atraves de promessas grandiosas e perfeicoes inalcancaveis.\nMas a verdadeira conexao acontece quando deixamos de lado as expectativas irreais e abracamos a autenticidade.",
                "Imagem",
                JOptionPane.PLAIN_MESSAGE,
                imgRedimensionada8);
        });

        painel.add(button1);
        painel.add(button2);
        painel.add(button3);
        painel.add(button4);
        painel.add(button5);
        painel.add(button6);
        painel.add(button7);
        painel.add(button8);

        frame.add(painel);
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }
}

