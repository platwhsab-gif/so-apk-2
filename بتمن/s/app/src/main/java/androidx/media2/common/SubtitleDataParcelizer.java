package androidx.media2.common;

import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public final class SubtitleDataParcelizer {
    public static SubtitleData read(a aVar) {
        SubtitleData subtitleData = new SubtitleData();
        subtitleData.f2531a = aVar.y(subtitleData.f2531a, 1);
        subtitleData.f2532b = aVar.y(subtitleData.f2532b, 2);
        subtitleData.f2533c = aVar.m(subtitleData.f2533c, 3);
        return subtitleData;
    }

    public static void write(SubtitleData subtitleData, a aVar) {
        aVar.K(false, false);
        aVar.b0(subtitleData.f2531a, 1);
        aVar.b0(subtitleData.f2532b, 2);
        aVar.Q(subtitleData.f2533c, 3);
    }
}
