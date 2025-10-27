package org.apache.commons.net.io;

import anywheresoftware.b4a.BA;
import java.util.EventListener;
import java.util.Iterator;
import org.apache.commons.net.util.ListenerList;

@BA.Hide
/* loaded from: classes.dex */
public class CopyStreamAdapter implements CopyStreamListener {
    private final ListenerList internalListeners = new ListenerList();

    @Override // org.apache.commons.net.io.CopyStreamListener
    public void bytesTransferred(CopyStreamEvent event) {
        Iterator<EventListener> it = this.internalListeners.iterator();
        while (it.hasNext()) {
            EventListener listener = it.next();
            ((CopyStreamListener) listener).bytesTransferred(event);
        }
    }

    @Override // org.apache.commons.net.io.CopyStreamListener
    public void bytesTransferred(long totalBytesTransferred, int bytesTransferred, long streamSize) {
        Iterator<EventListener> it = this.internalListeners.iterator();
        while (it.hasNext()) {
            EventListener listener = it.next();
            ((CopyStreamListener) listener).bytesTransferred(totalBytesTransferred, bytesTransferred, streamSize);
        }
    }

    public void addCopyStreamListener(CopyStreamListener listener) {
        this.internalListeners.addListener(listener);
    }

    public void removeCopyStreamListener(CopyStreamListener listener) {
        this.internalListeners.removeListener(listener);
    }
}
