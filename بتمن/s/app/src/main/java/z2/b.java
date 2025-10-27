package z2;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;

@KeepForSdk
/* loaded from: classes.dex */
public interface b {
    @KeepForSdk
    Task<Void> a(String str, String str2, String str3);

    @KeepForSdk
    Task<Void> b(String str, String str2, String str3);

    @KeepForSdk
    Task<String> c(String str, String str2, String str3, String str4);

    @KeepForSdk
    boolean d();

    @KeepForSdk
    boolean e();
}
