package com.google.android.exoplayer2.drm;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p2.m0;

/* loaded from: classes.dex */
final class a {
    public static byte[] a(byte[] bArr) {
        return m0.f15859a >= 27 ? bArr : m0.m0(c(m0.D(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (m0.f15859a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(m0.D(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                if (i8 != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i8);
                sb.append("{\"k\":\"");
                sb.append(d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return m0.m0(sb.toString());
        } catch (JSONException e8) {
            p2.r.d("ClearKeyUtil", "Failed to adjust response data: " + m0.D(bArr), e8);
            return bArr;
        }
    }

    private static String c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    private static String d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
