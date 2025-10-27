package com.google.android.gms.gcm;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.gcm.Task;

/* loaded from: classes.dex */
public class PeriodicTask extends Task {
    public static final Parcelable.Creator<PeriodicTask> CREATOR = new f();

    /* renamed from: q, reason: collision with root package name */
    protected long f6354q;

    /* renamed from: r, reason: collision with root package name */
    protected long f6355r;

    public static class Builder extends Task.Builder {

        /* renamed from: j, reason: collision with root package name */
        private long f6356j = -1;

        /* renamed from: k, reason: collision with root package name */
        private long f6357k = -1;

        public Builder() {
            this.f6372e = true;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        protected void a() {
            super.a();
            long j8 = this.f6356j;
            if (j8 == -1) {
                throw new IllegalArgumentException("Must call setPeriod(long) to establish an execution interval for this periodic task.");
            }
            if (j8 <= 0) {
                long j9 = this.f6356j;
                StringBuilder sb = new StringBuilder(66);
                sb.append("Period set cannot be less than or equal to 0: ");
                sb.append(j9);
                throw new IllegalArgumentException(sb.toString());
            }
            long j10 = this.f6357k;
            if (j10 == -1) {
                this.f6357k = (long) (j8 * 0.1f);
            } else if (j10 > j8) {
                this.f6357k = j8;
            }
        }

        public PeriodicTask i() {
            a();
            return new PeriodicTask(this, (f) null);
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Builder b(Bundle bundle) {
            this.f6376i = bundle;
            return this;
        }

        public Builder k(long j8) {
            this.f6357k = j8;
            return this;
        }

        public Builder l(long j8) {
            this.f6356j = j8;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public Builder c(boolean z8) {
            this.f6372e = z8;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public Builder d(int i8) {
            this.f6368a = i8;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder e(boolean z8) {
            this.f6373f = z8;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder f(Class<? extends GcmTaskService> cls) {
            this.f6369b = cls.getName();
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder g(String str) {
            this.f6370c = str;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Builder h(boolean z8) {
            this.f6371d = z8;
            return this;
        }
    }

    @Deprecated
    private PeriodicTask(Parcel parcel) {
        super(parcel);
        this.f6354q = -1L;
        this.f6355r = -1L;
        this.f6354q = parcel.readLong();
        this.f6355r = Math.min(parcel.readLong(), this.f6354q);
    }

    /* synthetic */ PeriodicTask(Parcel parcel, f fVar) {
        this(parcel);
    }

    private PeriodicTask(Builder builder) {
        super(builder);
        this.f6354q = -1L;
        this.f6355r = -1L;
        this.f6354q = builder.f6356j;
        this.f6355r = Math.min(builder.f6357k, this.f6354q);
    }

    /* synthetic */ PeriodicTask(Builder builder, f fVar) {
        this(builder);
    }

    @Override // com.google.android.gms.gcm.Task
    public void c(Bundle bundle) {
        super.c(bundle);
        bundle.putLong("period", this.f6354q);
        bundle.putLong("period_flex", this.f6355r);
    }

    public long i() {
        return this.f6355r;
    }

    public long j() {
        return this.f6354q;
    }

    public String toString() {
        String string = super.toString();
        long j8 = j();
        long jI = i();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 54);
        sb.append(string);
        sb.append(" period=");
        sb.append(j8);
        sb.append(" flex=");
        sb.append(jI);
        return sb.toString();
    }

    @Override // com.google.android.gms.gcm.Task, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        super.writeToParcel(parcel, i8);
        parcel.writeLong(this.f6354q);
        parcel.writeLong(this.f6355r);
    }
}
