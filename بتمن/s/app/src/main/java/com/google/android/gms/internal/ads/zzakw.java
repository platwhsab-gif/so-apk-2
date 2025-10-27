package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.SharedPreferencesUtils;

@TargetApi(17)
/* loaded from: classes.dex */
public class zzakw extends zzaky {
    @Override // com.google.android.gms.internal.ads.zzakq
    public final String a(Context context) {
        zzamn zzamnVarA = zzamn.a();
        if (TextUtils.isEmpty(zzamnVarA.f8122a)) {
            zzamnVarA.f8122a = (String) (ClientLibraryUtils.a() ? zzaml.a(context, new r3(zzamnVarA, context)) : zzaml.a(context, new s3(zzamnVarA, GooglePlayServicesUtilLight.d(context), context)));
        }
        return zzamnVarA.f8122a;
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final Drawable d(Context context, Bitmap bitmap, boolean z8, float f8) {
        if (!z8 || f8 <= 0.0f || f8 > 25.0f) {
            return new BitmapDrawable(context.getResources(), bitmap);
        }
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
            RenderScript renderScriptCreate = RenderScript.create(context);
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(f8);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        } catch (RuntimeException unused) {
            return new BitmapDrawable(context.getResources(), bitmap);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaky, com.google.android.gms.internal.ads.zzakt, com.google.android.gms.internal.ads.zzakq
    public final boolean j(Context context, WebSettings webSettings) {
        super.j(context, webSettings);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final void l(Context context) {
        zzamn zzamnVarA = zzamn.a();
        zzakb.l("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        if (!defaultUserAgent.equals(zzamnVarA.f8122a)) {
            Context contextD = GooglePlayServicesUtilLight.d(context);
            if (ClientLibraryUtils.a() || contextD == null) {
                SharedPreferences.Editor editorPutString = context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context));
                if (contextD == null) {
                    editorPutString.apply();
                } else {
                    SharedPreferencesUtils.a(context, editorPutString, "admob_user_agent");
                }
            }
            zzamnVarA.f8122a = defaultUserAgent;
        }
        zzakb.l("User agent is updated.");
    }
}
