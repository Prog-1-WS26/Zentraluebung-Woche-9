package WolvesAndSheep;

import de.ur.mi.oop.app.GraphicsApp;
import de.ur.mi.oop.colors.Color;
import de.ur.mi.oop.colors.Colors;
import de.ur.mi.oop.launcher.GraphicsAppLauncher;

public class WolvesAndSheep extends GraphicsApp {

	// Konstanten
	public static final int FRAME_RATE = 60;
	public static final int CANVAS_HEIGHT = 800;
	public static final int CANVAS_WIDTH = 800;
	public static final Color BACKGROUND_COLOR = Colors.WHITE;

	public static void main(String[] args) {
		GraphicsAppLauncher.launch("WolvesAndSheep");
	}

	@Override
	public void initialize() {
		setCanvasSize(CANVAS_WIDTH, CANVAS_HEIGHT);
		setFrameRate(FRAME_RATE);
	}

	@Override
	public void draw() {
		drawBackground(BACKGROUND_COLOR);

	}
}
