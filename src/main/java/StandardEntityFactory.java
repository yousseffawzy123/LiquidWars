import java.awt.Color;

public class StandardEntityFactory implements EntityFactory {
    @Override
    public Particle createParticle(int x, int y, Color color) {
        return Particle.spawn(x, y, color);
    }
}