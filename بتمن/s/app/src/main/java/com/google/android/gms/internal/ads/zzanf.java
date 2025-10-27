package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

@zzadh
/* loaded from: classes.dex */
public final class zzanf implements zzamx {

    /* renamed from: a, reason: collision with root package name */
    private final String f8151a;

    public zzanf() {
        this(null);
    }

    public zzanf(String str) {
        this.f8151a = str;
    }

    @Override // com.google.android.gms.internal.ads.zzamx
    public final void a(String str) {
        String message;
        StringBuilder sb;
        String string;
        try {
            String strValueOf = String.valueOf(str);
            zzane.f(strValueOf.length() != 0 ? "Pinging URL: ".concat(strValueOf) : new String("Pinging URL: "));
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                zzkb.b();
                zzamu.i(true, httpURLConnection, this.f8151a);
                zzamy zzamyVar = new zzamy();
                zzamyVar.i(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                zzamyVar.h(httpURLConnection, responseCode);
                if (responseCode < 200 || responseCode >= 300) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 65);
                    sb2.append("Received non-success response code ");
                    sb2.append(responseCode);
                    sb2.append(" from pinging URL: ");
                    sb2.append(str);
                    zzane.i(sb2.toString());
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e8) {
            message = e8.getMessage();
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(message).length());
            sb.append("Error while pinging URL: ");
            sb.append(str);
            sb.append(". ");
            sb.append(message);
            string = sb.toString();
            zzane.i(string);
        } catch (IndexOutOfBoundsException e9) {
            String message2 = e9.getMessage();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(message2).length());
            sb3.append("Error while parsing ping URL: ");
            sb3.append(str);
            sb3.append(". ");
            sb3.append(message2);
            string = sb3.toString();
            zzane.i(string);
        } catch (RuntimeException e10) {
            message = e10.getMessage();
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(message).length());
            sb.append("Error while pinging URL: ");
            sb.append(str);
            sb.append(". ");
            sb.append(message);
            string = sb.toString();
            zzane.i(string);
        }
    }
}
