package z2;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
abstract class m<T> {

    /* renamed from: a, reason: collision with root package name */
    final int f19366a;

    /* renamed from: b, reason: collision with root package name */
    final TaskCompletionSource<T> f19367b = new TaskCompletionSource<>();

    /* renamed from: c, reason: collision with root package name */
    final int f19368c;

    /* renamed from: d, reason: collision with root package name */
    final Bundle f19369d;

    m(int i8, int i9, Bundle bundle) {
        this.f19366a = i8;
        this.f19368c = i9;
        this.f19369d = bundle;
    }

    final void a(T t8) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(t8);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 16 + strValueOf2.length());
            sb.append("Finishing ");
            sb.append(strValueOf);
            sb.append(" with ");
            sb.append(strValueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f19367b.c(t8);
    }

    final void b(n nVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(nVar);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 14 + strValueOf2.length());
            sb.append("Failing ");
            sb.append(strValueOf);
            sb.append(" with ");
            sb.append(strValueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f19367b.b(nVar);
    }

    abstract boolean c();

    abstract void d(Bundle bundle);

    public String toString() {
        int i8 = this.f19368c;
        int i9 = this.f19366a;
        boolean zC = c();
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i8);
        sb.append(" id=");
        sb.append(i9);
        sb.append(" oneWay=");
        sb.append(zC);
        sb.append("}");
        return sb.toString();
    }
}
