package z1;

import java.io.IOException;

/* loaded from: classes.dex */
public final class q extends IOException {
    public q(String str) {
        super("Unable to bind a sample queue to TrackGroup with mime type " + str + ".");
    }
}
