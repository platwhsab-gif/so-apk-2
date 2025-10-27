package org.apache.commons.net.io;

import anywheresoftware.b4a.BA;
import java.util.EventListener;

@BA.Hide
/* loaded from: classes.dex */
public interface CopyStreamListener extends EventListener {
    void bytesTransferred(long j, int i, long j2);

    void bytesTransferred(CopyStreamEvent copyStreamEvent);
}
