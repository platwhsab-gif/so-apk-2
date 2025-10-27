package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
public final class SqlDateTypeAdapter extends v<Date> {

    /* renamed from: b, reason: collision with root package name */
    public static final w f10677b = new w() { // from class: com.google.gson.internal.bind.SqlDateTypeAdapter.1
        @Override // com.google.gson.w
        public <T> v<T> c(f fVar, i3.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f10678a = new SimpleDateFormat("MMM d, yyyy");

    @Override // com.google.gson.v
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Date b(j3.a aVar) throws IOException {
        if (aVar.a0() == j3.b.NULL) {
            aVar.W();
            return null;
        }
        try {
            return new Date(this.f10678a.parse(aVar.Y()).getTime());
        } catch (ParseException e8) {
            throw new t(e8);
        }
    }

    @Override // com.google.gson.v
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(j3.c cVar, Date date) throws IOException {
        cVar.c0(date == null ? null : this.f10678a.format((java.util.Date) date));
    }
}
