package z2;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.firebase.iid.zzl;

/* loaded from: classes.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    private final Messenger f19364a;

    /* renamed from: b, reason: collision with root package name */
    private final zzl f19365b;

    k(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f19364a = new Messenger(iBinder);
            this.f19365b = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f19365b = new zzl(iBinder);
            this.f19364a = null;
        } else {
            String strValueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", strValueOf.length() != 0 ? "Invalid interface descriptor: ".concat(strValueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
    }

    final void a(Message message) throws RemoteException {
        Messenger messenger = this.f19364a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzl zzlVar = this.f19365b;
        if (zzlVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        zzlVar.b(message);
    }
}
