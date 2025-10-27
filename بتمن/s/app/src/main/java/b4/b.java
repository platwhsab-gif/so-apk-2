package b4;

import android.content.Context;
import g4.j;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class b implements c {

    /* renamed from: a, reason: collision with root package name */
    private String f2944a = UUID.randomUUID().toString().substring(0, 10);

    @Override // b4.c
    public final int a(Context context, j jVar) {
        b(context);
        return d.f2945g;
    }

    public abstract void b(Context context);
}
