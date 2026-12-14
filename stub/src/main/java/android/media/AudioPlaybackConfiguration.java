package android.media;

public final class AudioPlaybackConfiguration {
    public static final int PLAYER_STATE_UNKNOWN = -1;
    public static final int PLAYER_STATE_RELEASED = 0;
    public static final int PLAYER_STATE_IDLE = 1;
    public static final int PLAYER_STATE_STARTED = 2;
    public static final int PLAYER_STATE_PAUSED = 3;
    public static final int PLAYER_STATE_STOPPED = 4;

    public int getPlayerState() {
        throw new RuntimeException("Stub!");
    }

    public AudioAttributes getAudioAttributes() {
        throw new RuntimeException("Stub!");
    }
}
