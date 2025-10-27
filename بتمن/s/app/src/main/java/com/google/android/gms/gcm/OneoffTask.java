package com.google.android.gms.gcm;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.gcm.Task;

/* loaded from: classes.dex */
public class OneoffTask extends Task {
    public static final Parcelable.Creator<OneoffTask> CREATOR = new d();

    /* renamed from: q, reason: collision with root package name */
    private final long f6349q;

    /* renamed from: r, reason: collision with root package name */
    private final long f6350r;

    public static class Builder extends Task.Builder {

        /* renamed from: j, reason: collision with root package name */
        private long f6351j = -1;

        /* renamed from: k, reason: collision with root package name */
        private long f6352k = -1;

        public Builder() {
            this.f6372e = false;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        protected void a() {
            super.a();
            long j8 = this.f6351j;
            if (j8 != -1) {
                long j9 = this.f6352k;
                if (j9 != -1) {
                    if (j8 >= j9) {
                        throw new IllegalArgumentException("Window start must be shorter than window end.");
                    }
                    return;
                }
            }
            throw new IllegalArgumentException("Must specify an execution window using setExecutionWindow.");
        }

        public OneoffTask i() {
            a();
            return new OneoffTask(this, (d) null);
        }

        public Builder j(long j8, long j9) {
            this.f6351j = j8;
            this.f6352k = j9;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Builder b(Bundle bundle) {
            this.f6376i = bundle;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public Builder c(boolean z8) {
            this.f6372e = z8;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public Builder d(int i8) {
            this.f6368a = i8;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public Builder e(boolean z8) {
            this.f6373f = z8;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder f(Class<? extends GcmTaskService> cls) {
            this.f6369b = cls.getName();
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder g(String str) {
            this.f6370c = str;
            return this;
        }

        @Override // com.google.android.gms.gcm.Task.Builder
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder h(boolean z8) {
            this.f6371d = z8;
            return this;
        }
    }

    @Deprecated
    private OneoffTask(Parcel parcel) {
        super(parcel);
        this.f6349q = parcel.readLong();
        this.f6350r = parcel.readLong();
    }

    /* synthetic */ OneoffTask(Parcel parcel, d dVar) {
        this(parcel);
    }

    private OneoffTask(Builder builder) {
        super(builder);
        this.f6349q = builder.f6351j;
        this.f6350r = builder.f6352k;
    }

    /* synthetic */ OneoffTask(Builder builder, d dVar) {
        this(builder);
    }

    @Override // com.google.android.gms.gcm.Task
    public void c(Bundle bundle) {
        super.c(bundle);
        bundle.putLong("window_start", this.f6349q);
        bundle.putLong("window_end", this.f6350r);
    }

    public long i() {
        return this.f6350r;
    }

    public long j() {
        return this.f6349q;
    }

    public String toString() {
        String string = super.toString();
        long j8 = j();
        long jI = i();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 64);
        sb.append(string);
        sb.append(" windowStart=");
        sb.append(j8);
        sb.append(" windowEnd=");
        sb.append(jI);
        return sb.toString();
    }

    @Override // com.google.android.gms.gcm.Task, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        super.writeToParcel(parcel, i8);
        parcel.writeLong(this.f6349q);
        parcel.writeLong(this.f6350r);
    }
}
