package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class q implements Iterable<Intent> {

    /* renamed from: g, reason: collision with root package name */
    private final ArrayList<Intent> f1738g = new ArrayList<>();

    /* renamed from: h, reason: collision with root package name */
    private final Context f1739h;

    public interface a {
        Intent d();
    }

    private q(Context context) {
        this.f1739h = context;
    }

    public static q d(Context context) {
        return new q(context);
    }

    public q a(Intent intent) {
        this.f1738g.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q b(Activity activity) {
        Intent intentD = activity instanceof a ? ((a) activity).d() : null;
        if (intentD == null) {
            intentD = h.a(activity);
        }
        if (intentD != null) {
            ComponentName component = intentD.getComponent();
            if (component == null) {
                component = intentD.resolveActivity(this.f1739h.getPackageManager());
            }
            c(component);
            a(intentD);
        }
        return this;
    }

    public q c(ComponentName componentName) {
        int size = this.f1738g.size();
        try {
            Context context = this.f1739h;
            while (true) {
                Intent intentB = h.b(context, componentName);
                if (intentB == null) {
                    return this;
                }
                this.f1738g.add(size, intentB);
                context = this.f1739h;
                componentName = intentB.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e8) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e8);
        }
    }

    public void e() {
        g(null);
    }

    public void g(Bundle bundle) {
        if (this.f1738g.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList<Intent> arrayList = this.f1738g;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.k(this.f1739h, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f1739h.startActivity(intent);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f1738g.iterator();
    }
}
