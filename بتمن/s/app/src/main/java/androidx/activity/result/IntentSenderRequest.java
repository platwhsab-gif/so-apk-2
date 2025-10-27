package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final IntentSender f636g;

    /* renamed from: h, reason: collision with root package name */
    private final Intent f637h;

    /* renamed from: i, reason: collision with root package name */
    private final int f638i;

    /* renamed from: j, reason: collision with root package name */
    private final int f639j;

    class a implements Parcelable.Creator<IntentSenderRequest> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest createFromParcel(Parcel parcel) {
            return new IntentSenderRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest[] newArray(int i8) {
            return new IntentSenderRequest[i8];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private IntentSender f640a;

        /* renamed from: b, reason: collision with root package name */
        private Intent f641b;

        /* renamed from: c, reason: collision with root package name */
        private int f642c;

        /* renamed from: d, reason: collision with root package name */
        private int f643d;

        public b(IntentSender intentSender) {
            this.f640a = intentSender;
        }

        public IntentSenderRequest a() {
            return new IntentSenderRequest(this.f640a, this.f641b, this.f642c, this.f643d);
        }

        public b b(Intent intent) {
            this.f641b = intent;
            return this;
        }

        public b c(int i8, int i9) {
            this.f643d = i8;
            this.f642c = i9;
            return this;
        }
    }

    IntentSenderRequest(IntentSender intentSender, Intent intent, int i8, int i9) {
        this.f636g = intentSender;
        this.f637h = intent;
        this.f638i = i8;
        this.f639j = i9;
    }

    IntentSenderRequest(Parcel parcel) {
        this.f636g = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f637h = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f638i = parcel.readInt();
        this.f639j = parcel.readInt();
    }

    public Intent a() {
        return this.f637h;
    }

    public int b() {
        return this.f638i;
    }

    public int c() {
        return this.f639j;
    }

    public IntentSender d() {
        return this.f636g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f636g, i8);
        parcel.writeParcelable(this.f637h, i8);
        parcel.writeInt(this.f638i);
        parcel.writeInt(this.f639j);
    }
}
