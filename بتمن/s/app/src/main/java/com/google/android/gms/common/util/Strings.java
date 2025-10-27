package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public class Strings {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f6254a = Pattern.compile("\\$\\{(.*?)\\}");

    private Strings() {
    }

    @KeepForSdk
    public static boolean a(String str) {
        return str == null || str.trim().isEmpty();
    }
}
