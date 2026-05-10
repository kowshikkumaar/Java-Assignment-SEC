import java.awt.*; 
import java.awt.event.*; 
public class DrawingApplication extends Frame implements ActionListener, MouseListener { 
String shape = ""; 
Button circleBtn; 
Button rectBtn; 
int x = 100; 
int y = 100; 
public DrawingApplication() 
{ 
setTitle("Drawing Application"); 
setSize(500, 500); 
setLayout(new FlowLayout()); 
circleBtn = new Button("Draw Circle"); 
rectBtn = new Button("Draw Rectangle"); 
add(circleBtn); 
add(rectBtn); 
circleBtn.addActionListener(this); 
rectBtn.addActionListener(this); 
addMouseListener(this);
setVisible(true); 
addWindowListener(new WindowAdapter() {
public void windowClosing(WindowEvent e) { 
dispose(); 
} 
}); 
} 
public void actionPerformed(ActionEvent e) { 
if(e.getSource() == circleBtn) 
{ 
shape = "Circle"; 
} 
else if(e.getSource() == rectBtn) 
{ 
shape = "Rectangle"; 
} 
repaint(); 
} 
public void paint(Graphics g) 
{ 
g.setFont(new Font("Arial", 
Font.BOLD, 
20)); 
g.drawString("Simple Drawing Application", 100, 
80); 
if(shape.equals("Circle")) 
{ 
g.setColor(Color.BLUE); 
g.fillOval(x, y, 100, 100); 
} 
else if(shape.equals("Rectangle")) 
{ 
g.setColor(Color.RED); 
g.fillRect(x, y, 150, 100);
} 
} 
public void mouseClicked(MouseEvent e) { 
x = e.getX(); 
y = e.getY(); 
repaint(); 
} 
public void mousePressed(MouseEvent e){} public void mouseReleased(MouseEvent e){} public void mouseEntered(MouseEvent e){} public void mouseExited(MouseEvent e){} 
public static void main(String args[]) { 
new DrawingApplication(); 
} 
} 
