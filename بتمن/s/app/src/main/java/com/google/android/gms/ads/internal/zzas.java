package com.google.android.gms.ads.internal;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.ads.internal.gmsg.zzv;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzoo;
import com.google.android.gms.internal.ads.zzoq;
import com.google.android.gms.internal.ads.zzpw;
import com.google.android.gms.internal.ads.zzpx;
import com.google.android.gms.internal.ads.zzwx;
import com.google.android.gms.internal.ads.zzxq;
import com.google.android.gms.internal.ads.zzxz;
import com.google.android.gms.internal.ads.zzyc;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzas {
    @VisibleForTesting
    static zzv<zzaqw> a(zzxz zzxzVar, zzyc zzycVar, zzac zzacVar) {
        return new n(zzxzVar, zzacVar, zzycVar);
    }

    private static String b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap == null) {
            zzane.i("Bitmap is null. Returning empty string");
            return "";
        }
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strValueOf = String.valueOf(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
        return strValueOf.length() != 0 ? "data:image/png;base64,".concat(strValueOf) : new String("data:image/png;base64,");
    }

    @VisibleForTesting
    private static String c(zzpw zzpwVar) {
        if (zzpwVar == null) {
            zzane.i("Image is null. Returning empty string");
            return "";
        }
        try {
            Uri uriU0 = zzpwVar.U0();
            if (uriU0 != null) {
                return uriU0.toString();
            }
        } catch (RemoteException unused) {
            zzane.i("Unable to get image uri. Trying data uri next");
        }
        return h(zzpwVar);
    }

    private static JSONObject d(Bundle bundle, String str) throws JSONException {
        String strValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null && !TextUtils.isEmpty(str)) {
            JSONObject jSONObject2 = new JSONObject(str);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (bundle.containsKey(next)) {
                    if ("image".equals(jSONObject2.getString(next))) {
                        Object obj = bundle.get(next);
                        if (obj instanceof Bitmap) {
                            strValueOf = b((Bitmap) obj);
                            jSONObject.put(next, strValueOf);
                        } else {
                            str2 = "Invalid type. An image type extra should return a bitmap";
                            zzane.i(str2);
                        }
                    } else if (bundle.get(next) instanceof Bitmap) {
                        str2 = "Invalid asset type. Bitmap should be returned only for image type";
                        zzane.i(str2);
                    } else {
                        strValueOf = String.valueOf(bundle.get(next));
                        jSONObject.put(next, strValueOf);
                    }
                }
            }
        }
        return jSONObject;
    }

    static final /* synthetic */ void e(zzoo zzooVar, String str, zzaqw zzaqwVar, boolean z8) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("headline", zzooVar.b());
            jSONObject.put("body", zzooVar.f());
            jSONObject.put("call_to_action", zzooVar.d());
            jSONObject.put("price", zzooVar.k());
            jSONObject.put("star_rating", String.valueOf(zzooVar.o()));
            jSONObject.put("store", zzooVar.u());
            jSONObject.put("icon", c(zzooVar.m()));
            JSONArray jSONArray = new JSONArray();
            List listA = zzooVar.a();
            if (listA != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    jSONArray.put(c(i(it.next())));
                }
            }
            jSONObject.put("images", jSONArray);
            jSONObject.put("extras", d(zzooVar.getExtras(), str));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("assets", jSONObject);
            jSONObject2.put("template_id", "2");
            zzaqwVar.q("google.afma.nativeExpressAds.loadAssets", jSONObject2);
        } catch (JSONException e8) {
            zzane.e("Exception occurred when loading assets", e8);
        }
    }

    static final /* synthetic */ void f(zzoq zzoqVar, String str, zzaqw zzaqwVar, boolean z8) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("headline", zzoqVar.b());
            jSONObject.put("body", zzoqVar.f());
            jSONObject.put("call_to_action", zzoqVar.d());
            jSONObject.put("advertiser", zzoqVar.t());
            jSONObject.put("logo", c(zzoqVar.W0()));
            JSONArray jSONArray = new JSONArray();
            List listA = zzoqVar.a();
            if (listA != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    jSONArray.put(c(i(it.next())));
                }
            }
            jSONObject.put("images", jSONArray);
            jSONObject.put("extras", d(zzoqVar.getExtras(), str));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("assets", jSONObject);
            jSONObject2.put("template_id", "1");
            zzaqwVar.q("google.afma.nativeExpressAds.loadAssets", jSONObject2);
        } catch (JSONException e8) {
            zzane.e("Exception occurred when loading assets", e8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean g(final com.google.android.gms.internal.ads.zzaqw r25, com.google.android.gms.internal.ads.zzxe r26, java.util.concurrent.CountDownLatch r27) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.zzas.g(com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzxe, java.util.concurrent.CountDownLatch):boolean");
    }

    private static String h(zzpw zzpwVar) {
        String str;
        IObjectWrapper iObjectWrapperS2;
        try {
            iObjectWrapperS2 = zzpwVar.S2();
        } catch (RemoteException unused) {
            str = "Unable to get drawable. Returning empty string";
        }
        if (iObjectWrapperS2 == null) {
            zzane.i("Drawable is null. Returning empty string");
            return "";
        }
        Drawable drawable = (Drawable) ObjectWrapper.T(iObjectWrapperS2);
        if (drawable instanceof BitmapDrawable) {
            return b(((BitmapDrawable) drawable).getBitmap());
        }
        str = "Drawable is not an instance of BitmapDrawable. Returning empty string";
        zzane.i(str);
        return "";
    }

    private static zzpw i(Object obj) {
        if (obj instanceof IBinder) {
            return zzpx.m7((IBinder) obj);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(zzaqw zzaqwVar) {
        View.OnClickListener onClickListener = zzaqwVar.getOnClickListener();
        if (onClickListener != null) {
            onClickListener.onClick(zzaqwVar.getView());
        }
    }

    public static View k(zzajh zzajhVar) {
        zzaqw zzaqwVar;
        if (zzajhVar == null) {
            zzane.a("AdState is null");
            return null;
        }
        if (m(zzajhVar) && (zzaqwVar = zzajhVar.f7931b) != null) {
            return zzaqwVar.getView();
        }
        try {
            zzxq zzxqVar = zzajhVar.f7946q;
            IObjectWrapper view = zzxqVar != null ? zzxqVar.getView() : null;
            if (view != null) {
                return (View) ObjectWrapper.T(view);
            }
            zzane.i("View in mediation adapter is null.");
            return null;
        } catch (RemoteException e8) {
            zzane.e("Could not get View from mediation adapter.", e8);
            return null;
        }
    }

    public static boolean m(zzajh zzajhVar) {
        zzwx zzwxVar;
        return (zzajhVar == null || !zzajhVar.f7944o || (zzwxVar = zzajhVar.f7945p) == null || zzwxVar.f9911o == null) ? false : true;
    }
}
