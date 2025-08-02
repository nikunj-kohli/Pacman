import javax.swing.JFrame;

public class App{
    public static void main(String[] args) throws Exception{
        int rowcount = 21;
        int columncount = 19;
        int tile = 32;
        int boardwidth = columncount*tile;
        int boardheight = rowcount*tile;

        JFrame frame = new JFrame("Pacman");
        // frame.setVisible(true);
        frame.setSize(boardwidth, boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Pacman pacmanGame = new Pacman();
        frame.add(pacmanGame);
        frame.pack();
        pacmanGame.requestFocus();
        frame.setVisible(true);
    }
}
