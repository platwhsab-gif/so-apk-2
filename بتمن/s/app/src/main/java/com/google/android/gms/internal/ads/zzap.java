package com.google.android.gms.internal.ads;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class zzap {
    public static zzc a(zzp zzpVar) {
        boolean z8;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = zzpVar.f9722c;
        String str = map.get("Date");
        long jC = str != null ? c(str) : 0L;
        String str2 = map.get("Cache-Control");
        int i8 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",");
            int i9 = 0;
            j8 = 0;
            j9 = 0;
            while (i8 < strArrSplit.length) {
                String strTrim = strArrSplit[i8].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j8 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j9 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    i9 = 1;
                }
                i8++;
            }
            i8 = i9;
            z8 = true;
        } else {
            z8 = false;
            j8 = 0;
            j9 = 0;
        }
        String str3 = map.get("Expires");
        long jC2 = str3 != null ? c(str3) : 0L;
        String str4 = map.get("Last-Modified");
        long jC3 = str4 != null ? c(str4) : 0L;
        String str5 = map.get("ETag");
        if (z8) {
            j11 = jCurrentTimeMillis + (j8 * 1000);
            if (i8 != 0) {
                j12 = j11;
            } else {
                Long.signum(j9);
                j12 = (j9 * 1000) + j11;
            }
            j10 = j12;
        } else {
            j10 = 0;
            if (jC <= 0 || jC2 < jC) {
                j11 = 0;
            } else {
                j11 = jCurrentTimeMillis + (jC2 - jC);
                j10 = j11;
            }
        }
        zzc zzcVar = new zzc();
        zzcVar.f8821a = zzpVar.f9721b;
        zzcVar.f8822b = str5;
        zzcVar.f8826f = j11;
        zzcVar.f8825e = j10;
        zzcVar.f8823c = jC;
        zzcVar.f8824d = jC3;
        zzcVar.f8827g = map;
        zzcVar.f8828h = zzpVar.f9723d;
        return zzcVar;
    }

    static String b(long j8) {
        return d().format(new Date(j8));
    }

    private static long c(String str) {
        try {
            return d().parse(str).getTime();
        } catch (ParseException e8) {
            zzaf.e(e8, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    private static SimpleDateFormat d() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }
}
