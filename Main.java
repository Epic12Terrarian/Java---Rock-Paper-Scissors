import javax.swing.JOptionPane;
class Main {
  public static void main(String[] args) {
    String[] optionsToChoose =  {"Rock", "Paper", "Scissors"};
    String choice = (String) JOptionPane.showInputDialog(
        null,
        "Pick a option",
        "Rock Paper Scissors",
        JOptionPane.QUESTION_MESSAGE,
        null,
        optionsToChoose, //This creates the dropdown
        optionsToChoose[0]);
    int RNG = (1 + (int)(Math.random() * 3));
    if (RNG == 1) {
      JOptionPane.showMessageDialog(null, "")
    }
    if (RNG == 2) {
      
    }
    if (RNG == 3) {
      
    }
  }
}