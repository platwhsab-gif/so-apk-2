package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import com.google.android.exoplayer2.drm.e;
import p2.m0;
import z0.t;
import z0.v;

/* loaded from: classes.dex */
public final class m {

    private static final class a {
        public static boolean a(Throwable th) {
            return th instanceof DeniedByServerException;
        }

        public static boolean b(Throwable th) {
            return th instanceof NotProvisionedException;
        }
    }

    private static final class b {
        public static boolean a(Throwable th) {
            return th instanceof MediaDrm.MediaDrmStateException;
        }

        public static int b(Throwable th) {
            return m0.U(m0.V(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
    }

    private static final class c {
        public static boolean a(Throwable th) {
            return th instanceof MediaDrmResetException;
        }
    }

    public static int a(Exception exc, int i8) {
        int i9 = m0.f15859a;
        if (i9 >= 21 && b.a(exc)) {
            return b.b(exc);
        }
        if (i9 >= 23 && c.a(exc)) {
            return 6006;
        }
        if (i9 >= 18 && a.b(exc)) {
            return 6002;
        }
        if (i9 >= 18 && a.a(exc)) {
            return 6007;
        }
        if (exc instanceof v) {
            return 6001;
        }
        if (exc instanceof e.C0071e) {
            return 6003;
        }
        if (exc instanceof t) {
            return 6008;
        }
        if (i8 == 1) {
            return 6006;
        }
        if (i8 == 2) {
            return 6004;
        }
        if (i8 == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }
}
