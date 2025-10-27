package androidx.media2.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public interface a extends IInterface {

    /* renamed from: androidx.media2.session.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0039a extends Binder implements a {

        /* renamed from: androidx.media2.session.a$a$a, reason: collision with other inner class name */
        private static class C0040a implements a {

            /* renamed from: g, reason: collision with root package name */
            private IBinder f2623g;

            C0040a(IBinder iBinder) {
                this.f2623g = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2623g;
            }
        }

        public static a C(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media2.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0040a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }
    }
}
