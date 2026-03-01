import javax.sound.sampled.*;
import java.net.URL;

public class Sound {
  private Clip clip;

  public Sound(String resourcePath) {
    try {
      URL url = getClass().getClassLoader().getResource(resourcePath);
      if (url == null) throw new IllegalArgumentException("Missing: " + resourcePath);

      AudioInputStream ais = AudioSystem.getAudioInputStream(url);
      clip = AudioSystem.getClip();
      clip.open(ais);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void play() {
    if (clip == null) return;
    if (clip.isRunning()) clip.stop();
    clip.setFramePosition(0);
    clip.start();
  }

  public void loop() {
    if (clip == null) return;
    clip.loop(Clip.LOOP_CONTINUOUSLY);
  }

  public void stop() {
    if (clip == null) return;
    clip.stop();
  }

  public void setVolume(float volume0to1) {
    if (clip == null) return;
    FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
    float min = gain.getMinimum();
    float max = gain.getMaximum();
    gain.setValue(min + (max - min) * volume0to1);
  }
}
