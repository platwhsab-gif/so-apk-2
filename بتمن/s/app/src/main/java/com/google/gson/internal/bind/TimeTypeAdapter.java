package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public final class TimeTypeAdapter extends v<Time> {

    /* renamed from: b, reason: collision with root package name */
    public static final w f10679b = new w() { // from class: com.google.gson.internal.bind.TimeTypeAdapter.1
        @Override // com.google.gson.w
        public <T> v<T> c(f fVar, i3.a<T> aVar) {
            if (aVar.c() == Time.class) {
                return new TimeTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f10680a = new SimpleDateFormat("hh:mm:ss a");

    @Override // com.google.gson.v
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Time b(j3.a aVar) throws IOException {
        if (aVar.a0() == j3.b.NULL) {
            aVar.W();
            return null;
        }
        try {
            return new Time(this.f10680a.parse(aVar.Y()).getTime());
        } catch (ParseException e8) {
            throw new t(e8);
        }
    }

    @Override // com.google.gson.v
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(j3.c cVar, Time time) throws IOException {
        cVar.c0(time == null ? null : this.f10680a.format((Date) time));
    }
}
