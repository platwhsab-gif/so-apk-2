package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10505a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<Pair<String, String>, Task<z2.a>> f10506b = new m.a();

    d(Executor executor) {
        this.f10505a = executor;
    }

    final /* synthetic */ Task a(Pair pair, Task task) throws Exception {
        synchronized (this) {
            this.f10506b.remove(pair);
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final synchronized Task<z2.a> b(String str, String str2, f fVar) {
        final Pair pair = new Pair(str, str2);
        Task<z2.a> task = this.f10506b.get(pair);
        if (task != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return task;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(strValueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        Task taskH = fVar.N0().h(this.f10505a, new Continuation(this, pair) { // from class: com.google.firebase.iid.e

            /* renamed from: a, reason: collision with root package name */
            private final d f10509a;

            /* renamed from: b, reason: collision with root package name */
            private final Pair f10510b;

            {
                this.f10509a = this;
                this.f10510b = pair;
            }

            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(Task task2) {
                return this.f10509a.a(this.f10510b, task2);
            }
        });
        this.f10506b.put(pair, taskH);
        return taskH;
    }
}
