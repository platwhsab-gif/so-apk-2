package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p2.m0;
import v0.e2;

/* loaded from: classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final String f4614h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4615i;

    class a implements Parcelable.Creator<TextInformationFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int i8) {
            return new TextInformationFrame[i8];
        }
    }

    TextInformationFrame(Parcel parcel) {
        super((String) m0.j(parcel.readString()));
        this.f4614h = parcel.readString();
        this.f4615i = (String) m0.j(parcel.readString());
    }

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.f4614h = str2;
        this.f4615i = str3;
    }

    private static List<Integer> a(String str) {
        int i8;
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                i8 = Integer.parseInt(str.substring(8, 10));
            } else {
                if (str.length() < 7) {
                    if (str.length() >= 4) {
                        i8 = Integer.parseInt(str.substring(0, 4));
                    }
                    return arrayList;
                }
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                i8 = Integer.parseInt(str.substring(5, 7));
            }
            arrayList.add(Integer.valueOf(i8));
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return m0.c(this.f4603g, textInformationFrame.f4603g) && m0.c(this.f4614h, textInformationFrame.f4614h) && m0.c(this.f4615i, textInformationFrame.f4615i);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public void h(e2.b bVar) {
        String str = this.f4603g;
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c8 = 0;
                    break;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c8 = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c8 = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c8 = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c8 = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c8 = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c8 = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c8 = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c8 = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c8 = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c8 = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c8 = 11;
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c8 = '\f';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c8 = '\r';
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c8 = 14;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c8 = 15;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c8 = 16;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c8 = 17;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c8 = 18;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c8 = 19;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c8 = 20;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c8 = 21;
                    break;
                }
                break;
        }
        try {
            switch (c8) {
                case 0:
                case '\n':
                    bVar.L(this.f4615i);
                    break;
                case 1:
                case 11:
                    bVar.Q(this.f4615i);
                    break;
                case 2:
                case '\f':
                    bVar.b0(Integer.valueOf(Integer.parseInt(this.f4615i.substring(2, 4)))).a0(Integer.valueOf(Integer.parseInt(this.f4615i.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    bVar.M(this.f4615i);
                    break;
                case 4:
                case 18:
                    bVar.K(this.f4615i);
                    break;
                case 5:
                case 19:
                    bVar.R(this.f4615i);
                    break;
                case 6:
                case 20:
                    String[] strArrQ0 = m0.Q0(this.f4615i, "/");
                    bVar.l0(Integer.valueOf(Integer.parseInt(strArrQ0[0]))).k0(strArrQ0.length > 1 ? Integer.valueOf(Integer.parseInt(strArrQ0[1])) : null);
                    break;
                case 7:
                case 16:
                    bVar.i0(this.f4615i);
                    break;
                case '\b':
                case 15:
                    bVar.n0(this.f4615i);
                    break;
                case '\t':
                case 21:
                    bVar.c0(Integer.valueOf(Integer.parseInt(this.f4615i)));
                    break;
                case '\r':
                    List<Integer> listA = a(this.f4615i);
                    int size = listA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.a0(listA.get(2));
                            }
                        }
                        bVar.b0(listA.get(1));
                    }
                    bVar.c0(listA.get(0));
                    break;
                case 14:
                    List<Integer> listA2 = a(this.f4615i);
                    int size2 = listA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.d0(listA2.get(2));
                            }
                        }
                        bVar.e0(listA2.get(1));
                    }
                    bVar.f0(listA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public int hashCode() {
        int iHashCode = (527 + this.f4603g.hashCode()) * 31;
        String str = this.f4614h;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4615i;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f4603g + ": description=" + this.f4614h + ": value=" + this.f4615i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4603g);
        parcel.writeString(this.f4614h);
        parcel.writeString(this.f4615i);
    }
}
