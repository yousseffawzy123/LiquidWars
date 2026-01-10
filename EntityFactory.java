import java.awt.Color;

public interface EntityFactory {
    Particle createParticle(int x, int y, Color color);
}