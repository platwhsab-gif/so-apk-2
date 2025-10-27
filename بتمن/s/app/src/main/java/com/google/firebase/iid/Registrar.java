package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Arrays;
import java.util.List;

@Keep
@KeepForSdk
/* loaded from: classes.dex */
public final class Registrar implements x2.d {

    /* JADX INFO: Access modifiers changed from: private */
    static class a implements a3.a {

        /* renamed from: a, reason: collision with root package name */
        private final FirebaseInstanceId f10500a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.f10500a = firebaseInstanceId;
        }
    }

    @Override // x2.d
    @Keep
    public final List<x2.a<?>> getComponents() {
        return Arrays.asList(x2.a.a(FirebaseInstanceId.class).a(x2.e.a(v2.b.class)).a(x2.e.a(y2.d.class)).d(b.f10502a).b().c(), x2.a.a(a3.a.class).a(x2.e.a(FirebaseInstanceId.class)).d(c.f10503a).c());
    }
}
