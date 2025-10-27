package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    final int f552g;

    /* renamed from: h, reason: collision with root package name */
    final long f553h;

    /* renamed from: i, reason: collision with root package name */
    final long f554i;

    /* renamed from: j, reason: collision with root package name */
    final float f555j;

    /* renamed from: k, reason: collision with root package name */
    final long f556k;

    /* renamed from: l, reason: collision with root package name */
    final int f557l;

    /* renamed from: m, reason: collision with root package name */
    final CharSequence f558m;

    /* renamed from: n, reason: collision with root package name */
    final long f559n;

    /* renamed from: o, reason: collision with root package name */
    List<CustomAction> f560o;

    /* renamed from: p, reason: collision with root package name */
    final long f561p;

    /* renamed from: q, reason: collision with root package name */
    final Bundle f562q;

    /* renamed from: r, reason: collision with root package name */
    private PlaybackState f563r;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        private final String f564g;

        /* renamed from: h, reason: collision with root package name */
        private final CharSequence f565h;

        /* renamed from: i, reason: collision with root package name */
        private final int f566i;

        /* renamed from: j, reason: collision with root package name */
        private final Bundle f567j;

        /* renamed from: k, reason: collision with root package name */
        private PlaybackState.CustomAction f568k;

        class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i8) {
                return new CustomAction[i8];
            }
        }

        CustomAction(Parcel parcel) {
            this.f564g = parcel.readString();
            this.f565h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f566i = parcel.readInt();
            this.f567j = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        CustomAction(String str, CharSequence charSequence, int i8, Bundle bundle) {
            this.f564g = str;
            this.f565h = charSequence;
            this.f566i = i8;
            this.f567j = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleL = b.l(customAction);
            MediaSessionCompat.a(bundleL);
            CustomAction customAction2 = new CustomAction(b.f(customAction), b.o(customAction), b.m(customAction), bundleL);
            customAction2.f568k = customAction;
            return customAction2;
        }

        public Object b() {
            PlaybackState.CustomAction customAction = this.f568k;
            if (customAction != null || Build.VERSION.SDK_INT < 21) {
                return customAction;
            }
            PlaybackState.CustomAction.Builder builderE = b.e(this.f564g, this.f565h, this.f566i);
            b.w(builderE, this.f567j);
            return b.b(builderE);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f565h) + ", mIcon=" + this.f566i + ", mExtras=" + this.f567j;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeString(this.f564g);
            TextUtils.writeToParcel(this.f565h, parcel, i8);
            parcel.writeInt(this.f566i);
            parcel.writeBundle(this.f567j);
        }
    }

    class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i8) {
            return new PlaybackStateCompat[i8];
        }
    }

    private static class b {
        static void a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        static PlaybackState.CustomAction b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        static PlaybackState c(PlaybackState.Builder builder) {
            return builder.build();
        }

        static PlaybackState.Builder d() {
            return new PlaybackState.Builder();
        }

        static PlaybackState.CustomAction.Builder e(String str, CharSequence charSequence, int i8) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i8);
        }

        static String f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        static long g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        static long h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        static long i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        static List<PlaybackState.CustomAction> j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        static CharSequence k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        static Bundle l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        static int m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        static long n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        static CharSequence o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        static float p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        static long q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        static int r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        static void s(PlaybackState.Builder builder, long j8) {
            builder.setActions(j8);
        }

        static void t(PlaybackState.Builder builder, long j8) {
            builder.setActiveQueueItemId(j8);
        }

        static void u(PlaybackState.Builder builder, long j8) {
            builder.setBufferedPosition(j8);
        }

        static void v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        static void w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void x(PlaybackState.Builder builder, int i8, long j8, float f8, long j9) {
            builder.setState(i8, j8, f8, j9);
        }
    }

    private static class c {
        static Bundle a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final List<CustomAction> f569a;

        /* renamed from: b, reason: collision with root package name */
        private int f570b;

        /* renamed from: c, reason: collision with root package name */
        private long f571c;

        /* renamed from: d, reason: collision with root package name */
        private long f572d;

        /* renamed from: e, reason: collision with root package name */
        private float f573e;

        /* renamed from: f, reason: collision with root package name */
        private long f574f;

        /* renamed from: g, reason: collision with root package name */
        private int f575g;

        /* renamed from: h, reason: collision with root package name */
        private CharSequence f576h;

        /* renamed from: i, reason: collision with root package name */
        private long f577i;

        /* renamed from: j, reason: collision with root package name */
        private long f578j;

        /* renamed from: k, reason: collision with root package name */
        private Bundle f579k;

        public d() {
            this.f569a = new ArrayList();
            this.f578j = -1L;
        }

        public d(PlaybackStateCompat playbackStateCompat) {
            ArrayList arrayList = new ArrayList();
            this.f569a = arrayList;
            this.f578j = -1L;
            this.f570b = playbackStateCompat.f552g;
            this.f571c = playbackStateCompat.f553h;
            this.f573e = playbackStateCompat.f555j;
            this.f577i = playbackStateCompat.f559n;
            this.f572d = playbackStateCompat.f554i;
            this.f574f = playbackStateCompat.f556k;
            this.f575g = playbackStateCompat.f557l;
            this.f576h = playbackStateCompat.f558m;
            List<CustomAction> list = playbackStateCompat.f560o;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f578j = playbackStateCompat.f561p;
            this.f579k = playbackStateCompat.f562q;
        }

        public PlaybackStateCompat a() {
            return new PlaybackStateCompat(this.f570b, this.f571c, this.f572d, this.f573e, this.f574f, this.f575g, this.f576h, this.f577i, this.f569a, this.f578j, this.f579k);
        }

        public d b(long j8) {
            this.f574f = j8;
            return this;
        }

        public d c(long j8) {
            this.f578j = j8;
            return this;
        }

        public d d(long j8) {
            this.f572d = j8;
            return this;
        }

        public d e(int i8, CharSequence charSequence) {
            this.f575g = i8;
            this.f576h = charSequence;
            return this;
        }

        public d f(int i8, long j8, float f8, long j9) {
            this.f570b = i8;
            this.f571c = j8;
            this.f577i = j9;
            this.f573e = f8;
            return this;
        }
    }

    PlaybackStateCompat(int i8, long j8, long j9, float f8, long j10, int i9, CharSequence charSequence, long j11, List<CustomAction> list, long j12, Bundle bundle) {
        this.f552g = i8;
        this.f553h = j8;
        this.f554i = j9;
        this.f555j = f8;
        this.f556k = j10;
        this.f557l = i9;
        this.f558m = charSequence;
        this.f559n = j11;
        this.f560o = new ArrayList(list);
        this.f561p = j12;
        this.f562q = bundle;
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f552g = parcel.readInt();
        this.f553h = parcel.readLong();
        this.f555j = parcel.readFloat();
        this.f559n = parcel.readLong();
        this.f554i = parcel.readLong();
        this.f556k = parcel.readLong();
        this.f558m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f560o = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f561p = parcel.readLong();
        this.f562q = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f557l = parcel.readInt();
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList;
        Bundle bundleA = null;
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> listJ = b.j(playbackState);
        if (listJ != null) {
            ArrayList arrayList2 = new ArrayList(listJ.size());
            Iterator<PlaybackState.CustomAction> it = listJ.iterator();
            while (it.hasNext()) {
                arrayList2.add(CustomAction.a(it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            bundleA = c.a(playbackState);
            MediaSessionCompat.a(bundleA);
        }
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(b.r(playbackState), b.q(playbackState), b.i(playbackState), b.p(playbackState), b.g(playbackState), 0, b.k(playbackState), b.n(playbackState), arrayList, b.h(playbackState), bundleA);
        playbackStateCompat.f563r = playbackState;
        return playbackStateCompat;
    }

    public static int j(long j8) {
        if (j8 == 4) {
            return 126;
        }
        if (j8 == 2) {
            return 127;
        }
        if (j8 == 32) {
            return 87;
        }
        if (j8 == 16) {
            return 88;
        }
        if (j8 == 1) {
            return 86;
        }
        if (j8 == 64) {
            return 90;
        }
        if (j8 == 8) {
            return 89;
        }
        return j8 == 512 ? 85 : 0;
    }

    public long b() {
        return this.f556k;
    }

    public long c() {
        return this.f559n;
    }

    public float d() {
        return this.f555j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object e() {
        if (this.f563r == null && Build.VERSION.SDK_INT >= 21) {
            PlaybackState.Builder builderD = b.d();
            b.x(builderD, this.f552g, this.f553h, this.f555j, this.f559n);
            b.u(builderD, this.f554i);
            b.s(builderD, this.f556k);
            b.v(builderD, this.f558m);
            Iterator<CustomAction> it = this.f560o.iterator();
            while (it.hasNext()) {
                b.a(builderD, (PlaybackState.CustomAction) it.next().b());
            }
            b.t(builderD, this.f561p);
            if (Build.VERSION.SDK_INT >= 22) {
                c.b(builderD, this.f562q);
            }
            this.f563r = b.c(builderD);
        }
        return this.f563r;
    }

    public long g() {
        return this.f553h;
    }

    public int i() {
        return this.f552g;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f552g + ", position=" + this.f553h + ", buffered position=" + this.f554i + ", speed=" + this.f555j + ", updated=" + this.f559n + ", actions=" + this.f556k + ", error code=" + this.f557l + ", error message=" + this.f558m + ", custom actions=" + this.f560o + ", active item id=" + this.f561p + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f552g);
        parcel.writeLong(this.f553h);
        parcel.writeFloat(this.f555j);
        parcel.writeLong(this.f559n);
        parcel.writeLong(this.f554i);
        parcel.writeLong(this.f556k);
        TextUtils.writeToParcel(this.f558m, parcel, i8);
        parcel.writeTypedList(this.f560o);
        parcel.writeLong(this.f561p);
        parcel.writeBundle(this.f562q);
        parcel.writeInt(this.f557l);
    }
}
