package com.google.android.gms.internal.ads;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzdrc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class zzbbj {
    private static final zzbbj zzdrc;
    private static final zzbbj zzdrd;
    private static final zzbbj zzdre;
    private static final zzbbj zzdrf;
    private static final zzbbj zzdrg;
    private static final zzbbj zzdrh;
    private static final zzbbj zzdri;
    private static final zzbbj zzdrj;
    private static final zzbbj zzdrk;
    public static final zzbbj zzdrl;
    private static final zzbbj zzdrm;
    private static final zzbbj zzdrn;
    public static final zzbbj zzdro;
    private static final zzbbj zzdrp;
    private static final zzbbj zzdrq;
    private static final zzbbj zzdrr;
    private static final zzbbj zzdrs;
    public static final zzbbj zzdrt;
    public static final zzbbj zzdru;
    private static final zzbbj zzdrv;
    private static final zzbbj zzdrw;
    private static final zzbbj zzdrx;
    private static final zzbbj zzdry;
    private static final zzbbj zzdrz;
    private static final zzbbj zzdsa;
    private static final zzbbj zzdsb;
    private static final zzbbj zzdsc;
    public static final zzbbj zzdsd;
    private static final zzbbj zzdse;
    private static final zzbbj zzdsf;
    public static final zzbbj zzdsg;
    private static final zzbbj zzdsh;
    private static final zzbbj zzdsi;
    private static final zzbbj zzdsj;
    private static final zzbbj zzdsk;
    public static final zzbbj zzdsl;
    private static final zzbbj zzdsm;
    private static final zzbbj zzdsn;
    private static final zzbbj zzdso;
    private static final zzbbj zzdsp;
    private static final zzbbj zzdsq;
    private static final zzbbj zzdsr;
    private static final zzbbj zzdss;
    private static final zzbbj zzdst;
    public static final zzbbj zzdsu;
    private static final zzbbj zzdsv;
    private static final zzbbj zzdsw;
    private static final zzbbj zzdsx;
    public static final zzbbj zzdsy;
    public static final zzbbj zzdsz;
    public static final zzbbj zzdta;
    private static final zzbbj[] zzdtf;
    private static final Type[] zzdtg;
    private static final /* synthetic */ zzbbj[] zzdth;
    private final int id;
    private final zzbbw zzdtb;
    private final ta zzdtc;
    private final Class<?> zzdtd;
    private final boolean zzdte;

    static {
        ta taVar = ta.SCALAR;
        zzbbw zzbbwVar = zzbbw.zzduy;
        zzbbj zzbbjVar = new zzbbj("DOUBLE", 0, 0, taVar, zzbbwVar);
        zzdrc = zzbbjVar;
        zzbbw zzbbwVar2 = zzbbw.zzdux;
        zzbbj zzbbjVar2 = new zzbbj("FLOAT", 1, 1, taVar, zzbbwVar2);
        zzdrd = zzbbjVar2;
        zzbbw zzbbwVar3 = zzbbw.zzduw;
        zzbbj zzbbjVar3 = new zzbbj("INT64", 2, 2, taVar, zzbbwVar3);
        zzdre = zzbbjVar3;
        zzbbj zzbbjVar4 = new zzbbj("UINT64", 3, 3, taVar, zzbbwVar3);
        zzdrf = zzbbjVar4;
        zzbbw zzbbwVar4 = zzbbw.zzduv;
        zzbbj zzbbjVar5 = new zzbbj("INT32", 4, 4, taVar, zzbbwVar4);
        zzdrg = zzbbjVar5;
        zzbbj zzbbjVar6 = new zzbbj("FIXED64", 5, 5, taVar, zzbbwVar3);
        zzdrh = zzbbjVar6;
        zzbbj zzbbjVar7 = new zzbbj("FIXED32", 6, 6, taVar, zzbbwVar4);
        zzdri = zzbbjVar7;
        zzbbw zzbbwVar5 = zzbbw.zzduz;
        zzbbj zzbbjVar8 = new zzbbj("BOOL", 7, 7, taVar, zzbbwVar5);
        zzdrj = zzbbjVar8;
        zzbbw zzbbwVar6 = zzbbw.zzdva;
        zzbbj zzbbjVar9 = new zzbbj("STRING", 8, 8, taVar, zzbbwVar6);
        zzdrk = zzbbjVar9;
        zzbbw zzbbwVar7 = zzbbw.zzdvd;
        zzbbj zzbbjVar10 = new zzbbj("MESSAGE", 9, 9, taVar, zzbbwVar7);
        zzdrl = zzbbjVar10;
        zzbbw zzbbwVar8 = zzbbw.zzdvb;
        zzbbj zzbbjVar11 = new zzbbj("BYTES", 10, 10, taVar, zzbbwVar8);
        zzdrm = zzbbjVar11;
        zzbbj zzbbjVar12 = new zzbbj("UINT32", 11, 11, taVar, zzbbwVar4);
        zzdrn = zzbbjVar12;
        zzbbw zzbbwVar9 = zzbbw.zzdvc;
        zzbbj zzbbjVar13 = new zzbbj("ENUM", 12, 12, taVar, zzbbwVar9);
        zzdro = zzbbjVar13;
        zzbbj zzbbjVar14 = new zzbbj("SFIXED32", 13, 13, taVar, zzbbwVar4);
        zzdrp = zzbbjVar14;
        zzbbj zzbbjVar15 = new zzbbj("SFIXED64", 14, 14, taVar, zzbbwVar3);
        zzdrq = zzbbjVar15;
        zzbbj zzbbjVar16 = new zzbbj("SINT32", 15, 15, taVar, zzbbwVar4);
        zzdrr = zzbbjVar16;
        zzbbj zzbbjVar17 = new zzbbj("SINT64", 16, 16, taVar, zzbbwVar3);
        zzdrs = zzbbjVar17;
        zzbbj zzbbjVar18 = new zzbbj("GROUP", 17, 17, taVar, zzbbwVar7);
        zzdrt = zzbbjVar18;
        ta taVar2 = ta.VECTOR;
        zzbbj zzbbjVar19 = new zzbbj("DOUBLE_LIST", 18, 18, taVar2, zzbbwVar);
        zzdru = zzbbjVar19;
        zzbbj zzbbjVar20 = new zzbbj("FLOAT_LIST", 19, 19, taVar2, zzbbwVar2);
        zzdrv = zzbbjVar20;
        zzbbj zzbbjVar21 = new zzbbj("INT64_LIST", 20, 20, taVar2, zzbbwVar3);
        zzdrw = zzbbjVar21;
        zzbbj zzbbjVar22 = new zzbbj("UINT64_LIST", 21, 21, taVar2, zzbbwVar3);
        zzdrx = zzbbjVar22;
        zzbbj zzbbjVar23 = new zzbbj("INT32_LIST", 22, 22, taVar2, zzbbwVar4);
        zzdry = zzbbjVar23;
        zzbbj zzbbjVar24 = new zzbbj("FIXED64_LIST", 23, 23, taVar2, zzbbwVar3);
        zzdrz = zzbbjVar24;
        zzbbj zzbbjVar25 = new zzbbj("FIXED32_LIST", 24, 24, taVar2, zzbbwVar4);
        zzdsa = zzbbjVar25;
        zzbbj zzbbjVar26 = new zzbbj("BOOL_LIST", 25, 25, taVar2, zzbbwVar5);
        zzdsb = zzbbjVar26;
        zzbbj zzbbjVar27 = new zzbbj("STRING_LIST", 26, 26, taVar2, zzbbwVar6);
        zzdsc = zzbbjVar27;
        zzbbj zzbbjVar28 = new zzbbj("MESSAGE_LIST", 27, 27, taVar2, zzbbwVar7);
        zzdsd = zzbbjVar28;
        zzbbj zzbbjVar29 = new zzbbj("BYTES_LIST", 28, 28, taVar2, zzbbwVar8);
        zzdse = zzbbjVar29;
        zzbbj zzbbjVar30 = new zzbbj("UINT32_LIST", 29, 29, taVar2, zzbbwVar4);
        zzdsf = zzbbjVar30;
        zzbbj zzbbjVar31 = new zzbbj("ENUM_LIST", 30, 30, taVar2, zzbbwVar9);
        zzdsg = zzbbjVar31;
        zzbbj zzbbjVar32 = new zzbbj("SFIXED32_LIST", 31, 31, taVar2, zzbbwVar4);
        zzdsh = zzbbjVar32;
        zzbbj zzbbjVar33 = new zzbbj("SFIXED64_LIST", 32, 32, taVar2, zzbbwVar3);
        zzdsi = zzbbjVar33;
        zzbbj zzbbjVar34 = new zzbbj("SINT32_LIST", 33, 33, taVar2, zzbbwVar4);
        zzdsj = zzbbjVar34;
        zzbbj zzbbjVar35 = new zzbbj("SINT64_LIST", 34, 34, taVar2, zzbbwVar3);
        zzdsk = zzbbjVar35;
        ta taVar3 = ta.PACKED_VECTOR;
        zzbbj zzbbjVar36 = new zzbbj("DOUBLE_LIST_PACKED", 35, 35, taVar3, zzbbwVar);
        zzdsl = zzbbjVar36;
        zzbbj zzbbjVar37 = new zzbbj("FLOAT_LIST_PACKED", 36, 36, taVar3, zzbbwVar2);
        zzdsm = zzbbjVar37;
        zzbbj zzbbjVar38 = new zzbbj("INT64_LIST_PACKED", 37, 37, taVar3, zzbbwVar3);
        zzdsn = zzbbjVar38;
        zzbbj zzbbjVar39 = new zzbbj("UINT64_LIST_PACKED", 38, 38, taVar3, zzbbwVar3);
        zzdso = zzbbjVar39;
        zzbbj zzbbjVar40 = new zzbbj("INT32_LIST_PACKED", 39, 39, taVar3, zzbbwVar4);
        zzdsp = zzbbjVar40;
        zzbbj zzbbjVar41 = new zzbbj("FIXED64_LIST_PACKED", 40, 40, taVar3, zzbbwVar3);
        zzdsq = zzbbjVar41;
        zzbbj zzbbjVar42 = new zzbbj("FIXED32_LIST_PACKED", 41, 41, taVar3, zzbbwVar4);
        zzdsr = zzbbjVar42;
        zzbbj zzbbjVar43 = new zzbbj("BOOL_LIST_PACKED", 42, 42, taVar3, zzbbwVar5);
        zzdss = zzbbjVar43;
        zzbbj zzbbjVar44 = new zzbbj("UINT32_LIST_PACKED", 43, 43, taVar3, zzbbwVar4);
        zzdst = zzbbjVar44;
        zzbbj zzbbjVar45 = new zzbbj("ENUM_LIST_PACKED", 44, 44, taVar3, zzbbwVar9);
        zzdsu = zzbbjVar45;
        zzbbj zzbbjVar46 = new zzbbj("SFIXED32_LIST_PACKED", 45, 45, taVar3, zzbbwVar4);
        zzdsv = zzbbjVar46;
        zzbbj zzbbjVar47 = new zzbbj("SFIXED64_LIST_PACKED", 46, 46, taVar3, zzbbwVar3);
        zzdsw = zzbbjVar47;
        zzbbj zzbbjVar48 = new zzbbj("SINT32_LIST_PACKED", 47, 47, taVar3, zzbbwVar4);
        zzdsx = zzbbjVar48;
        zzbbj zzbbjVar49 = new zzbbj("SINT64_LIST_PACKED", 48, 48, taVar3, zzbbwVar3);
        zzdsy = zzbbjVar49;
        zzbbj zzbbjVar50 = new zzbbj("GROUP_LIST", 49, 49, taVar2, zzbbwVar7);
        zzdsz = zzbbjVar50;
        zzbbj zzbbjVar51 = new zzbbj("MAP", 50, 50, ta.MAP, zzbbw.zzduu);
        zzdta = zzbbjVar51;
        zzdth = new zzbbj[]{zzbbjVar, zzbbjVar2, zzbbjVar3, zzbbjVar4, zzbbjVar5, zzbbjVar6, zzbbjVar7, zzbbjVar8, zzbbjVar9, zzbbjVar10, zzbbjVar11, zzbbjVar12, zzbbjVar13, zzbbjVar14, zzbbjVar15, zzbbjVar16, zzbbjVar17, zzbbjVar18, zzbbjVar19, zzbbjVar20, zzbbjVar21, zzbbjVar22, zzbbjVar23, zzbbjVar24, zzbbjVar25, zzbbjVar26, zzbbjVar27, zzbbjVar28, zzbbjVar29, zzbbjVar30, zzbbjVar31, zzbbjVar32, zzbbjVar33, zzbbjVar34, zzbbjVar35, zzbbjVar36, zzbbjVar37, zzbbjVar38, zzbbjVar39, zzbbjVar40, zzbbjVar41, zzbbjVar42, zzbbjVar43, zzbbjVar44, zzbbjVar45, zzbbjVar46, zzbbjVar47, zzbbjVar48, zzbbjVar49, zzbbjVar50, zzbbjVar51};
        zzdtg = new Type[0];
        zzbbj[] zzbbjVarArrValues = values();
        zzdtf = new zzbbj[zzbbjVarArrValues.length];
        for (zzbbj zzbbjVar52 : zzbbjVarArrValues) {
            zzdtf[zzbbjVar52.id] = zzbbjVar52;
        }
    }

    private zzbbj(String str, int i8, int i9, ta taVar, zzbbw zzbbwVar) {
        int i10;
        this.id = i9;
        this.zzdtc = taVar;
        this.zzdtb = zzbbwVar;
        int i11 = sa.f7111a[taVar.ordinal()];
        this.zzdtd = (i11 == 1 || i11 == 2) ? zzbbwVar.zzadt() : null;
        this.zzdte = (taVar != ta.SCALAR || (i10 = sa.f7112b[zzbbwVar.ordinal()]) == 1 || i10 == 2 || i10 == 3) ? false : true;
    }

    public static zzbbj[] values() {
        return (zzbbj[]) zzdth.clone();
    }

    public final int id() {
        return this.id;
    }
}
