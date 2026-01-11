import java.awt.Color;
import java.awt.Point;
import java.util.List;

public interface IGameModel {
    int getWidth();
    int getHeight();
    boolean isObstacle(int x, int y);
    List<Particle> getParticles();
    Point getTargetGreen();
    Point getTargetBlue();
    void updateParticles();
    void updateAllGradients();
    void moveBlueAI();
    void moveTarget(int x, int y);
    Particle getParticle(int x, int y);
    void moveParticleOnGrid(Particle p, int oldX, int oldY, int newX, int newY);
    int getDistance(int x, int y, Color teamColor);
    void moveBlue(int x, int y);
}