package org.apache.commons.net;

import anywheresoftware.b4a.BA;
import java.util.EventListener;

@BA.Hide
/* loaded from: classes.dex */
public interface ProtocolCommandListener extends EventListener {
    void protocolCommandSent(ProtocolCommandEvent protocolCommandEvent);

    void protocolReplyReceived(ProtocolCommandEvent protocolCommandEvent);
}
