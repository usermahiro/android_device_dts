package android.media.audiofx;

import java.util.UUID;

public class AudioEffect {
    public static final int SUCCESS = 0;
    public static final int ERROR = -1;
    public static final int ALREADY_EXISTS = -2;
    public static final int ERROR_NO_INIT = -3;
    public static final int ERROR_BAD_VALUE = -4;
    public static final int ERROR_INVALID_OPERATION = -5;
    public static final int ERROR_NO_MEMORY = -6;
    public static final int ERROR_DEAD_OBJECT = -7;

    public static class Descriptor {
        public UUID type;
        public UUID uuid;
        public String connectMode;
        public String name;
        public String implementor;
    }

    public AudioEffect(UUID type, UUID uuid, int priority, int audioSession)
            throws IllegalArgumentException, UnsupportedOperationException, RuntimeException {
        throw new RuntimeException("Stub!");
    }

    public int setEnabled(boolean enabled) throws IllegalStateException {
        throw new RuntimeException("Stub!");
    }

    public boolean getEnabled() throws IllegalStateException {
        throw new RuntimeException("Stub!");
    }

    public void release() {
        throw new RuntimeException("Stub!");
    }

    public int setParameter(byte[] param, byte[] value) throws IllegalStateException {
        throw new RuntimeException("Stub!");
    }

    public int getParameter(byte[] param, byte[] value) throws IllegalStateException {
        throw new RuntimeException("Stub!");
    }

    public static Descriptor[] queryEffects() {
        throw new RuntimeException("Stub!");
    }
}
