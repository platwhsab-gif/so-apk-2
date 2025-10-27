package y1;

import android.net.Uri;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p2.m0;

/* loaded from: classes.dex */
public class c implements t1.a<c> {

    /* renamed from: a, reason: collision with root package name */
    public final long f19027a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19028b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19029c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f19030d;

    /* renamed from: e, reason: collision with root package name */
    public final long f19031e;

    /* renamed from: f, reason: collision with root package name */
    public final long f19032f;

    /* renamed from: g, reason: collision with root package name */
    public final long f19033g;

    /* renamed from: h, reason: collision with root package name */
    public final long f19034h;

    /* renamed from: i, reason: collision with root package name */
    public final o f19035i;

    /* renamed from: j, reason: collision with root package name */
    public final l f19036j;

    /* renamed from: k, reason: collision with root package name */
    public final Uri f19037k;

    /* renamed from: l, reason: collision with root package name */
    public final h f19038l;

    /* renamed from: m, reason: collision with root package name */
    private final List<g> f19039m;

    public c(long j8, long j9, long j10, boolean z8, long j11, long j12, long j13, long j14, h hVar, o oVar, l lVar, Uri uri, List<g> list) {
        this.f19027a = j8;
        this.f19028b = j9;
        this.f19029c = j10;
        this.f19030d = z8;
        this.f19031e = j11;
        this.f19032f = j12;
        this.f19033g = j13;
        this.f19034h = j14;
        this.f19038l = hVar;
        this.f19035i = oVar;
        this.f19037k = uri;
        this.f19036j = lVar;
        this.f19039m = list == null ? Collections.emptyList() : list;
    }

    private static ArrayList<a> c(List<a> list, LinkedList<StreamKey> linkedList) {
        StreamKey streamKeyPoll = linkedList.poll();
        int i8 = streamKeyPoll.f4672g;
        ArrayList<a> arrayList = new ArrayList<>();
        do {
            int i9 = streamKeyPoll.f4673h;
            a aVar = list.get(i9);
            List<j> list2 = aVar.f19019c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(streamKeyPoll.f4674i));
                streamKeyPoll = linkedList.poll();
                if (streamKeyPoll.f4672g != i8) {
                    break;
                }
            } while (streamKeyPoll.f4673h == i9);
            arrayList.add(new a(aVar.f19017a, aVar.f19018b, arrayList2, aVar.f19020d, aVar.f19021e, aVar.f19022f));
        } while (streamKeyPoll.f4672g == i8);
        linkedList.addFirst(streamKeyPoll);
        return arrayList;
    }

    @Override // t1.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c a(List<StreamKey> list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j8 = 0;
        int i8 = 0;
        while (true) {
            if (i8 >= e()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f4672g != i8) {
                long jF = f(i8);
                if (jF != -9223372036854775807L) {
                    j8 += jF;
                }
            } else {
                g gVarD = d(i8);
                arrayList.add(new g(gVarD.f19062a, gVarD.f19063b - j8, c(gVarD.f19064c, linkedList), gVarD.f19065d));
            }
            i8++;
        }
        long j9 = this.f19028b;
        return new c(this.f19027a, j9 != -9223372036854775807L ? j9 - j8 : -9223372036854775807L, this.f19029c, this.f19030d, this.f19031e, this.f19032f, this.f19033g, this.f19034h, this.f19038l, this.f19035i, this.f19036j, this.f19037k, arrayList);
    }

    public final g d(int i8) {
        return this.f19039m.get(i8);
    }

    public final int e() {
        return this.f19039m.size();
    }

    public final long f(int i8) {
        long j8;
        if (i8 == this.f19039m.size() - 1) {
            long j9 = this.f19028b;
            if (j9 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j8 = j9 - this.f19039m.get(i8).f19063b;
        } else {
            j8 = this.f19039m.get(i8 + 1).f19063b - this.f19039m.get(i8).f19063b;
        }
        return j8;
    }

    public final long g(int i8) {
        return m0.B0(f(i8));
    }
}
