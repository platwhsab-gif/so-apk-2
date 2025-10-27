package x5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Tasks;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AdInfo;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public class a {

    private static final class b implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final LinkedBlockingQueue<IBinder> f18738a;

        /* renamed from: b, reason: collision with root package name */
        boolean f18739b;

        private b() {
            this.f18738a = new LinkedBlockingQueue<>(1);
            this.f18739b = false;
        }

        public IBinder a() {
            if (this.f18739b) {
                throw new IllegalStateException();
            }
            this.f18739b = true;
            return this.f18738a.take();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f18738a.put(iBinder);
            } catch (InterruptedException e8) {
                b6.b.w(e8.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private static final class c implements IInterface {

        /* renamed from: g, reason: collision with root package name */
        private IBinder f18740g;

        public c(IBinder iBinder) {
            this.f18740g = iBinder;
        }

        public String C() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f18740g.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public boolean O(boolean z8) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z8 ? 1 : 0);
                this.f18740g.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f18740g;
        }
    }

    public static AdInfo a(Context context) throws PackageManager.NameNotFoundException, IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        b bVar = new b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, bVar, 1)) {
            throw new IOException("Google Play connection failed");
        }
        try {
            c cVar = new c(bVar.a());
            return new AdInfo(cVar.C(), Boolean.valueOf(cVar.O(true)));
        } finally {
            context.unbindService(bVar);
        }
    }

    public static AdInfo b(Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Can not await appSetId on Main thread");
        }
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) Tasks.a(AppSet.a(context).a());
        AdInfo adInfo = new AdInfo();
        adInfo.setAppSetId(appSetIdInfo.a());
        adInfo.setAppSetScope(appSetIdInfo.b() == 2 ? "developer" : "app");
        return adInfo;
    }
}
