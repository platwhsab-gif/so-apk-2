package com.google.android.gms.ads.internal.gmsg;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzane;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzaf implements zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5025a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, zzag> f5026b = new HashMap();

    public final void a(String str, zzag zzagVar) {
        synchronized (this.f5025a) {
            this.f5026b.put(str, zzagVar);
        }
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        String strConcat;
        String str = map.get("id");
        String str2 = map.get("fail");
        String str3 = map.get("fail_reason");
        String str4 = map.get("fail_stack");
        String str5 = map.get("result");
        if (TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        if (TextUtils.isEmpty(str4)) {
            strConcat = "";
        } else {
            String strValueOf = String.valueOf(str4);
            strConcat = strValueOf.length() != 0 ? "\n".concat(strValueOf) : new String("\n");
        }
        synchronized (this.f5025a) {
            zzag zzagVarRemove = this.f5026b.remove(str);
            if (zzagVarRemove == null) {
                String strValueOf2 = String.valueOf(str);
                zzane.i(strValueOf2.length() != 0 ? "Received result for unexpected method invocation: ".concat(strValueOf2) : new String("Received result for unexpected method invocation: "));
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                String strValueOf3 = String.valueOf(str3);
                String strValueOf4 = String.valueOf(strConcat);
                zzagVarRemove.a(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3));
            } else {
                if (str5 == null) {
                    zzagVarRemove.b(null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (zzakb.m()) {
                        String strValueOf5 = String.valueOf(jSONObject.toString(2));
                        zzakb.l(strValueOf5.length() != 0 ? "Result GMSG: ".concat(strValueOf5) : new String("Result GMSG: "));
                    }
                    zzagVarRemove.b(jSONObject);
                } catch (JSONException e8) {
                    zzagVarRemove.a(e8.getMessage());
                }
            }
        }
    }
}
