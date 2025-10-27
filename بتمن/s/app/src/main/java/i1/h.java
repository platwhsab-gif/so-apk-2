package i1;

import a1.x;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import p2.a0;
import v0.r1;

/* loaded from: classes.dex */
final class h {

    /* renamed from: a, reason: collision with root package name */
    static final String[] f12139a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    private static CommentFrame a(int i8, a0 a0Var) {
        int iM = a0Var.m();
        if (a0Var.m() == 1684108385) {
            a0Var.P(8);
            String strX = a0Var.x(iM - 16);
            return new CommentFrame("und", strX, strX);
        }
        p2.r.i("MetadataUtil", "Failed to parse comment attribute: " + a.a(i8));
        return null;
    }

    private static ApicFrame b(a0 a0Var) {
        String str;
        int iM = a0Var.m();
        if (a0Var.m() == 1684108385) {
            int iB = a.b(a0Var.m());
            String str2 = iB == 13 ? "image/jpeg" : iB == 14 ? "image/png" : null;
            if (str2 != null) {
                a0Var.P(4);
                int i8 = iM - 16;
                byte[] bArr = new byte[i8];
                a0Var.j(bArr, 0, i8);
                return new ApicFrame(str2, null, 3, bArr);
            }
            str = "Unrecognized cover art flags: " + iB;
        } else {
            str = "Failed to parse cover art attribute";
        }
        p2.r.i("MetadataUtil", str);
        return null;
    }

    public static Metadata.Entry c(a0 a0Var) {
        int iE = a0Var.e() + a0Var.m();
        int iM = a0Var.m();
        int i8 = (iM >> 24) & 255;
        try {
            if (i8 == 169 || i8 == 253) {
                int i9 = 16777215 & iM;
                if (i9 == 6516084) {
                    return a(iM, a0Var);
                }
                if (i9 == 7233901 || i9 == 7631467) {
                    return h(iM, "TIT2", a0Var);
                }
                if (i9 == 6516589 || i9 == 7828084) {
                    return h(iM, "TCOM", a0Var);
                }
                if (i9 == 6578553) {
                    return h(iM, "TDRC", a0Var);
                }
                if (i9 == 4280916) {
                    return h(iM, "TPE1", a0Var);
                }
                if (i9 == 7630703) {
                    return h(iM, "TSSE", a0Var);
                }
                if (i9 == 6384738) {
                    return h(iM, "TALB", a0Var);
                }
                if (i9 == 7108978) {
                    return h(iM, "USLT", a0Var);
                }
                if (i9 == 6776174) {
                    return h(iM, "TCON", a0Var);
                }
                if (i9 == 6779504) {
                    return h(iM, "TIT1", a0Var);
                }
            } else {
                if (iM == 1735291493) {
                    return g(a0Var);
                }
                if (iM == 1684632427) {
                    return d(iM, "TPOS", a0Var);
                }
                if (iM == 1953655662) {
                    return d(iM, "TRCK", a0Var);
                }
                if (iM == 1953329263) {
                    return i(iM, "TBPM", a0Var, true, false);
                }
                if (iM == 1668311404) {
                    return i(iM, "TCMP", a0Var, true, true);
                }
                if (iM == 1668249202) {
                    return b(a0Var);
                }
                if (iM == 1631670868) {
                    return h(iM, "TPE2", a0Var);
                }
                if (iM == 1936682605) {
                    return h(iM, "TSOT", a0Var);
                }
                if (iM == 1936679276) {
                    return h(iM, "TSO2", a0Var);
                }
                if (iM == 1936679282) {
                    return h(iM, "TSOA", a0Var);
                }
                if (iM == 1936679265) {
                    return h(iM, "TSOP", a0Var);
                }
                if (iM == 1936679791) {
                    return h(iM, "TSOC", a0Var);
                }
                if (iM == 1920233063) {
                    return i(iM, "ITUNESADVISORY", a0Var, false, false);
                }
                if (iM == 1885823344) {
                    return i(iM, "ITUNESGAPLESS", a0Var, false, true);
                }
                if (iM == 1936683886) {
                    return h(iM, "TVSHOWSORT", a0Var);
                }
                if (iM == 1953919848) {
                    return h(iM, "TVSHOW", a0Var);
                }
                if (iM == 757935405) {
                    return e(a0Var, iE);
                }
            }
            p2.r.b("MetadataUtil", "Skipped unknown metadata entry: " + a.a(iM));
            return null;
        } finally {
            a0Var.O(iE);
        }
    }

    private static TextInformationFrame d(int i8, String str, a0 a0Var) {
        int iM = a0Var.m();
        if (a0Var.m() == 1684108385 && iM >= 22) {
            a0Var.P(10);
            int I = a0Var.I();
            if (I > 0) {
                String str2 = "" + I;
                int I2 = a0Var.I();
                if (I2 > 0) {
                    str2 = str2 + "/" + I2;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        p2.r.i("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i8));
        return null;
    }

    private static Id3Frame e(a0 a0Var, int i8) {
        String strX = null;
        String strX2 = null;
        int i9 = -1;
        int i10 = -1;
        while (a0Var.e() < i8) {
            int iE = a0Var.e();
            int iM = a0Var.m();
            int iM2 = a0Var.m();
            a0Var.P(4);
            if (iM2 == 1835360622) {
                strX = a0Var.x(iM - 12);
            } else if (iM2 == 1851878757) {
                strX2 = a0Var.x(iM - 12);
            } else {
                if (iM2 == 1684108385) {
                    i9 = iE;
                    i10 = iM;
                }
                a0Var.P(iM - 12);
            }
        }
        if (strX == null || strX2 == null || i9 == -1) {
            return null;
        }
        a0Var.O(i9);
        a0Var.P(16);
        return new InternalFrame(strX, strX2, a0Var.x(i10 - 16));
    }

    public static MdtaMetadataEntry f(a0 a0Var, int i8, String str) {
        while (true) {
            int iE = a0Var.e();
            if (iE >= i8) {
                return null;
            }
            int iM = a0Var.m();
            if (a0Var.m() == 1684108385) {
                int iM2 = a0Var.m();
                int iM3 = a0Var.m();
                int i9 = iM - 16;
                byte[] bArr = new byte[i9];
                a0Var.j(bArr, 0, i9);
                return new MdtaMetadataEntry(str, bArr, iM3, iM2);
            }
            a0Var.O(iE + iM);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame g(p2.a0 r3) {
        /*
            int r3 = j(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = i1.h.f12139a
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            p2.r.i(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.h.g(p2.a0):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    private static TextInformationFrame h(int i8, String str, a0 a0Var) {
        int iM = a0Var.m();
        if (a0Var.m() == 1684108385) {
            a0Var.P(8);
            return new TextInformationFrame(str, null, a0Var.x(iM - 16));
        }
        p2.r.i("MetadataUtil", "Failed to parse text attribute: " + a.a(i8));
        return null;
    }

    private static Id3Frame i(int i8, String str, a0 a0Var, boolean z8, boolean z9) {
        int iJ = j(a0Var);
        if (z9) {
            iJ = Math.min(1, iJ);
        }
        if (iJ >= 0) {
            return z8 ? new TextInformationFrame(str, null, Integer.toString(iJ)) : new CommentFrame("und", str, Integer.toString(iJ));
        }
        p2.r.i("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i8));
        return null;
    }

    private static int j(a0 a0Var) {
        a0Var.P(4);
        if (a0Var.m() == 1684108385) {
            a0Var.P(8);
            return a0Var.C();
        }
        p2.r.i("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static void k(int i8, x xVar, r1.b bVar) {
        if (i8 == 1 && xVar.a()) {
            bVar.N(xVar.f205a).O(xVar.f206b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(int r5, com.google.android.exoplayer2.metadata.Metadata r6, com.google.android.exoplayer2.metadata.Metadata r7, v0.r1.b r8, com.google.android.exoplayer2.metadata.Metadata... r9) {
        /*
            com.google.android.exoplayer2.metadata.Metadata r0 = new com.google.android.exoplayer2.metadata.Metadata
            r1 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r0.<init>(r2)
            r2 = 1
            if (r5 != r2) goto Le
            if (r6 == 0) goto L3c
            goto L3d
        Le:
            r6 = 2
            if (r5 != r6) goto L3c
            if (r7 == 0) goto L3c
            r5 = 0
        L14:
            int r6 = r7.d()
            if (r5 >= r6) goto L3c
            com.google.android.exoplayer2.metadata.Metadata$Entry r6 = r7.c(r5)
            boolean r3 = r6 instanceof com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r6 = (com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry) r6
            java.lang.String r3 = r6.f4618g
            java.lang.String r4 = "com.android.capture.fps"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.Metadata r5 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r7 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
            r7[r1] = r6
            r5.<init>(r7)
            r6 = r5
            goto L3d
        L39:
            int r5 = r5 + 1
            goto L14
        L3c:
            r6 = r0
        L3d:
            int r5 = r9.length
        L3e:
            if (r1 >= r5) goto L49
            r7 = r9[r1]
            com.google.android.exoplayer2.metadata.Metadata r6 = r6.b(r7)
            int r1 = r1 + 1
            goto L3e
        L49:
            int r5 = r6.d()
            if (r5 <= 0) goto L52
            r8.X(r6)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.h.l(int, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.metadata.Metadata, v0.r1$b, com.google.android.exoplayer2.metadata.Metadata[]):void");
    }
}
