package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private Random f644a = new Random();

    /* renamed from: b, reason: collision with root package name */
    private final Map<Integer, String> f645b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, Integer> f646c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, C0016c> f647d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    ArrayList<String> f648e = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    final transient Map<String, b<?>> f649f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    final Map<String, Object> f650g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    final Bundle f651h = new Bundle();

    /* JADX INFO: Add missing generic type declarations: [I] */
    class a<I> extends androidx.activity.result.b<I> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f652a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f653b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ c.a f654c;

        a(String str, int i8, c.a aVar) {
            this.f652a = str;
            this.f653b = i8;
            this.f654c = aVar;
        }

        @Override // androidx.activity.result.b
        public void b(I i8, androidx.core.app.b bVar) {
            c.this.f648e.add(this.f652a);
            c.this.f(this.f653b, this.f654c, i8, bVar);
        }

        @Override // androidx.activity.result.b
        public void c() {
            c.this.k(this.f652a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b<O> {

        /* renamed from: a, reason: collision with root package name */
        final androidx.activity.result.a<O> f656a;

        /* renamed from: b, reason: collision with root package name */
        final c.a<?, O> f657b;

        b(androidx.activity.result.a<O> aVar, c.a<?, O> aVar2) {
            this.f656a = aVar;
            this.f657b = aVar2;
        }
    }

    /* renamed from: androidx.activity.result.c$c, reason: collision with other inner class name */
    private static class C0016c {

        /* renamed from: a, reason: collision with root package name */
        final Lifecycle f658a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<LifecycleEventObserver> f659b;

        void a() {
            Iterator<LifecycleEventObserver> it = this.f659b.iterator();
            while (it.hasNext()) {
                this.f658a.removeObserver(it.next());
            }
            this.f659b.clear();
        }
    }

    private void a(int i8, String str) {
        this.f645b.put(Integer.valueOf(i8), str);
        this.f646c.put(str, Integer.valueOf(i8));
    }

    private <O> void d(String str, int i8, Intent intent, b<O> bVar) {
        androidx.activity.result.a<O> aVar;
        if (bVar != null && (aVar = bVar.f656a) != null) {
            aVar.a(bVar.f657b.c(i8, intent));
        } else {
            this.f650g.remove(str);
            this.f651h.putParcelable(str, new ActivityResult(i8, intent));
        }
    }

    private int e() {
        int iNextInt = this.f644a.nextInt(2147418112);
        while (true) {
            int i8 = iNextInt + 65536;
            if (!this.f645b.containsKey(Integer.valueOf(i8))) {
                return i8;
            }
            iNextInt = this.f644a.nextInt(2147418112);
        }
    }

    private int j(String str) {
        Integer num = this.f646c.get(str);
        if (num != null) {
            return num.intValue();
        }
        int iE = e();
        a(iE, str);
        return iE;
    }

    public final boolean b(int i8, int i9, Intent intent) {
        String str = this.f645b.get(Integer.valueOf(i8));
        if (str == null) {
            return false;
        }
        this.f648e.remove(str);
        d(str, i9, intent, this.f649f.get(str));
        return true;
    }

    public final <O> boolean c(int i8, @SuppressLint({"UnknownNullness"}) O o8) {
        androidx.activity.result.a<?> aVar;
        String str = this.f645b.get(Integer.valueOf(i8));
        if (str == null) {
            return false;
        }
        this.f648e.remove(str);
        b<?> bVar = this.f649f.get(str);
        if (bVar != null && (aVar = bVar.f656a) != null) {
            aVar.a(o8);
            return true;
        }
        this.f651h.remove(str);
        this.f650g.put(str, o8);
        return true;
    }

    public abstract <I, O> void f(int i8, c.a<I, O> aVar, @SuppressLint({"UnknownNullness"}) I i9, androidx.core.app.b bVar);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        int size = stringArrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            a(integerArrayList.get(i8).intValue(), stringArrayList.get(i8));
        }
        this.f648e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f644a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.f651h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f645b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f645b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f648e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f651h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f644a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> androidx.activity.result.b<I> i(String str, c.a<I, O> aVar, androidx.activity.result.a<O> aVar2) {
        int iJ = j(str);
        this.f649f.put(str, new b<>(aVar2, aVar));
        if (this.f650g.containsKey(str)) {
            Object obj = this.f650g.get(str);
            this.f650g.remove(str);
            aVar2.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f651h.getParcelable(str);
        if (activityResult != null) {
            this.f651h.remove(str);
            aVar2.a(aVar.c(activityResult.b(), activityResult.a()));
        }
        return new a(str, iJ, aVar);
    }

    final void k(String str) {
        Integer numRemove;
        if (!this.f648e.contains(str) && (numRemove = this.f646c.remove(str)) != null) {
            this.f645b.remove(numRemove);
        }
        this.f649f.remove(str);
        if (this.f650g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f650g.get(str));
            this.f650g.remove(str);
        }
        if (this.f651h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f651h.getParcelable(str));
            this.f651h.remove(str);
        }
        C0016c c0016c = this.f647d.get(str);
        if (c0016c != null) {
            c0016c.a();
            this.f647d.remove(str);
        }
    }
}
