package eidip.uepa.a3;

public enum Weather {
    SUN, RAIN, SNOW, STORM;

    /**
     * Wie gut gefällt einem Pinguin das Wetter?
     * SNOW -> 3, RAIN -> 1, SUN -> 0, STORM -> -2
     */
    public int penguinMood() {
        return switch (this) {
            case SNOW -> 3;
            case RAIN -> 1;
            case SUN -> 0;
            case STORM -> -2;
        };
    }

    // Alternative: klassisches switch mit : und return
    // public int penguinMood() {
    //     switch (this) {
    //         case SNOW: return 3;
    //         case RAIN: return 1;
    //         case SUN: return 0;
    //         default: return -2;   // STORM
    //     }
    // }
}
