import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.geom.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/** 
 * A panel that displays a two-dimensional animation that is drawn
 * using subroutines to implement hierarchical modeling.  There is a
 * checkbox that turns the animation on and off.
 */
public class MyAnimatedScene extends JPanel {

	public static void main(String[] args) { // This method was provided as part of the assignment
		JFrame window = new JFrame("My Animated Scene");
		window.setContentPane( new AnimatedJavaScene() ); //The name after new needs to match the file name!
		window.pack();
		window.setLocation(100,60);
		window.setResizable(false);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
	}

	//-------------------------- Create the world and implement the animation, the parameters of which were provided as part of the assignment  --------------

	private final static int WIDTH = 800;   // The preferred size for the drawing area.
	private final static int HEIGHT = 600;

	private final static double X_LEFT = -4;    // The xy limits for the coordinate system.
	private final static double X_RIGHT = 4;
	private final static double Y_BOTTOM = -3;
	private final static double Y_TOP = 3;

	private final static Color BACKGROUND = Color.BLACK; // Initial background color for drawing.

	private float pixelSize;  // The size of a pixel in drawing coordinates.

	private int frameNumber = 0;  // Current frame number, goes up by one in each frame.

	/**
	 *  Responsible for drawing the entire scene.  The display is filled with the background
	 *  color before this method is called.
	 */
	private void drawWorld(Graphics2D g2) {
            
            AffineTransform svTr = g2.getTransform();

            starSky(g2);
            moonMove(g2);
            shipFly(g2);

            g2.setTransform(svTr);

	}
	
	// This method is called before each frame is drawn.
	private void updateFrame() {
		frameNumber++;
	}
        
        private void pineTree(Graphics2D g2){ //Creates a pine tree of size 1, center (0, 0)
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            //tree trunk
            g2.setColor(new Color(128, 64, 0));
            g2.scale(0.2, 1);
            filledRect(g2);
            g2.setColor(svCl);
            g2.setTransform(svTr);
            
            //leaves
            g2.setColor(new Color(0, 128, 21));
            g2.scale(1, 0.5);
            filledTriangle(g2);
            g2.translate(0, 0.5);
            g2.scale(0.9, 1);
            filledTriangle(g2);
            g2.translate(0, 0.5);
            g2.scale(0.8, 1.1);
            filledTriangle(g2);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void flameShape(Graphics2D g2, Color flameColor){ //Creates the outline of the campfire flame and accepts a color so it can be changed across various instances
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            g2.setColor(flameColor);
            Path2D outline = new Path2D.Float();
            outline.moveTo(0, -1);
            outline.lineTo(-2, 0);
            outline.lineTo(-1.5, 0.5);
            outline.lineTo(-1.25, 1.5);
            outline.lineTo(-0.75, 1);
            outline.lineTo(0, 2.5);
            outline.lineTo(0.75, 0.5);
            outline.lineTo(1.25, 1);
            outline.lineTo(1.75, 0);
            outline.lineTo(0, -1);
            outline.closePath();
            g2.fill(outline);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void campfire(Graphics2D g2){ //uses flameShape method to create campfire with rocks
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            //campfire stones
            g2.setColor(new Color(128, 64, 0));
            g2.translate(0, -1.4);
            g2.rotate(Math.toRadians(31));
            g2.scale(0.7, 0.5);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(0.9, -0.9);
            g2.rotate(Math.toRadians(-11));
            g2.scale(0.8, 0.6);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(1.5, -0.5);
            g2.rotate(Math.toRadians(5));
            g2.scale(0.4, 0.5);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(-0.9, -1);
            g2.rotate(Math.toRadians(21));
            g2.scale(0.7, 0.6);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(-1.7, -0.55);
            g2.rotate(Math.toRadians(-77));
            g2.scale(0.5, 0.7);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            //flame shape
            g2.setColor(svCl);
            flameShape(g2, Color.RED);
            g2.setTransform(svTr);
            
            g2.translate(0, -0.23);
            g2.scale(0.75, 0.75);
            flameShape(g2, Color.ORANGE);
            g2.setTransform(svTr);
            
            g2.translate(0, -0.4);
            g2.scale(0.5, 0.5);
            flameShape(g2, Color.WHITE);
            g2.setTransform(svTr);
            g2.setColor(svCl);
        }
        
        private void moon(Graphics2D g2){ //Creates a moon of size 1 center (0, 0)
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            //basic moon shape
            g2.setColor(Color.LIGHT_GRAY);
            g2.scale(5.5, 5.5);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            //moon craters that bump out (no color change)
            g2.translate(2.6, 0);
            g2.rotate(Math.toRadians(90));
            g2.scale(1.5, 0.6);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(1.3, 2.15);
            g2.rotate(Math.toRadians(-30));
            g2.scale(1.4, 0.8);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(-2.35, 1.1);
            g2.rotate(Math.toRadians(65));
            g2.scale(1.5, 0.6);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(-1.5, -2.05);
            g2.rotate(Math.toRadians(145));
            g2.scale(1.4, 0.8);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(0.1, -2.3);
            g2.rotate(Math.toRadians(80));
            g2.scale(1.2, 1.7);
            filledCircle(g2);
            g2.setTransform(svTr);
            g2.setColor(svCl);
            
            //moon craters inside moon (different color)
            g2.setColor(Color.GRAY);
            
            g2.translate(-0.8, 1.8);
            g2.rotate(Math.toRadians(25));
            g2.scale(1.5, 1);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(-1.7, -1);
            g2.rotate(Math.toRadians(-50));
            g2.scale(1.3, 0.8);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(1.3, -0.4);
            g2.rotate(Math.toRadians(80));
            g2.scale(1.1, 1.5);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void moonObjects(Graphics2D g2){ //Populates moon with pine trees and campfire
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            //pine trees "behind" moon
            g2.translate(-2.0, 2.5);
            g2.rotate(Math.toRadians(30));
            g2.scale(1.5, 1.5);
            pineTree(g2);
            g2.setTransform(svTr);
            
            g2.translate(1.8, 2.5);
            g2.rotate(Math.toRadians(-25));
            g2.scale(1.5, 1.5);
            pineTree(g2);
            g2.setTransform(svTr);
            
            g2.translate(-1.4, -2.8);
            g2.rotate(Math.toRadians(145));
            g2.scale(1.5, 1.5);
            pineTree(g2);
            g2.setTransform(svTr);
            
            //moon shape
            g2.rotate(Math.toRadians(-100));
            moon(g2);
            g2.setTransform(svTr);
            
            //campfire on top of moon
            g2.translate(0, 2.55);
            g2.scale(0.4, 0.4);
            campfire(g2);
            g2.setTransform(svTr);
            g2.setColor(svCl);
            
            //pine trees "in front of" moon
            g2.translate(2.9, 0.5);
            g2.rotate(Math.toRadians(-80));
            g2.scale(0.9, 0.9);
            pineTree(g2);
            g2.setTransform(svTr);
            
            g2.translate(1.4, -2.6);
            g2.rotate(Math.toRadians(-155));
            g2.scale(0.9, 0.9);
            pineTree(g2);
            g2.setTransform(svTr);
            
            g2.translate(-2.9, -0.7);
            g2.rotate(Math.toRadians(100));
            g2.scale(0.9, 0.9);
            pineTree(g2);
            g2.setTransform(svTr);
            g2.setColor(svCl);
        }
        
        private void moonMove(Graphics2D g2){ //Move the moon half out of the boundry and rotates it slowly
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            g2.translate(0, -4);
            g2.rotate(-frameNumber * 0.003);
            moonObjects(g2);
            g2.setTransform(svTr);
            g2.setColor(svCl);
        }
        
        private void star(Graphics2D g2, double sclFactor){ //Creates a star shape and uses a passed in scaling factor so different sized stars can be created easily
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            //scale star consistantly by value passed in
            g2.scale(sclFactor, sclFactor);
            
            g2.setColor(Color.WHITE);
            Path2D outline = new Path2D.Float();
            outline.moveTo(0, -1.5);
            outline.lineTo(-0.5, -0.5);
            outline.lineTo(-1.5, 0);
            outline.lineTo(-0.5, 0.5);
            outline.lineTo(0, 1.5);
            outline.lineTo(0.5, 0.5);
            outline.lineTo(1.5, 0);
            outline.lineTo(0.5, -0.5);
            outline.lineTo(0, -1.5);
            outline.closePath();
            g2.fill(outline);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void starSkyBase(Graphics2D g2){ //Creates a basic collection of stars of various sizes to be copied and pasted around the sky
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            g2.translate(-3.8, -2);
            g2.rotate(Math.toRadians(30));
            star(g2, 0.1);
            g2.setTransform(svTr);
            
            g2.translate(-3.2, -1);
            g2.rotate(Math.toRadians(70));
            star(g2, 0.05);
            g2.setTransform(svTr);
            
            g2.translate(-3.6, 0.8);
            star(g2, 0.07);
            g2.setTransform(svTr);
            
            g2.translate(-2.85, 0);
            g2.rotate(Math.toRadians(-80));
            star(g2, 0.1);
            g2.setTransform(svTr);
            
            g2.translate(-3.1, -2.1);
            g2.rotate(Math.toRadians(45));
            star(g2, 0.04);
            g2.setTransform(svTr);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void starSky(Graphics2D g2){ //Create multiple copies of the starSkyBase across the background to populate sky
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(1, 0.5);
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(1, 2);
            g2.rotate(Math.toRadians(90));
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(2, 2);
            g2.rotate(Math.toRadians(-30));
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(0, 4);
            g2.rotate(Math.toRadians(90));
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(0.5, 3);
            g2.rotate(Math.toRadians(-50));
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(3, 3);
            g2.rotate(Math.toRadians(90));
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(4, 5);
            g2.rotate(Math.toRadians(40));
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.translate(-2, 4);
            g2.rotate(Math.toRadians(130));
            starSkyBase(g2);
            g2.setTransform(svTr);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void shipFlame(Graphics2D g2, Color fireColor){ //Same as flameShape, create a different looking flame with a color that can be changed
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            g2.setColor(fireColor);
            
            Path2D fire = new Path2D.Float();
            fire.moveTo(0, 2);
            fire.lineTo(-1, 1.5);
            fire.lineTo(-1.5, 1);
            fire.lineTo(-1.375, .5);
            fire.lineTo(-.75, -.5);
            fire.lineTo(-.5, -1);
            fire.lineTo(-.25, -1.5);
            fire.lineTo(0, -2);
            fire.lineTo(.5, -1.5);
            fire.lineTo(.75, -1);
            fire.lineTo(1, 0);
            fire.lineTo(1.25, 1);
            fire.lineTo(1, 1.5);
            fire.lineTo(0, 2);
            fire.closePath();
            g2.fill(fire);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void shipThruster(Graphics2D g2){ //Create the fire coming out of the ship using shipFlame and the thruster
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            shipFlame(g2, Color.RED);
            g2.setTransform(svTr);
            
            g2.translate(0, 0.47);
            g2.scale(0.75, 0.75);
            shipFlame(g2, Color.ORANGE);
            g2.setTransform(svTr);
            
            g2.translate(0, 0.8);
            g2.scale(0.5, 0.5);
            shipFlame(g2, Color.WHITE);
            g2.setTransform(svTr);
            g2.setColor(svCl);
        }
        
        private void spaceship(Graphics2D g2){ //Create the shape of the ship
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            //ship shape
            g2.setColor(new Color(201, 201, 201)); //silver
            Path2D outline = new Path2D.Float();
            outline.moveTo(0, -2.5);
            outline.lineTo(-2.5, -2.5);
            outline.lineTo(-2.25, -2);
            outline.lineTo(-2, 0.5);
            outline.lineTo(-1.75, 1);
            outline.lineTo(-1.25, 1.5);
            outline.lineTo(-0.5, 1.75);
            outline.lineTo(0.5, 1.75);
            outline.lineTo(1.25, 1.5);
            outline.lineTo(1.75, 1);
            outline.lineTo(2, 0.5);
            outline.lineTo(2.25, -2);
            outline.lineTo(2.5, -2.5);
            outline.lineTo(0, -2.5);
            outline.closePath();
            g2.fill(outline);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
            
            g2.setColor(Color.GRAY);
            Path2D thruster = new Path2D.Float();
            thruster.moveTo(0, -3);
            thruster.lineTo(-0.75, -3);
            thruster.lineTo(-0.5, -2.5);
            thruster.lineTo(0.5, -2.5);
            thruster.lineTo(0.75, -3);
            thruster.lineTo(0, -3);
            g2.fill(thruster);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
            
            //window and other gold details
            g2.setColor(new Color(255, 179, 25)); //gold
            Path2D window = new Path2D.Float();
            window.moveTo(0, -0.25);
            window.lineTo(-0.5, -0.25);
            window.lineTo(-1, -0.125);
            window.lineTo(-1.5, 0);
            window.lineTo(-2, 0.25);
            window.lineTo(-2, 0.5);
            window.lineTo(-1.75, 1);
            window.lineTo(-1.25, 1.5);
            window.lineTo(-0.5, 1.75);
            window.lineTo(0.5, 1.75);
            window.lineTo(1.25, 1.5);
            window.lineTo(1.75, 1);
            window.lineTo(2, 0.5);
            window.lineTo(2, 0.25);
            window.lineTo(1.5, 0);
            window.lineTo(1, -0.125);
            window.lineTo(0.5, -0.25);
            window.lineTo(0, -0.25);
            g2.fill(window);
            
            g2.setTransform(svTr);
            
            g2.translate(0, -1.25);
            g2.scale(0.5, 1);
            filledCircle(g2); //same gold color
            g2.setTransform(svTr);
            
            g2.translate(1.5, -1);
            g2.scale(0.5, 1);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.translate(-1.5, -1);
            g2.scale(0.5, 1);
            filledCircle(g2);
            g2.setTransform(svTr);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void spaceshipFull(Graphics2D g2){ //Add the fire to the thruster and move the ship to the proper place
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            g2.translate(0, 1.1);
            g2.scale(0.25, 0.25);
            spaceship(g2);
            g2.setTransform(svTr);
            g2.setColor(svCl);
            
            g2.translate(0, 0.03);
            g2.scale(0.15, 0.15);
            shipThruster(g2);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }
        
        private void shipFly(Graphics2D g2){ //animate the ship moving up and down ('taking off and landing') on loop
            AffineTransform svTr = g2.getTransform();
            Color svCl = g2.getColor();
            
            float frameLoop = frameNumber % 400;
            boolean up = true;
            
            //Move up out of bounds
            if(up == true){
                g2.translate(0, (2.9*(frameLoop) / 150));
                if(frameLoop >= 199){
                    up = false;
                }
            }
            
            //Move back down to start if ship has moved out of bounds
            if(up == false){
                g2.translate(0, 5+(-6.35*(frameLoop) / 200));
                if(frameLoop >= 399){
                    up = true;
                }
            }
            
            spaceshipFull(g2);
            
            g2.setColor(svCl);
            g2.setTransform(svTr);
        }

	//------------------- Some methods for drawing basic shapes, provided as part of the assignment. ----------------
	private static void filledRect(Graphics2D g2) { // Fills a square, size = 1, center = (0,0)
		g2.fill(new Rectangle2D.Double(-0.5,-0.5,1,1));
	}

	private static void filledCircle(Graphics2D g2) { // Fills a circle, diameter = 1, center = (0,0)
		g2.fill(new Ellipse2D.Double(-0.5,-0.5,1,1));
	}
	
	private static void filledTriangle(Graphics2D g2) { // width = 1, height = 1, center of base is at (0,0);
		Path2D path = new Path2D.Double();  
		path.moveTo(-0.5,0);
		path.lineTo(0.5,0);
		path.lineTo(0,1);
		path.closePath();
		g2.fill(path);
	}

	//--------------------------------- Implementation ------------------------------------
  // ----- All of the code below, to the end of the file, was provided as part of the assignment -----

	private JPanel display;  // The JPanel in which the scene is drawn.

	/**
	 * Constructor creates the scene graph data structure that represents the
	 * scene that is to be drawn in this panel, by calling createWorld().
	 * It also sets the preferred size of the panel to the constants WIDTH and HEIGHT.
	 * And it creates a timer to drive the animation.
	 */
	public MyAnimatedScene() {
		display = new JPanel() {
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2 = (Graphics2D)g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				applyLimits(g2, X_LEFT, X_RIGHT, Y_TOP, Y_BOTTOM, false);
				g2.setStroke( new BasicStroke(pixelSize) ); // set default line width to one pixel.
				drawWorld(g2);  // draw the world
			}
		};
		display.setPreferredSize( new Dimension(WIDTH,HEIGHT));
		display.setBackground( BACKGROUND );
		final Timer timer = new Timer(17,new ActionListener() { // about 60 frames per second
			public void actionPerformed(ActionEvent evt) {
				updateFrame();
				repaint();
			}
		});
		final JCheckBox animationCheck = new JCheckBox("Run Animation");
		animationCheck.addActionListener( new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				if (animationCheck.isSelected()) {
					if ( ! timer.isRunning() )
						timer.start();
				}
				else {
					if ( timer.isRunning() )
						timer.stop();
				}
			}
		});
		JPanel top = new JPanel();
		top.add(animationCheck);
		setLayout(new BorderLayout(5,5));
		setBackground(Color.DARK_GRAY);
		setBorder( BorderFactory.createLineBorder(Color.DARK_GRAY,4) );
		add(top,BorderLayout.NORTH);
		add(display,BorderLayout.CENTER);
	}

	/**
	 * Applies a coordinate transform to a Graphics2D graphics context.  The upper left corner of 
	 * the viewport where the graphics context draws is assumed to be (0,0).  The coordinate
	 * transform will make a requested rectangle visible in the drawing area.  The requested
	 * limits might be adjusted to preserve the aspect ratio.  (This method sets the global variable 
	 * pixelSize to be equal to the size of one pixel in the transformed coordinate system.)
	 * @param g2 The drawing context whose transform will be set.
	 * @param xleft requested x-value at left of drawing area.
	 * @param xright requested x-value at right of drawing area.
	 * @param ytop requested y-value at top of drawing area.
	 * @param ybottom requested y-value at bottom of drawing area; can be less than ytop, which will
	 *     reverse the orientation of the y-axis to make the positive direction point upwards.
	 * @param preserveAspect if preserveAspect is false, then the requested rectangle will exactly fill
	 * the viewport; if it is true, then the limits will be expanded in one direction, horizontally or
	 * vertically, to make the aspect ratio of the displayed rectangle match the aspect ratio of the
	 * viewport.  Note that when preserveAspect is false, the units of measure in the horizontal and
	 * vertical directions will be different.
	 */
	private void applyLimits(Graphics2D g2, double xleft, double xright, 
			double ytop, double ybottom, boolean preserveAspect) {
		int width = display.getWidth();   // The width of the drawing area, in pixels.
		int height = display.getHeight(); // The height of the drawing area, in pixels.
		if (preserveAspect) {
			// Adjust the limits to match the aspect ratio of the drawing area.
			double displayAspect = Math.abs((double)height / width);
			double requestedAspect = Math.abs(( ybottom-ytop ) / ( xright-xleft ));
			if (displayAspect > requestedAspect) {
				double excess = (ybottom-ytop) * (displayAspect/requestedAspect - 1);
				ybottom += excess/2;
				ytop -= excess/2;
			}
			else if (displayAspect < requestedAspect) {
				double excess = (xright-xleft) * (requestedAspect/displayAspect - 1);
				xright += excess/2;
				xleft -= excess/2;
			}
		}
		double pixelWidth = Math.abs(( xright - xleft ) / width);
		double pixelHeight = Math.abs(( ybottom - ytop ) / height);
		pixelSize = (float)Math.min(pixelWidth,pixelHeight);
		g2.scale( width / (xright-xleft), height / (ybottom-ytop) );
		g2.translate( -xleft, -ytop );
	}

}
