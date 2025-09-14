package paqueteandoride;

public class Firmware {
    private float version;

    public Firmware(float v) {
        this.version = v;
    }

    public float getVersion() {
        return version;
    }

    public Firmware setVersion(float version) {
        this.version = version;
        return this;
    }

    @Override
    public String toString() {
        return "Firmware{" +
                "version=" + version +
                '}';
    }
}
