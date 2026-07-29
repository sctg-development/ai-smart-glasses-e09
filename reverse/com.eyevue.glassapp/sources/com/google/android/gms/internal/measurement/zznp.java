package com.google.android.gms.internal.measurement;

import defpackage.nu2;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zznp<T> implements zznx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzop.zzq();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zznm zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzoi zzl;
    private final zzls zzm;

    private zznp(int[] iArr, Object[] objArr, int i, int i2, zznm zznmVar, boolean z, int[] iArr2, int i3, int i4, zznr zznrVar, zzmy zzmyVar, zzoi zzoiVar, zzls zzlsVar, zznh zznhVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzlsVar != null && (zznmVar instanceof zzmc)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzoiVar;
        this.zzm = zzlsVar;
        this.zzg = zznmVar;
    }

    private static boolean zzA(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzmf) {
            return ((zzmf) obj).zzcf();
        }
        return true;
    }

    private static void zzB(Object obj) {
        if (!zzA(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static double zzC(Object obj, long j) {
        return ((Double) zzop.zzn(obj, j)).doubleValue();
    }

    private static float zzD(Object obj, long j) {
        return ((Float) zzop.zzn(obj, j)).floatValue();
    }

    private static int zzE(Object obj, long j) {
        return ((Integer) zzop.zzn(obj, j)).intValue();
    }

    private static long zzF(Object obj, long j) {
        return ((Long) zzop.zzn(obj, j)).longValue();
    }

    private static boolean zzG(Object obj, long j) {
        return ((Boolean) zzop.zzn(obj, j)).booleanValue();
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzJ(obj, i) == zzJ(obj2, i);
    }

    private final boolean zzI(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzJ(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zzJ(Object obj, int i) {
        int iZzy = zzy(i);
        long j = iZzy & 1048575;
        if (j != 1048575) {
            return (zzop.zzd(obj, j) & (1 << (iZzy >>> 20))) != 0;
        }
        int iZzx = zzx(i);
        long j2 = iZzx & 1048575;
        switch (zzz(iZzx)) {
            case 0:
                return Double.doubleToRawLongBits(zzop.zzl(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzop.zzj(obj, j2)) != 0;
            case 2:
                return zzop.zzf(obj, j2) != 0;
            case 3:
                return zzop.zzf(obj, j2) != 0;
            case 4:
                return zzop.zzd(obj, j2) != 0;
            case 5:
                return zzop.zzf(obj, j2) != 0;
            case 6:
                return zzop.zzd(obj, j2) != 0;
            case 7:
                return zzop.zzh(obj, j2);
            case 8:
                Object objZzn = zzop.zzn(obj, j2);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzlh) {
                    return !zzlh.zzb.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzop.zzn(obj, j2) != null;
            case 10:
                return !zzlh.zzb.equals(zzop.zzn(obj, j2));
            case 11:
                return zzop.zzd(obj, j2) != 0;
            case 12:
                return zzop.zzd(obj, j2) != 0;
            case 13:
                return zzop.zzd(obj, j2) != 0;
            case 14:
                return zzop.zzf(obj, j2) != 0;
            case 15:
                return zzop.zzd(obj, j2) != 0;
            case 16:
                return zzop.zzf(obj, j2) != 0;
            case 17:
                return zzop.zzn(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzK(Object obj, int i) {
        int iZzy = zzy(i);
        long j = 1048575 & iZzy;
        if (j == 1048575) {
            return;
        }
        zzop.zze(obj, j, (1 << (iZzy >>> 20)) | zzop.zzd(obj, j));
    }

    private final boolean zzL(Object obj, int i, int i2) {
        return zzop.zzd(obj, (long) (zzy(i2) & 1048575)) == i;
    }

    private final void zzM(Object obj, int i, int i2) {
        zzop.zze(obj, zzy(i2) & 1048575, i);
    }

    private final int zzN(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static final int zzO(byte[] bArr, int i, int i2, zzot zzotVar, Class cls, zzkw zzkwVar) throws IOException {
        int i3;
        zzot zzotVar2 = zzot.zza;
        switch (zzotVar.ordinal()) {
            case 0:
                i3 = i + 8;
                zzkwVar.zzc = Double.valueOf(Double.longBitsToDouble(zzkx.zze(bArr, i)));
                break;
            case 1:
                i3 = i + 4;
                zzkwVar.zzc = Float.valueOf(Float.intBitsToFloat(zzkx.zzd(bArr, i)));
                break;
            case 2:
            case 3:
                int iZzc = zzkx.zzc(bArr, i, zzkwVar);
                zzkwVar.zzc = Long.valueOf(zzkwVar.zzb);
                return iZzc;
            case 4:
            case 12:
            case 13:
                int iZza = zzkx.zza(bArr, i, zzkwVar);
                zzkwVar.zzc = Integer.valueOf(zzkwVar.zza);
                return iZza;
            case 5:
            case 15:
                i3 = i + 8;
                zzkwVar.zzc = Long.valueOf(zzkx.zze(bArr, i));
                break;
            case 6:
            case 14:
                i3 = i + 4;
                zzkwVar.zzc = Integer.valueOf(zzkx.zzd(bArr, i));
                break;
            case 7:
                int iZzc2 = zzkx.zzc(bArr, i, zzkwVar);
                zzkwVar.zzc = Boolean.valueOf(zzkwVar.zzb != 0);
                return iZzc2;
            case 8:
                return zzkx.zzf(bArr, i, zzkwVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return zzkx.zzh(zznu.zza().zzb(cls), bArr, i, i2, zzkwVar);
            case 11:
                return zzkx.zzg(bArr, i, zzkwVar);
            case 16:
                int iZza2 = zzkx.zza(bArr, i, zzkwVar);
                zzkwVar.zzc = Integer.valueOf(zzlj.zzb(zzkwVar.zza));
                return iZza2;
            case 17:
                int iZzc3 = zzkx.zzc(bArr, i, zzkwVar);
                zzkwVar.zzc = Long.valueOf(zzlj.zzc(zzkwVar.zzb));
                return iZzc3;
        }
        return i3;
    }

    private static final void zzP(int i, Object obj, zzov zzovVar) throws IOException {
        if (obj instanceof String) {
            zzovVar.zzm(i, (String) obj);
        } else {
            zzovVar.zzn(i, (zzlh) obj);
        }
    }

    public static zzoj zzg(Object obj) {
        zzmf zzmfVar = (zzmf) obj;
        zzoj zzojVar = zzmfVar.zzc;
        if (zzojVar != zzoj.zza()) {
            return zzojVar;
        }
        zzoj zzojVarZzb = zzoj.zzb();
        zzmfVar.zzc = zzojVarZzb;
        return zzojVarZzb;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:170:0x0349  */
    /* JADX WARN: Code duplicated, block: B:185:0x0396  */
    /* JADX WARN: Code duplicated, block: B:188:0x039f  */
    public static zznp zzl(Class cls, zznj zznjVar, zznr zznrVar, zzmy zzmyVar, zzoi zzoiVar, zzls zzlsVar, zznh zznhVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        Field fieldZzm;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldZzm2;
        int i28;
        Object obj2;
        Field fieldZzm3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zznjVar instanceof zznw)) {
            throw null;
        }
        zznw zznwVar = (zznw) zznjVar;
        String strZzd = zznwVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (strZzd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i35 = iCharAt3 & nu2.r;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strZzd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt3 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt3 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i5 = 0;
            i3 = 0;
            iArr = zza;
            i6 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt4 = strZzd.charAt(i34);
            if (iCharAt4 >= 55296) {
                int i38 = iCharAt4 & nu2.r;
                int i39 = 13;
                while (true) {
                    i14 = i37 + 1;
                    cCharAt8 = strZzd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i14;
                }
                iCharAt4 = i38 | (cCharAt8 << i39);
                i37 = i14;
            }
            int i40 = i37 + 1;
            int iCharAt5 = strZzd.charAt(i37);
            if (iCharAt5 >= 55296) {
                int i41 = iCharAt5 & nu2.r;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt7 = strZzd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt5 = i41 | (cCharAt7 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt6 = strZzd.charAt(i40);
            if (iCharAt6 >= 55296) {
                int i44 = iCharAt6 & nu2.r;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt6 = strZzd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt6 = i44 | (cCharAt6 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            int iCharAt7 = strZzd.charAt(i43);
            if (iCharAt7 >= 55296) {
                int i47 = iCharAt7 & nu2.r;
                int i48 = 13;
                while (true) {
                    i11 = i46 + 1;
                    cCharAt5 = strZzd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i11;
                }
                iCharAt7 = i47 | (cCharAt5 << i48);
                i46 = i11;
            }
            int i49 = i46 + 1;
            iCharAt = strZzd.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & nu2.r;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt4 = strZzd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            iCharAt2 = strZzd.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & nu2.r;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt3 = strZzd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt2 = i53 | (cCharAt3 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            int iCharAt8 = strZzd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & nu2.r;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt2 = strZzd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strZzd.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & nu2.r;
                int i60 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i7;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i7;
            }
            int i61 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i2 = iCharAt6;
            i3 = iCharAt9;
            i4 = i61;
            iArr = iArr2;
            i5 = iCharAt7;
            i6 = iCharAt4;
            i34 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zznwVar.zze();
        Class<?> cls2 = zznwVar.zzb().getClass();
        int i62 = i3 + iCharAt2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i3;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = strZzd.charAt(i34);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & nu2.r;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt12 = strZzd.charAt(i70);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i15 = i31;
            } else {
                i15 = i68;
            }
            int i72 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & nu2.r;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = strZzd.charAt(i74);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i30;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i16 = i30;
            } else {
                i16 = i72;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            int i77 = length;
            int i78 = iCharAt11 & 2048;
            int i79 = i5;
            if (i76 >= 51) {
                int i80 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & nu2.r;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i29 = i82 + 1;
                        cCharAt10 = strZzd.charAt(i82);
                        i17 = i2;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i82 = i29;
                        i2 = i17;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i83);
                    i25 = i29;
                } else {
                    i17 = i2;
                    i25 = i80;
                }
                int i84 = i76 - 51;
                int i85 = i25;
                if (i84 == 9 || i84 == 17) {
                    i26 = i4 + 1;
                    int i86 = i67 / 3;
                    objArr[i86 + i86 + 1] = objArrZze[i4];
                } else {
                    if (i84 == 12) {
                        if (zznwVar.zzc() == 1 || i78 != 0) {
                            i26 = i4 + 1;
                            int i87 = i67 / 3;
                            objArr[i87 + i87 + 1] = objArrZze[i4];
                        } else {
                            i78 = 0;
                        }
                    }
                    i27 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i27];
                    if (obj instanceof Field) {
                        fieldZzm2 = (Field) obj;
                    } else {
                        fieldZzm2 = zzm(cls2, (String) obj);
                        objArrZze[i27] = fieldZzm2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzm2);
                    i28 = i27 + 1;
                    obj2 = objArrZze[i28];
                    int i88 = i78;
                    if (obj2 instanceof Field) {
                        fieldZzm3 = (Field) obj2;
                    } else {
                        fieldZzm3 = zzm(cls2, (String) obj2);
                        objArrZze[i28] = fieldZzm3;
                    }
                    i18 = i4;
                    i19 = i85;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                    i20 = 0;
                    strZzd = strZzd;
                    zznwVar = zznwVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i88;
                }
                i4 = i26;
                i27 = iCharAt12 + iCharAt12;
                obj = objArrZze[i27];
                if (obj instanceof Field) {
                    fieldZzm2 = (Field) obj;
                } else {
                    fieldZzm2 = zzm(cls2, (String) obj);
                    objArrZze[i27] = fieldZzm2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzm2);
                i28 = i27 + 1;
                obj2 = objArrZze[i28];
                int i89 = i78;
                if (obj2 instanceof Field) {
                    fieldZzm3 = (Field) obj2;
                } else {
                    fieldZzm3 = zzm(cls2, (String) obj2);
                    objArrZze[i28] = fieldZzm3;
                }
                i18 = i4;
                i19 = i85;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                i20 = 0;
                strZzd = strZzd;
                zznwVar = zznwVar;
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = i89;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldZzm4 = zzm(cls2, (String) objArrZze[i4]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldZzm4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i24 = i4 + 2;
                            i23 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            zznwVar = zznwVar;
                            if (zznwVar.zzc() == 1 || i78 != 0) {
                                i24 = i4 + 2;
                                int i91 = i67 / 3;
                                objArr[i91 + i91 + 1] = objArrZze[i18];
                                i18 = i24;
                            } else {
                                i78 = 0;
                            }
                        } else if (i76 == 50) {
                            int i92 = i4 + 2;
                            int i93 = i64 + 1;
                            iArr[i64] = i67;
                            int i94 = i67 / 3;
                            int i95 = i94 + i94;
                            objArr[i95] = objArrZze[i18];
                            if (i78 != 0) {
                                i18 = i4 + 3;
                                objArr[i95 + 1] = objArrZze[i92];
                                i64 = i93;
                                zznwVar = zznwVar;
                            } else {
                                i18 = i92;
                                i64 = i93;
                                i78 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            i19 = i16;
                            i20 = 0;
                        } else {
                            int i96 = i16 + 1;
                            int iCharAt13 = strZzd.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i97 = iCharAt13 & nu2.r;
                                int i98 = 13;
                                while (true) {
                                    i22 = i96 + 1;
                                    cCharAt9 = strZzd.charAt(i96);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i97 |= (cCharAt9 & 8191) << i98;
                                    i98 += 13;
                                    i96 = i22;
                                }
                                iCharAt13 = i97 | (cCharAt9 << i98);
                                i96 = i22;
                            }
                            int i99 = i6 + i6 + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i99];
                            i19 = i96;
                            if (obj3 instanceof Field) {
                                fieldZzm = (Field) obj3;
                            } else {
                                fieldZzm = zzm(cls2, (String) obj3);
                                objArrZze[i99] = fieldZzm;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm);
                        }
                        if (i76 >= 18 && i76 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                        i21 = i78;
                    } else {
                        i23 = 1;
                        i24 = i4 + 2;
                    }
                    int i100 = i67 / 3;
                    objArr[i100 + i100 + i23] = objArrZze[i18];
                    i18 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i19 = i16;
                        i20 = 0;
                    } else {
                        i19 = i16;
                        i20 = 0;
                    }
                    if (i76 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    i21 = i78;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i19 = i16;
                    i20 = 0;
                } else {
                    i19 = i16;
                    i20 = 0;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i21 = i78;
            }
            int i101 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i102 = i67 + 2;
            Class<?> cls3 = cls2;
            iArr3[i101] = iObjectFieldOffset | (i21 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i76 << 20);
            i67 += 3;
            iArr3[i102] = (i20 << 20) | iObjectFieldOffset2;
            strZzd = strZzd;
            i4 = i18;
            length = i77;
            i5 = i79;
            cls2 = cls3;
            zznwVar = zznwVar;
            i34 = i19;
            i2 = i17;
            c = 55296;
        }
        return new zznp(iArr3, objArr, i2, i5, zznwVar.zzb(), false, iArr, i3, i62, zznrVar, zzmyVar, zzoiVar, zzlsVar, zznhVar);
    }

    private static Field zzm(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e);
        }
    }

    private final void zzn(Object obj, Object obj2, int i) {
        if (zzJ(obj2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.zzc[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zznx zznxVarZzp = zzp(i);
            if (!zzJ(obj, i)) {
                if (zzA(object)) {
                    Object objZza = zznxVarZzp.zza();
                    zznxVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzK(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzA(object2)) {
                Object objZza2 = zznxVarZzp.zza();
                zznxVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zznxVarZzp.zzd(object2, object);
        }
    }

    private final void zzo(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzL(obj2, i2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zznx zznxVarZzp = zzp(i);
            if (!zzL(obj, i2, i)) {
                if (zzA(object)) {
                    Object objZza = zznxVarZzp.zza();
                    zznxVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzM(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzA(object2)) {
                Object objZza2 = zznxVarZzp.zza();
                zznxVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zznxVarZzp.zzd(object2, object);
        }
    }

    private final zznx zzp(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zznx zznxVar = (zznx) objArr[i3];
        if (zznxVar != null) {
            return zznxVar;
        }
        zznx zznxVarZzb = zznu.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zznxVarZzb;
        return zznxVarZzb;
    }

    private final Object zzq(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzmk zzr(int i) {
        int i2 = i / 3;
        return (zzmk) this.zzd[i2 + i2 + 1];
    }

    private final Object zzs(Object obj, int i) {
        zznx zznxVarZzp = zzp(i);
        int iZzx = zzx(i) & 1048575;
        if (!zzJ(obj, i)) {
            return zznxVarZzp.zza();
        }
        Object object = zzb.getObject(obj, iZzx);
        if (zzA(object)) {
            return object;
        }
        Object objZza = zznxVarZzp.zza();
        if (object != null) {
            zznxVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzt(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzx(i) & 1048575, obj2);
        zzK(obj, i);
    }

    private final Object zzu(Object obj, int i, int i2) {
        zznx zznxVarZzp = zzp(i2);
        if (!zzL(obj, i, i2)) {
            return zznxVarZzp.zza();
        }
        Object object = zzb.getObject(obj, zzx(i2) & 1048575);
        if (zzA(object)) {
            return object;
        }
        Object objZza = zznxVarZzp.zza();
        if (object != null) {
            zznxVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzv(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzx(i2) & 1048575, obj2);
        zzM(obj, i, i2);
    }

    private static boolean zzw(Object obj, int i, zznx zznxVar) {
        return zznxVar.zzk(zzop.zzn(obj, i & 1048575));
    }

    private final int zzx(int i) {
        return this.zzc[i + 1];
    }

    private final int zzy(int i) {
        return this.zzc[i + 2];
    }

    private static int zzz(int i) {
        return (i >>> 20) & 255;
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final Object zza() {
        return ((zzmf) this.zzg).zzch();
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzB;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzx = zzx(i);
            long j = iZzx & 1048575;
            switch (zzz(iZzx)) {
                case 0:
                    if (!zzH(obj, obj2, i) || Double.doubleToLongBits(zzop.zzl(obj, j)) != Double.doubleToLongBits(zzop.zzl(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i) || Float.floatToIntBits(zzop.zzj(obj, j)) != Float.floatToIntBits(zzop.zzj(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i) || zzop.zzh(obj, j) != zzop.zzh(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i) || zzop.zzd(obj, j) != zzop.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i) || zzop.zzf(obj, j) != zzop.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzB = zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j));
                    break;
                case 50:
                    zZzB = zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzy = zzy(i) & 1048575;
                    if (zzop.zzd(obj, jZzy) != zzop.zzd(obj2, jZzy) || !zznz.zzB(zzop.zzn(obj, j), zzop.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzB) {
                return false;
            }
        }
        if (!((zzmf) obj).zzc.equals(((zzmf) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzmc) obj).zzb.equals(((zzmc) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final int zzc(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((zzmf) obj).zzc.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzmc) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzx = zzx(i3);
            int i5 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzz) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzop.zzl(obj, j));
                    byte[] bArr = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzop.zzj(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr2 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr3 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr4 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzmp.zzb(zzop.zzh(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zzop.zzn(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzn = zzop.zzn(obj, j);
                    if (objZzn != null) {
                        iHashCode2 = objZzn.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr5 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzop.zzf(obj, j);
                    byte[] bArr6 = zzmp.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzn2 = zzop.zzn(obj, j);
                    if (objZzn2 != null) {
                        iHashCode2 = objZzn2.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzC(obj, j));
                        byte[] bArr7 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzD(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr8 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr9 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr10 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzmp.zzb(zzG(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zzop.zzn(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr11 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr12 = zzmp.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzL(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzop.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzd(Object obj, Object obj2) {
        zzB(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zznz.zzD(this.zzl, obj, obj2);
                if (this.zzh) {
                    zznz.zzC(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzx = zzx(i);
            int i2 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzz) {
                case 0:
                    if (zzJ(obj2, i)) {
                        zzop.zzm(obj, j, zzop.zzl(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 1:
                    if (zzJ(obj2, i)) {
                        zzop.zzk(obj, j, zzop.zzj(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 2:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 3:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 4:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 5:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 6:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 7:
                    if (zzJ(obj2, i)) {
                        zzop.zzi(obj, j, zzop.zzh(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 8:
                    if (zzJ(obj2, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 9:
                    zzn(obj, obj2, i);
                    break;
                case 10:
                    if (zzJ(obj2, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 11:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 12:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 13:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 14:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 15:
                    if (zzJ(obj2, i)) {
                        zzop.zze(obj, j, zzop.zzd(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 16:
                    if (zzJ(obj2, i)) {
                        zzop.zzg(obj, j, zzop.zzf(obj2, j));
                        zzK(obj, i);
                    }
                    break;
                case 17:
                    zzn(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzmo zzmoVarZzg = (zzmo) zzop.zzn(obj, j);
                    zzmo zzmoVar = (zzmo) zzop.zzn(obj2, j);
                    int size = zzmoVarZzg.size();
                    int size2 = zzmoVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzmoVarZzg.zza()) {
                            zzmoVarZzg = zzmoVarZzg.zzg(size2 + size);
                        }
                        zzmoVarZzg.addAll(zzmoVar);
                    }
                    if (size > 0) {
                        zzmoVar = zzmoVarZzg;
                    }
                    zzop.zzo(obj, j, zzmoVar);
                    break;
                case 50:
                    int i4 = zznz.zza;
                    zzop.zzo(obj, j, zznh.zza(zzop.zzn(obj, j), zzop.zzn(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzL(obj2, i3, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzM(obj, i3, i);
                    }
                    break;
                case 60:
                    zzo(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzL(obj2, i3, i)) {
                        zzop.zzo(obj, j, zzop.zzn(obj2, j));
                        zzM(obj, i3, i);
                    }
                    break;
                case 68:
                    zzo(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0396  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v253, types: [int] */
    /* JADX WARN: Type inference failed for: r0v262 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v116, types: [int] */
    /* JADX WARN: Type inference failed for: r1v119, types: [int] */
    /* JADX WARN: Type inference failed for: r1v156 */
    /* JADX WARN: Type inference failed for: r1v159 */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v161 */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v76, types: [int] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v39, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v80, types: [int] */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84, types: [int] */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v40, types: [int] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v47, types: [int] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final int zze(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzz;
        int iZzz2;
        int iZzz3;
        int iZzA;
        int iZzz4;
        int iZzz5;
        int iZzc;
        int iZzz6;
        ?? Zzo;
        int size;
        int iZzz7;
        int iZzB;
        int iZzB2;
        ?? r3;
        int iZzD;
        ?? Zzz;
        ?? Zzz2;
        int iZzx;
        int iZzz8;
        int iZzz9;
        ?? r4;
        ?? r6;
        ?? r1;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i2 = 1048575;
        ?? r2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iZzi = i4 + ((zzmf) obj).zzc.zzi();
                if (!this.zzh) {
                    return iZzi;
                }
                zzoe zzoeVar = ((zzmc) obj).zzb.zza;
                int iZzc2 = zzoeVar.zzc();
                int iZzj = 0;
                for (int i6 = 0; i6 < iZzc2; i6++) {
                    Map.Entry entryZzd = zzoeVar.zzd(i6);
                    iZzj += zzlw.zzj((zzlv) ((zzob) entryZzd).zza(), entryZzd.getValue());
                }
                for (Map.Entry entry : zzoeVar.zze()) {
                    iZzj += zzlw.zzj((zzlv) entry.getKey(), entry.getValue());
                }
                return iZzi + iZzj;
            }
            int iZzx2 = zzx(i3);
            int iZzz10 = zzz(iZzx2);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & i2;
            if (iZzz10 <= 17) {
                if (i9 != i5) {
                    i5 = i9;
                    r1 = i9 == i2 ? z : unsafe.getInt(obj, i9);
                }
                i = i5;
                r16 = r1;
                r5 = 1 << (i8 >>> 20);
            } else {
                r1 = r2;
                i = i5;
                r16 = r2;
                r5 = z;
            }
            int i10 = iZzx2 & i2;
            if (iZzz10 >= zzlx.zzJ.zza()) {
                zzlx.zzW.zza();
            }
            long j = i10;
            switch (iZzz10) {
                case 0:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 1:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 2:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j2);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 3:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j3);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 4:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j4);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 5:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 6:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 7:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz4 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz4 + 1;
                        i4 += Zzz2;
                    }
                    break;
                case 8:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzlh) {
                            iZzz5 = zzlm.zzz(i11);
                            iZzc = ((zzlh) object).zzc();
                            iZzz6 = zzlm.zzz(iZzc);
                            Zzz2 = iZzz5 + iZzz6 + iZzc;
                            i4 += Zzz2;
                        } else {
                            iZzz3 = zzlm.zzz(i11);
                            iZzA = zzlm.zzB((String) object);
                            Zzz2 = iZzz3 + iZzA;
                            i4 += Zzz2;
                        }
                    }
                    break;
                case 9:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzz2 = zznz.zzz(i7, unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
                    }
                    break;
                case 10:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzlh zzlhVar = (zzlh) unsafe.getObject(obj, j);
                        iZzz5 = zzlm.zzz(i7 << 3);
                        iZzc = zzlhVar.zzc();
                        iZzz6 = zzlm.zzz(iZzc);
                        Zzz2 = iZzz5 + iZzz6 + iZzc;
                        i4 += Zzz2;
                    }
                    break;
                case 11:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz(i12);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 12:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(j5);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 13:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 14:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 15:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i13 = unsafe.getInt(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz((i13 >> 31) ^ (i13 + i13));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 16:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA((j6 >> 63) ^ (j6 + j6));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 17:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzz2 = zzlm.zzG(i7, (zznm) unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
                    }
                    break;
                case 18:
                    Zzz2 = zznz.zzy(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 19:
                    Zzz2 = zznz.zzw(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zznz.zza;
                    if (list.size() == 0) {
                        Zzo = z;
                    } else {
                        Zzo = zznz.zzo(list) + (list.size() * zzlm.zzz(i7 << 3));
                    }
                    i4 += Zzo;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zznz.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzp(list2);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zznz.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzs(list3);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 23:
                    Zzz2 = zznz.zzy(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 24:
                    Zzz2 = zznz.zzw(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zznz.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzz2 = z;
                    } else {
                        Zzz2 = size2 * (zzlm.zzz(i7 << 3) + 1);
                    }
                    i4 += Zzz2;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i18 = zznz.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzo = z;
                    } else {
                        int iZzz11 = zzlm.zzz(i7 << 3) * size3;
                        if (r0 instanceof zzmx) {
                            zzmx zzmxVar = (zzmx) r0;
                            for (?? r7 = z; r7 < size3; r7++) {
                                Object objZzc = zzmxVar.zzc();
                                if (objZzc instanceof zzlh) {
                                    Zzo = iZzz11;
                                    int iZzc3 = ((zzlh) objZzc).zzc();
                                    iZzB2 = Zzo + zzlm.zzz(iZzc3) + iZzc3;
                                } else {
                                    Zzo = iZzz11;
                                    iZzB2 = Zzo + zzlm.zzB((String) objZzc);
                                }
                                Zzo = iZzB2;
                            }
                            Zzo = iZzz11;
                        } else {
                            for (?? r8 = z; r8 < size3; r8++) {
                                Object obj2 = r0.get(r8);
                                if (obj2 instanceof zzlh) {
                                    Zzo = iZzz11;
                                    int iZzc4 = ((zzlh) obj2).zzc();
                                    iZzB = Zzo + zzlm.zzz(iZzc4) + iZzc4;
                                } else {
                                    Zzo = iZzz11;
                                    iZzB = Zzo + zzlm.zzB((String) obj2);
                                }
                                Zzo = iZzB;
                            }
                            Zzo = iZzz11;
                        }
                    }
                    i4 += Zzo;
                    break;
                case 27:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp = zzp(i3);
                    int i19 = zznz.zza;
                    int size4 = r9.size();
                    if (size4 == 0) {
                        r3 = z;
                    } else {
                        int iZzz12 = zzlm.zzz(i7 << 3) * size4;
                        for (?? r10 = z; r10 < size4; r10++) {
                            Object obj3 = r9.get(r10);
                            if (obj3 instanceof zzmw) {
                                r3 = iZzz12;
                                int iZzb = ((zzmw) obj3).zzb();
                                iZzD = (r3 == true ? 1 : 0) + zzlm.zzz(iZzb) + iZzb;
                            } else {
                                r3 = iZzz12;
                                iZzD = (r3 == true ? 1 : 0) + zzlm.zzD((zznm) obj3, zznxVarZzp);
                            }
                            r3 = iZzD;
                        }
                        r3 = iZzz12;
                    }
                    i4 += r3;
                    break;
                case 28:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    int i20 = zznz.zza;
                    int size5 = r11.size();
                    if (size5 == 0) {
                        Zzz = z;
                    } else {
                        Zzz = size5 * zzlm.zzz(i7 << 3);
                        for (?? r12 = z; r12 < r11.size(); r12++) {
                            int iZzc5 = ((zzlh) r11.get(r12)).zzc();
                            Zzz += zzlm.zzz(iZzc5) + iZzc5;
                        }
                    }
                    i4 += Zzz;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zznz.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzt(list5);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i22 = zznz.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzr(list6);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 31:
                    Zzz2 = zznz.zzw(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 32:
                    Zzz2 = zznz.zzy(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzz2;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zznz.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzu(list7);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zznz.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzz2 = z;
                    } else {
                        iZzz3 = zznz.zzq(list8);
                        iZzz7 = zzlm.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzz2 = iZzz3 + iZzA;
                    }
                    i4 += Zzz2;
                    break;
                case 35:
                    iZzx = zznz.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 36:
                    iZzx = zznz.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 37:
                    iZzx = zznz.zzo((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 38:
                    iZzx = zznz.zzp((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 39:
                    iZzx = zznz.zzs((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 40:
                    iZzx = zznz.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 41:
                    iZzx = zznz.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zznz.zza;
                    iZzx = list9.size();
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 43:
                    iZzx = zznz.zzt((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 44:
                    iZzx = zznz.zzr((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 45:
                    iZzx = zznz.zzv((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 46:
                    iZzx = zznz.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 47:
                    iZzx = zznz.zzu((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 48:
                    iZzx = zznz.zzq((List) unsafe.getObject(obj, j));
                    if (iZzx > 0) {
                        iZzz8 = zzlm.zzz(i7 << 3);
                        iZzz9 = zzlm.zzz(iZzx);
                        Zzz = iZzz8 + iZzz9 + iZzx;
                        i4 += Zzz;
                    }
                    break;
                case 49:
                    ?? r13 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp2 = zzp(i3);
                    int i26 = zznz.zza;
                    int size6 = r13.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        while (r6 < size6) {
                            r6 = z2;
                            int iZzG = zzlm.zzG(i7, (zznm) r13.get(r6), zznxVarZzp2);
                            r6++;
                            r4 = (r4 == true ? 1 : 0) + iZzG;
                        }
                        r6 = z2;
                    }
                    i4 += r4;
                    break;
                case 50:
                    zzng zzngVar = (zzng) unsafe.getObject(obj, j);
                    zznf zznfVar = (zznf) zzq(i3);
                    if (zzngVar.isEmpty()) {
                        Zzo = z;
                    } else {
                        Zzo = z;
                        for (Map.Entry entry2 : zzngVar.entrySet()) {
                            Zzo += zznfVar.zzd(i7, entry2.getKey(), entry2.getValue());
                        }
                    }
                    i4 += Zzo;
                    break;
                case 51:
                    if (zzL(obj, i7, i3)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 52:
                    if (zzL(obj, i7, i3)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 53:
                    if (zzL(obj, i7, i3)) {
                        long jZzF = zzF(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzF);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 54:
                    if (zzL(obj, i7, i3)) {
                        long jZzF2 = zzF(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzF2);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 55:
                    if (zzL(obj, i7, i3)) {
                        long jZzE = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzE);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 56:
                    if (zzL(obj, i7, i3)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 57:
                    if (zzL(obj, i7, i3)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 58:
                    if (zzL(obj, i7, i3)) {
                        iZzz4 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz4 + 1;
                        i4 += Zzz2;
                    }
                    break;
                case 59:
                    if (zzL(obj, i7, i3)) {
                        int i27 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzlh) {
                            iZzz5 = zzlm.zzz(i27);
                            iZzc = ((zzlh) object2).zzc();
                            iZzz6 = zzlm.zzz(iZzc);
                            Zzz2 = iZzz5 + iZzz6 + iZzc;
                            i4 += Zzz2;
                        } else {
                            iZzz3 = zzlm.zzz(i27);
                            iZzA = zzlm.zzB((String) object2);
                            Zzz2 = iZzz3 + iZzA;
                            i4 += Zzz2;
                        }
                    }
                    break;
                case 60:
                    if (zzL(obj, i7, i3)) {
                        Zzz2 = zznz.zzz(i7, unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
                    }
                    break;
                case 61:
                    if (zzL(obj, i7, i3)) {
                        zzlh zzlhVar2 = (zzlh) unsafe.getObject(obj, j);
                        iZzz5 = zzlm.zzz(i7 << 3);
                        iZzc = zzlhVar2.zzc();
                        iZzz6 = zzlm.zzz(iZzc);
                        Zzz2 = iZzz5 + iZzz6 + iZzc;
                        i4 += Zzz2;
                    }
                    break;
                case 62:
                    if (zzL(obj, i7, i3)) {
                        int iZzE = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz(iZzE);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 63:
                    if (zzL(obj, i7, i3)) {
                        long jZzE2 = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA(jZzE2);
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 64:
                    if (zzL(obj, i7, i3)) {
                        iZzz2 = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz2 + 4;
                        i4 += Zzz2;
                    }
                    break;
                case 65:
                    if (zzL(obj, i7, i3)) {
                        iZzz = zzlm.zzz(i7 << 3);
                        Zzz2 = iZzz + 8;
                        i4 += Zzz2;
                    }
                    break;
                case 66:
                    if (zzL(obj, i7, i3)) {
                        int iZzE2 = zzE(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzz((iZzE2 >> 31) ^ (iZzE2 + iZzE2));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 67:
                    if (zzL(obj, i7, i3)) {
                        long jZzF3 = zzF(obj, j);
                        iZzz3 = zzlm.zzz(i7 << 3);
                        iZzA = zzlm.zzA((jZzF3 >> 63) ^ (jZzF3 + jZzF3));
                        Zzz2 = iZzz3 + iZzA;
                        i4 += Zzz2;
                    }
                    break;
                case 68:
                    if (zzL(obj, i7, i3)) {
                        Zzz2 = zzlm.zzG(i7, (zznm) unsafe.getObject(obj, j), zzp(i3));
                        i4 += Zzz2;
                    }
                    break;
            }
            i3 += 3;
            i5 = i;
            r2 = r16;
            z = false;
            i2 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzf(Object obj, zzov zzovVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        int i3;
        Map.Entry entry2;
        if (this.zzh) {
            zzlw zzlwVar = ((zzmc) obj).zzb;
            if (zzlwVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzlwVar.zzc().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr.length) {
            int iZzx = zzx(i7);
            int iZzz = zzz(iZzx);
            int i8 = iArr[i7];
            if (iZzz <= 17) {
                int i9 = iArr[i7 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i9 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iZzx & i4;
            switch (iZzz) {
                case 0:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzf(i8, zzop.zzl(obj, j));
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 1:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zze(i8, zzop.zzj(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 2:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzc(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 3:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzh(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 4:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzi(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 5:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzj(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 6:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzk(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 7:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzl(i8, zzop.zzh(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 8:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzP(i8, unsafe.getObject(obj, j), zzovVar);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 9:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzr(i8, unsafe.getObject(obj, j), zzp(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 10:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzn(i8, (zzlh) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 11:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzo(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 12:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzg(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 13:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzb(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 14:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzd(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 15:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzp(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 16:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzq(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 17:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzovVar.zzs(i8, unsafe.getObject(obj, j), zzp(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 18:
                    zznz.zza(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 19:
                    zznz.zzb(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 20:
                    zznz.zzc(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 21:
                    zznz.zzd(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 22:
                    zznz.zzh(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 23:
                    zznz.zzf(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 24:
                    zznz.zzk(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 25:
                    zznz.zzn(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 26:
                    int i11 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zznz.zza;
                    if (list != null && !list.isEmpty()) {
                        zzovVar.zzF(i11, list);
                    }
                    break;
                case 27:
                    int i13 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp = zzp(i7);
                    int i14 = zznz.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzln) zzovVar).zzr(i13, list2.get(i15), zznxVarZzp);
                        }
                    }
                    break;
                case 28:
                    int i16 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zznz.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzovVar.zzG(i16, list3);
                    }
                    break;
                case 29:
                    zznz.zzi(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 30:
                    zznz.zzm(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 31:
                    zznz.zzl(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 32:
                    zznz.zzg(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 33:
                    zznz.zzj(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 34:
                    zznz.zze(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, false);
                    break;
                case 35:
                    zznz.zza(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 36:
                    zznz.zzb(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 37:
                    zznz.zzc(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 38:
                    zznz.zzd(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 39:
                    zznz.zzh(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 40:
                    zznz.zzf(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 41:
                    zznz.zzk(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 42:
                    zznz.zzn(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 43:
                    zznz.zzi(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 44:
                    zznz.zzm(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 45:
                    zznz.zzl(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 46:
                    zznz.zzg(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 47:
                    zznz.zzj(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 48:
                    zznz.zze(iArr[i7], (List) unsafe.getObject(obj, j), zzovVar, true);
                    break;
                case 49:
                    int i18 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zznx zznxVarZzp2 = zzp(i7);
                    int i19 = zznz.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzln) zzovVar).zzs(i18, list4.get(i20), zznxVarZzp2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzovVar.zzM(i8, ((zznf) zzq(i7)).zze(), (zzng) object);
                    }
                    break;
                case 51:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzf(i8, zzC(obj, j));
                    }
                    break;
                case 52:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zze(i8, zzD(obj, j));
                    }
                    break;
                case 53:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzc(i8, zzF(obj, j));
                    }
                    break;
                case 54:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzh(i8, zzF(obj, j));
                    }
                    break;
                case 55:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzi(i8, zzE(obj, j));
                    }
                    break;
                case 56:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzj(i8, zzF(obj, j));
                    }
                    break;
                case 57:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzk(i8, zzE(obj, j));
                    }
                    break;
                case 58:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzl(i8, zzG(obj, j));
                    }
                    break;
                case 59:
                    if (zzL(obj, i8, i7)) {
                        zzP(i8, unsafe.getObject(obj, j), zzovVar);
                    }
                    break;
                case 60:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzr(i8, unsafe.getObject(obj, j), zzp(i7));
                    }
                    break;
                case 61:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzn(i8, (zzlh) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzo(i8, zzE(obj, j));
                    }
                    break;
                case 63:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzg(i8, zzE(obj, j));
                    }
                    break;
                case 64:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzb(i8, zzE(obj, j));
                    }
                    break;
                case 65:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzd(i8, zzF(obj, j));
                    }
                    break;
                case 66:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzp(i8, zzE(obj, j));
                    }
                    break;
                case 67:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzq(i8, zzF(obj, j));
                    }
                    break;
                case 68:
                    if (zzL(obj, i8, i7)) {
                        zzovVar.zzs(i8, unsafe.getObject(obj, j), zzp(i7));
                    }
                    break;
            }
            entry2 = entry;
            i7 += 3;
            i5 = i;
            entry = entry2;
            i6 = i2;
            i4 = 1048575;
        }
        Map.Entry entry3 = entry;
        if (entry3 != null) {
            throw null;
        }
        ((zzmf) obj).zzc.zzg(zzovVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027b  */
    /* JADX WARN: Code duplicated, block: B:104:0x029b  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:117:0x0309  */
    /* JADX WARN: Code duplicated, block: B:119:0x030f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0312  */
    /* JADX WARN: Code duplicated, block: B:124:0x0348  */
    /* JADX WARN: Code duplicated, block: B:126:0x035a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0369  */
    /* JADX WARN: Code duplicated, block: B:130:0x037a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0380  */
    /* JADX WARN: Code duplicated, block: B:134:0x0383  */
    /* JADX WARN: Code duplicated, block: B:136:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:138:0x03aa A[LOOP:3: B:135:0x03a0->B:138:0x03aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:144:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:146:0x03db  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e8 A[LOOP:4: B:147:0x03e6->B:148:0x03e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x03ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0401  */
    /* JADX WARN: Code duplicated, block: B:156:0x0414  */
    /* JADX WARN: Code duplicated, block: B:158:0x041c A[LOOP:5: B:155:0x0412->B:158:0x041c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x042a  */
    /* JADX WARN: Code duplicated, block: B:161:0x042f  */
    /* JADX WARN: Code duplicated, block: B:163:0x043c A[LOOP:6: B:162:0x043a->B:163:0x043c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x0454 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0456  */
    /* JADX WARN: Code duplicated, block: B:171:0x0469  */
    /* JADX WARN: Code duplicated, block: B:173:0x0471 A[LOOP:7: B:170:0x0467->B:173:0x0471, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:174:0x047f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0484  */
    /* JADX WARN: Code duplicated, block: B:177:0x0489 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x048b  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:186:0x04c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:189:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:193:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:194:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:197:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:200:0x0515  */
    /* JADX WARN: Code duplicated, block: B:203:0x0526  */
    /* JADX WARN: Code duplicated, block: B:205:0x052f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0538  */
    /* JADX WARN: Code duplicated, block: B:209:0x0540  */
    /* JADX WARN: Code duplicated, block: B:211:0x0544 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x0546  */
    /* JADX WARN: Code duplicated, block: B:213:0x054c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0556  */
    /* JADX WARN: Code duplicated, block: B:218:0x055e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0566  */
    /* JADX WARN: Code duplicated, block: B:222:0x056a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x059a  */
    /* JADX WARN: Code duplicated, block: B:235:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:237:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:238:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:239:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:241:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:243:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:245:0x05ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:247:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:250:0x0601  */
    /* JADX WARN: Code duplicated, block: B:252:0x0609  */
    /* JADX WARN: Code duplicated, block: B:254:0x0611 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x0631  */
    /* JADX WARN: Code duplicated, block: B:264:0x063b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x063d  */
    /* JADX WARN: Code duplicated, block: B:266:0x0641  */
    /* JADX WARN: Code duplicated, block: B:268:0x0649  */
    /* JADX WARN: Code duplicated, block: B:271:0x0659  */
    /* JADX WARN: Code duplicated, block: B:273:0x0661  */
    /* JADX WARN: Code duplicated, block: B:275:0x0669 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x0677  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:288:0x06a0 A[PHI: r7 r8 r13 r15 r29
      0x06a0: PHI (r7v38 java.lang.String) = 
      (r7v32 java.lang.String)
      (r7v34 java.lang.String)
      (r7v35 java.lang.String)
      (r7v37 java.lang.String)
      (r7v40 java.lang.String)
     binds: [B:359:0x07e0, B:350:0x07ac, B:330:0x0748, B:302:0x06d7, B:240:0x05d7] A[DONT_GENERATE, DONT_INLINE]
      0x06a0: PHI (r8v30 com.google.android.gms.internal.measurement.zznp<T>) = 
      (r8v25 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v26 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v27 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v29 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v32 com.google.android.gms.internal.measurement.zznp<T>)
     binds: [B:359:0x07e0, B:350:0x07ac, B:330:0x0748, B:302:0x06d7, B:240:0x05d7] A[DONT_GENERATE, DONT_INLINE]
      0x06a0: PHI (r13v22 int) = (r13v17 int), (r13v18 int), (r13v19 int), (r13v21 int), (r13v24 int) binds: [B:359:0x07e0, B:350:0x07ac, B:330:0x0748, B:302:0x06d7, B:240:0x05d7] A[DONT_GENERATE, DONT_INLINE]
      0x06a0: PHI (r15v44 int) = (r15v39 int), (r15v40 int), (r15v41 int), (r15v43 int), (r15v46 int) binds: [B:359:0x07e0, B:350:0x07ac, B:330:0x0748, B:302:0x06d7, B:240:0x05d7] A[DONT_GENERATE, DONT_INLINE]
      0x06a0: PHI (r29v10 sun.misc.Unsafe) = 
      (r29v5 sun.misc.Unsafe)
      (r29v6 sun.misc.Unsafe)
      (r29v7 sun.misc.Unsafe)
      (r29v9 sun.misc.Unsafe)
      (r29v12 sun.misc.Unsafe)
     binds: [B:359:0x07e0, B:350:0x07ac, B:330:0x0748, B:302:0x06d7, B:240:0x05d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:289:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:291:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:293:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:295:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:302:0x06d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:303:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:305:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:306:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:309:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:311:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:313:0x0701  */
    /* JADX WARN: Code duplicated, block: B:314:0x0703  */
    /* JADX WARN: Code duplicated, block: B:316:0x0708  */
    /* JADX WARN: Code duplicated, block: B:318:0x0713  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0722  */
    /* JADX WARN: Code duplicated, block: B:322:0x072e A[LOOP:15: B:321:0x072c->B:322:0x072e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x0747  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:331:0x074a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0759  */
    /* JADX WARN: Code duplicated, block: B:335:0x0761 A[LOOP:16: B:332:0x0757->B:335:0x0761, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:336:0x076b  */
    /* JADX WARN: Code duplicated, block: B:338:0x0776  */
    /* JADX WARN: Code duplicated, block: B:340:0x0785  */
    /* JADX WARN: Code duplicated, block: B:342:0x0791 A[LOOP:17: B:341:0x078f->B:342:0x0791, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:349:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:351:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:353:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:355:0x07c5 A[LOOP:18: B:352:0x07bb->B:355:0x07c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:356:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:358:0x07da  */
    /* JADX WARN: Code duplicated, block: B:359:0x07e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:360:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:361:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:363:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:365:0x080a A[LOOP:19: B:364:0x0808->B:365:0x080a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:370:0x081e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:371:0x0820  */
    /* JADX WARN: Code duplicated, block: B:373:0x082f  */
    /* JADX WARN: Code duplicated, block: B:375:0x0837 A[LOOP:20: B:372:0x082d->B:375:0x0837, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:376:0x0841  */
    /* JADX WARN: Code duplicated, block: B:378:0x084c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:380:0x085b  */
    /* JADX WARN: Code duplicated, block: B:382:0x0867 A[LOOP:21: B:381:0x0865->B:382:0x0867, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:389:0x0885  */
    /* JADX WARN: Code duplicated, block: B:391:0x0888  */
    /* JADX WARN: Code duplicated, block: B:393:0x089b  */
    /* JADX WARN: Code duplicated, block: B:395:0x08a3 A[LOOP:22: B:392:0x0899->B:395:0x08a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:396:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:398:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:400:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:402:0x08d7 A[LOOP:23: B:401:0x08d5->B:402:0x08d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:409:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:411:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:413:0x090a  */
    /* JADX WARN: Code duplicated, block: B:415:0x0912 A[LOOP:24: B:412:0x0908->B:415:0x0912, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:416:0x0920 A[PHI: r1 r8 r13 r15 r28 r29
      0x0920: PHI (r1v80 java.lang.String) = 
      (r1v21 java.lang.String)
      (r1v22 java.lang.String)
      (r1v23 java.lang.String)
      (r1v54 java.lang.String)
      (r21v0 java.lang.String)
      (r1v81 java.lang.String)
     binds: [B:410:0x08f5, B:390:0x0886, B:370:0x081e, B:288:0x06a0, B:204:0x052b, B:143:0x03d2] A[DONT_GENERATE, DONT_INLINE]
      0x0920: PHI (r8v38 com.google.android.gms.internal.measurement.zznp<T>) = 
      (r8v22 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v23 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v24 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v30 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v36 com.google.android.gms.internal.measurement.zznp<T>)
      (r8v39 com.google.android.gms.internal.measurement.zznp<T>)
     binds: [B:410:0x08f5, B:390:0x0886, B:370:0x081e, B:288:0x06a0, B:204:0x052b, B:143:0x03d2] A[DONT_GENERATE, DONT_INLINE]
      0x0920: PHI (r13v44 int) = (r13v14 int), (r13v15 int), (r13v16 int), (r13v22 int), (r8v10 int), (r8v10 int) binds: [B:410:0x08f5, B:390:0x0886, B:370:0x081e, B:288:0x06a0, B:204:0x052b, B:143:0x03d2] A[DONT_GENERATE, DONT_INLINE]
      0x0920: PHI (r15v54 int) = (r15v36 int), (r15v37 int), (r15v38 int), (r15v44 int), (r15v49 int), (r15v55 int) binds: [B:410:0x08f5, B:390:0x0886, B:370:0x081e, B:288:0x06a0, B:204:0x052b, B:143:0x03d2] A[DONT_GENERATE, DONT_INLINE]
      0x0920: PHI (r28v11 int) = (r28v1 int), (r28v1 int), (r28v1 int), (r28v1 int), (r28v6 int), (r28v12 int) binds: [B:410:0x08f5, B:390:0x0886, B:370:0x081e, B:288:0x06a0, B:204:0x052b, B:143:0x03d2] A[DONT_GENERATE, DONT_INLINE]
      0x0920: PHI (r29v23 sun.misc.Unsafe) = 
      (r29v2 sun.misc.Unsafe)
      (r29v3 sun.misc.Unsafe)
      (r29v4 sun.misc.Unsafe)
      (r29v10 sun.misc.Unsafe)
      (r29v15 sun.misc.Unsafe)
      (r29v24 sun.misc.Unsafe)
     binds: [B:410:0x08f5, B:390:0x0886, B:370:0x081e, B:288:0x06a0, B:204:0x052b, B:143:0x03d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:420:0x093e  */
    /* JADX WARN: Code duplicated, block: B:422:0x0951  */
    /* JADX WARN: Code duplicated, block: B:424:0x0954  */
    /* JADX WARN: Code duplicated, block: B:426:0x0967  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:466:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:468:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:469:0x0acb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:471:0x0ad8  */
    /* JADX WARN: Code duplicated, block: B:473:0x0ae2  */
    /* JADX WARN: Code duplicated, block: B:475:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:477:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:479:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:481:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:485:0x0b46  */
    /* JADX WARN: Code duplicated, block: B:490:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:492:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:495:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:497:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0124  */
    /* JADX WARN: Code duplicated, block: B:500:0x0bc3  */
    /* JADX WARN: Code duplicated, block: B:502:0x0bcb  */
    /* JADX WARN: Code duplicated, block: B:503:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:513:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:515:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:517:0x0c17  */
    /* JADX WARN: Code duplicated, block: B:518:0x0c19  */
    /* JADX WARN: Code duplicated, block: B:521:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:523:0x0c38  */
    /* JADX WARN: Code duplicated, block: B:524:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:526:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:527:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:529:0x0c7b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0140  */
    /* JADX WARN: Code duplicated, block: B:530:0x0c8d  */
    /* JADX WARN: Code duplicated, block: B:532:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:533:0x0cb0  */
    /* JADX WARN: Code duplicated, block: B:535:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:536:0x0cd7  */
    /* JADX WARN: Code duplicated, block: B:538:0x0ce8  */
    /* JADX WARN: Code duplicated, block: B:539:0x0cfe A[PHI: r0 r5 r10 r14 r15 r20 r21
      0x0cfe: PHI (r0v43 java.lang.Object) = 
      (r0v15 java.lang.Object)
      (r0v16 java.lang.Object)
      (r0v17 java.lang.Object)
      (r0v18 java.lang.Object)
      (r0v19 java.lang.Object)
      (r0v20 java.lang.Object)
      (r0v22 java.lang.Object)
      (r0v27 java.lang.Object)
      (r0v33 java.lang.Object)
      (r0v44 java.lang.Object)
     binds: [B:537:0x0ce6, B:534:0x0cbf, B:531:0x0c9b, B:528:0x0c79, B:525:0x0c58, B:522:0x0c36, B:514:0x0c0a, B:494:0x0b85, B:478:0x0b21, B:465:0x0a96] A[DONT_GENERATE, DONT_INLINE]
      0x0cfe: PHI (r5v41 int) = 
      (r5v13 int)
      (r5v14 int)
      (r5v15 int)
      (r5v16 int)
      (r5v17 int)
      (r5v18 int)
      (r5v20 int)
      (r5v26 int)
      (r5v35 int)
      (r26v1 int)
     binds: [B:537:0x0ce6, B:534:0x0cbf, B:531:0x0c9b, B:528:0x0c79, B:525:0x0c58, B:522:0x0c36, B:514:0x0c0a, B:494:0x0b85, B:478:0x0b21, B:465:0x0a96] A[DONT_GENERATE, DONT_INLINE]
      0x0cfe: PHI (r10v37 com.google.android.gms.internal.measurement.zznp<T>) = 
      (r10v11 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v12 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v13 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v14 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v15 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v16 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v18 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v22 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v28 com.google.android.gms.internal.measurement.zznp<T>)
      (r10v38 com.google.android.gms.internal.measurement.zznp<T>)
     binds: [B:537:0x0ce6, B:534:0x0cbf, B:531:0x0c9b, B:528:0x0c79, B:525:0x0c58, B:522:0x0c36, B:514:0x0c0a, B:494:0x0b85, B:478:0x0b21, B:465:0x0a96] A[DONT_GENERATE, DONT_INLINE]
      0x0cfe: PHI (r14v37 int) = 
      (r14v12 int)
      (r14v13 int)
      (r14v14 int)
      (r14v15 int)
      (r14v16 int)
      (r14v17 int)
      (r14v19 int)
      (r14v23 int)
      (r14v29 int)
      (r14v38 int)
     binds: [B:537:0x0ce6, B:534:0x0cbf, B:531:0x0c9b, B:528:0x0c79, B:525:0x0c58, B:522:0x0c36, B:514:0x0c0a, B:494:0x0b85, B:478:0x0b21, B:465:0x0a96] A[DONT_GENERATE, DONT_INLINE]
      0x0cfe: PHI (r15v33 sun.misc.Unsafe) = 
      (r15v14 sun.misc.Unsafe)
      (r15v15 sun.misc.Unsafe)
      (r15v16 sun.misc.Unsafe)
      (r15v17 sun.misc.Unsafe)
      (r15v18 sun.misc.Unsafe)
      (r15v19 sun.misc.Unsafe)
      (r15v21 sun.misc.Unsafe)
      (r15v25 sun.misc.Unsafe)
      (r15v29 sun.misc.Unsafe)
      (r15v34 sun.misc.Unsafe)
     binds: [B:537:0x0ce6, B:534:0x0cbf, B:531:0x0c9b, B:528:0x0c79, B:525:0x0c58, B:522:0x0c36, B:514:0x0c0a, B:494:0x0b85, B:478:0x0b21, B:465:0x0a96] A[DONT_GENERATE, DONT_INLINE]
      0x0cfe: PHI (r20v31 java.lang.String) = 
      (r20v6 java.lang.String)
      (r20v7 java.lang.String)
      (r20v8 java.lang.String)
      (r20v9 java.lang.String)
      (r20v10 java.lang.String)
      (r20v11 java.lang.String)
      (r20v13 java.lang.String)
      (r20v17 java.lang.String)
      (r20v23 java.lang.String)
      (r20v32 java.lang.String)
     binds: [B:537:0x0ce6, B:534:0x0cbf, B:531:0x0c9b, B:528:0x0c79, B:525:0x0c58, B:522:0x0c36, B:514:0x0c0a, B:494:0x0b85, B:478:0x0b21, B:465:0x0a96] A[DONT_GENERATE, DONT_INLINE]
      0x0cfe: PHI (r21v21 int) = 
      (r21v2 int)
      (r21v3 int)
      (r21v4 int)
      (r21v5 int)
      (r21v6 int)
      (r21v7 int)
      (r21v9 int)
      (r21v14 int)
      (r21v16 int)
      (r11v11 int)
     binds: [B:537:0x0ce6, B:534:0x0cbf, B:531:0x0c9b, B:528:0x0c79, B:525:0x0c58, B:522:0x0c36, B:514:0x0c0a, B:494:0x0b85, B:478:0x0b21, B:465:0x0a96] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:541:0x0d01  */
    /* JADX WARN: Code duplicated, block: B:543:0x0d10  */
    /* JADX WARN: Code duplicated, block: B:550:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:552:0x0d31  */
    /* JADX WARN: Code duplicated, block: B:554:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:557:0x0d4f  */
    /* JADX WARN: Code duplicated, block: B:603:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x044e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x0592 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x058c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0580 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x057a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x062b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0622 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x069a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0692 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x068c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0684 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:630:0x06d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x0741 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x073b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x07a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x079f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0818 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x087f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x0879 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x08ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x08e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x017a  */
    /* JADX WARN: Code duplicated, block: B:640:0x0923 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0d4c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x0931 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x0a7a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x0a65 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0194  */
    /* JADX WARN: Code duplicated, block: B:681:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x050d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x04f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x0588 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0572 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x056c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:705:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x0617 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x0613 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x066f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x066b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:0x06ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:0x0921 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:0x0921 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:741:0x0921 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01de  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202  */
    /* JADX WARN: Code duplicated, block: B:88:0x021a  */
    /* JADX WARN: Code duplicated, block: B:89:0x021c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0222  */
    /* JADX WARN: Code duplicated, block: B:94:0x023c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0262  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r4v107 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.measurement.zzoj] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    public final int zzh(Object obj, byte[] bArr, int i, int i2, int i3, zzkw zzkwVar) throws IOException {
        zznp<T> zznpVar;
        String str;
        int i4;
        Unsafe unsafe;
        zzmk zzmkVarZzr;
        int iZzb;
        int i5;
        int iZzN;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        zzlr zzlrVar;
        zznm zznmVar;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        boolean z;
        int iZzz;
        String str2;
        long j;
        int i14;
        int i15;
        int i16;
        int i17;
        Unsafe unsafe2;
        int i18;
        String str3;
        int i19;
        zznp<T> zznpVar2;
        long j2;
        int iZza;
        int iZzc;
        boolean z2;
        int i20;
        int i21;
        Unsafe unsafe3;
        int iZzg;
        int i22;
        zzmk zzmkVarZzr2;
        int iZza2;
        Unsafe unsafe4;
        Unsafe unsafe5;
        Object object;
        int i23;
        int i24;
        int i25;
        zzng zzngVar;
        Unsafe unsafe6;
        Object obj2;
        int i26;
        long j3;
        zzmo zzmoVarZzg;
        zzmo zzmoVar;
        int i27;
        Unsafe unsafe7;
        zznp<T> zznpVar3;
        zzlo zzloVar;
        int iZza3;
        zzlo zzloVar2;
        int i28;
        int i29;
        zzly zzlyVar;
        int iZza4;
        zzly zzlyVar2;
        int i30;
        int i31;
        zzna zznaVar;
        int iZza5;
        zzna zznaVar2;
        int i32;
        String str4;
        int iZzm;
        zzna zznaVar3;
        int iZza6;
        zzna zznaVar4;
        int i33;
        int i34;
        zzmg zzmgVar;
        int iZza7;
        zzmg zzmgVar2;
        int i35;
        int i36;
        zzky zzkyVar;
        boolean z3;
        int iZza8;
        boolean z4;
        zzky zzkyVar2;
        int i37;
        boolean z5;
        int i38;
        int i39;
        int iZza9;
        int i40;
        int i41;
        int i42;
        Object obj3;
        int iZza10;
        int i43;
        int iZza11;
        int i44;
        int iZza12;
        int i45;
        int iZzl;
        zzmk zzmkVarZzr3;
        zzoi zzoiVar;
        int i46;
        int i47;
        Iterator it;
        Object objZzE;
        int iIntValue;
        int size;
        Object objZzE2;
        int i48;
        int i49;
        Integer num;
        int iIntValue2;
        int i50;
        zzmg zzmgVar3;
        int iZza13;
        zzmg zzmgVar4;
        int i51;
        zzna zznaVar5;
        int iZza14;
        zzna zznaVar6;
        int i52;
        int i53;
        zznx zznxVarZzp;
        int i54;
        int iZza15;
        zzmo zzmoVarZzg2;
        int size2;
        int i55;
        int i56;
        int i57;
        int i58;
        int i59;
        int i60;
        int i61;
        int i62;
        int iZzc2;
        boolean z6;
        int i63;
        int i64;
        zznp<T> zznpVar4 = this;
        Object obj4 = obj;
        int i65 = i2;
        int i66 = i3;
        zzB(obj);
        Unsafe unsafe8 = zzb;
        int iZzo = i;
        int i67 = -1;
        int i68 = 0;
        int i69 = 0;
        int i70 = 0;
        int i71 = 1048575;
        while (true) {
            if (iZzo < i65) {
                int i72 = iZzo + 1;
                int i73 = bArr[iZzo];
                if (i73 < 0) {
                    iZzb = zzkx.zzb(i73, bArr, i72, zzkwVar);
                    i69 = zzkwVar.zza;
                } else {
                    i69 = i73;
                    iZzb = i72;
                }
                i67 = (i69 == true ? 1 : 0) >>> 3;
                if (i67 > i67) {
                    iZzN = (i67 < zznpVar4.zze || i67 > zznpVar4.zzf) ? -1 : zznpVar4.zzN(i67, i68 / 3);
                } else {
                    if (i67 < zznpVar4.zze || i67 > zznpVar4.zzf) {
                        i5 = -1;
                        iZzN = -1;
                    } else {
                        iZzN = zznpVar4.zzN(i67, 0);
                    }
                    if (iZzN == i5) {
                        zznpVar = zznpVar4;
                        i6 = iZzb;
                        i7 = i70;
                        i8 = i71;
                        str = "Failed to parse the message.";
                        i4 = i66;
                        unsafe = unsafe8;
                        i9 = 0;
                    } else {
                        i11 = (i69 == true ? 1 : 0) & 7;
                        iArr = zznpVar4.zzc;
                        i12 = iZzb;
                        i13 = iArr[iZzN + 1];
                        z = i69 == true ? 1 : 0;
                        iZzz = zzz(i13);
                        str2 = "Failed to parse the message.";
                        j = i13 & 1048575;
                        if (iZzz <= 17) {
                            int i74 = iArr[iZzN + 2];
                            i56 = 1 << (i74 >>> 20);
                            i57 = 1048575;
                            i58 = i74 & 1048575;
                            if (i58 != i71) {
                                if (i71 != 1048575) {
                                    unsafe8.putInt(obj4, i71, i70);
                                    i57 = 1048575;
                                }
                                if (i58 == i57) {
                                    i70 = 0;
                                } else {
                                    i70 = unsafe8.getInt(obj4, i58);
                                }
                                i59 = i58;
                            } else {
                                i59 = i71;
                            }
                            switch (iZzz) {
                                case 0:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 1) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        iZzo = i61 + 8;
                                        i70 |= i56;
                                        zzop.zzm(obj4, j, Double.longBitsToDouble(zzkx.zze(bArr, i61)));
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 1:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 5) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        iZzo = i61 + 4;
                                        i70 |= i56;
                                        zzop.zzk(obj4, j, Float.intBitsToFloat(zzkx.zzd(bArr, i61)));
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 0) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        i62 = i56 | i70;
                                        iZzc2 = zzkx.zzc(bArr, i61, zzkwVar);
                                        unsafe8.putLong(obj, j, zzkwVar.zzb);
                                        i69 = i60;
                                        i68 = i9;
                                        i70 = i62;
                                        iZzo = iZzc2;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 0) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        i70 |= i56;
                                        iZzo = zzkx.zza(bArr, i61, zzkwVar);
                                        unsafe8.putInt(obj4, j, zzkwVar.zza);
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 1) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        iZzc2 = i61 + 8;
                                        i62 = i56 | i70;
                                        unsafe8.putLong(obj, j, zzkx.zze(bArr, i61));
                                        i69 = i60;
                                        i68 = i9;
                                        i70 = i62;
                                        iZzo = iZzc2;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 5) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        iZzo = i61 + 4;
                                        i70 |= i56;
                                        unsafe8.putInt(obj4, j, zzkx.zzd(bArr, i61));
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 7:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 0) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        i70 |= i56;
                                        iZzo = zzkx.zzc(bArr, i61, zzkwVar);
                                        if (zzkwVar.zzb != 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        zzop.zzi(obj4, j, z6);
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 8:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 2) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        if ((i13 & 536870912) != 0) {
                                            i70 |= i56;
                                            iZzo = zzkx.zzf(bArr, i61, zzkwVar);
                                        } else {
                                            iZzo = zzkx.zza(bArr, i61, zzkwVar);
                                            i63 = zzkwVar.zza;
                                            if (i63 >= 0) {
                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i75 = i70 | i56;
                                            if (i63 == 0) {
                                                zzkwVar.zzc = "";
                                            } else {
                                                zzkwVar.zzc = new String(bArr, iZzo, i63, zzmp.zza);
                                                iZzo += i63;
                                            }
                                            i70 = i75;
                                        }
                                        unsafe8.putObject(obj4, j, zzkwVar.zzc);
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 9:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 2) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        int i76 = i70 | i56;
                                        Object objZzs = zznpVar4.zzs(obj4, i9);
                                        iZzo = zzkx.zzj(objZzs, zznpVar4.zzp(i9), bArr, i61, i2, zzkwVar);
                                        zznpVar4.zzt(obj4, i9, objZzs);
                                        i70 = i76;
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 10:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 2) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        i70 |= i56;
                                        iZzo = zzkx.zzg(bArr, i61, zzkwVar);
                                        unsafe8.putObject(obj4, j, zzkwVar.zzc);
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 12:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 0) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        int iZza16 = zzkx.zza(bArr, i61, zzkwVar);
                                        i64 = zzkwVar.zza;
                                        zzmk zzmkVarZzr4 = zznpVar4.zzr(i9);
                                        if ((i13 & Integer.MIN_VALUE) != 0 || zzmkVarZzr4 == null || zzmkVarZzr4.zza(i64)) {
                                            i70 |= i56;
                                            unsafe8.putInt(obj4, j, i64);
                                        } else {
                                            zzg(obj).zzk(i60 == true ? 1 : 0, Long.valueOf(i64));
                                        }
                                        iZzo = iZza16;
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 15:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 0) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        i70 |= i56;
                                        iZzo = zzkx.zza(bArr, i61, zzkwVar);
                                        unsafe8.putInt(obj4, j, zzlj.zzb(zzkwVar.zza));
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                case 16:
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    if (i11 == 0) {
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        int i77 = i70 | i56;
                                        int iZzc3 = zzkx.zzc(bArr, i61, zzkwVar);
                                        unsafe8.putLong(obj, j, zzlj.zzc(zzkwVar.zzb));
                                        i70 = i77;
                                        i69 = i60 == true ? 1 : 0;
                                        i68 = i9;
                                        iZzo = iZzc3;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                                default:
                                    if (i11 == 3) {
                                        i60 = z ? 1 : 0;
                                        i61 = i12;
                                        i8 = i59;
                                        i9 = iZzN;
                                        i6 = i61;
                                        i7 = i70;
                                        i69 = i60;
                                        unsafe = unsafe8;
                                        str = str2;
                                        zznpVar = zznpVar4;
                                        i4 = i3;
                                    } else {
                                        Object objZzs2 = zznpVar4.zzs(obj4, iZzN);
                                        zznx zznxVarZzp2 = zznpVar4.zzp(iZzN);
                                        i60 = z ? 1 : 0;
                                        i8 = i59;
                                        i9 = iZzN;
                                        iZzo = zzkx.zzk(objZzs2, zznxVarZzp2, bArr, i12, i2, (i67 << 3) | 4, zzkwVar);
                                        zznpVar4.zzt(obj4, i9, objZzs2);
                                        i70 = i56 | i70;
                                        i69 = i60;
                                        i68 = i9;
                                        i71 = i8;
                                        i65 = i2;
                                        i66 = i3;
                                    }
                                    break;
                            }
                        } else {
                            i14 = i71;
                            i15 = i12;
                            i9 = iZzN;
                            i16 = z ? 1 : 0;
                            i17 = i70;
                            if (iZzz == 27) {
                                i8 = i14;
                                i7 = i17;
                                if (iZzz <= 49) {
                                    i26 = i67;
                                    j3 = i13;
                                    zzmoVarZzg = (zzmo) unsafe8.getObject(obj4, j);
                                    if (!zzmoVarZzg.zza()) {
                                        int size3 = zzmoVarZzg.size();
                                        zzmoVarZzg = zzmoVarZzg.zzg(size3 + size3);
                                        unsafe8.putObject(obj4, j, zzmoVarZzg);
                                    }
                                    zzmoVar = zzmoVarZzg;
                                    switch (iZzz) {
                                        case 18:
                                        case 35:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            if (i11 == 2) {
                                                int i78 = zzkx.zza;
                                                zzloVar2 = (zzlo) zzmoVar;
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                i28 = zzkwVar.zza;
                                                i29 = iZzo + i28;
                                                if (i29 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzloVar2.zzh(zzloVar2.size() + (i28 / 8));
                                                while (iZzo < i29) {
                                                    zzloVar2.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZzo)));
                                                    iZzo += 8;
                                                }
                                                if (iZzo != i29) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i11 == 1) {
                                                iZzo = i15 + 8;
                                                int i79 = zzkx.zza;
                                                zzloVar = (zzlo) zzmoVar;
                                                zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, i15)));
                                                while (iZzo < i27) {
                                                    iZza3 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZza3)));
                                                        iZzo = iZza3 + 8;
                                                    }
                                                }
                                            } else {
                                                iZzo = i15;
                                            }
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            if (i11 == 2) {
                                                int i80 = zzkx.zza;
                                                zzlyVar2 = (zzly) zzmoVar;
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                i30 = zzkwVar.zza;
                                                i31 = iZzo + i30;
                                                if (i31 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzlyVar2.zzh(zzlyVar2.size() + (i30 / 4));
                                                while (iZzo < i31) {
                                                    zzlyVar2.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZzo)));
                                                    iZzo += 4;
                                                }
                                                if (iZzo != i31) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i11 == 5) {
                                                iZzo = i15 + 4;
                                                int i81 = zzkx.zza;
                                                zzlyVar = (zzly) zzmoVar;
                                                zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, i15)));
                                                while (iZzo < i27) {
                                                    iZza4 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZza4)));
                                                        iZzo = iZza4 + 4;
                                                    }
                                                }
                                            } else {
                                                iZzo = i15;
                                            }
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            if (i11 == 2) {
                                                int i82 = zzkx.zza;
                                                zznaVar2 = (zzna) zzmoVar;
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                i32 = zzkwVar.zza + iZzo;
                                                while (iZzo < i32) {
                                                    iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                    zznaVar2.zzf(zzkwVar.zzb);
                                                }
                                                if (iZzo != i32) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i11 == 0) {
                                                int i83 = zzkx.zza;
                                                zznaVar = (zzna) zzmoVar;
                                                iZzo = zzkx.zzc(bArr, i15, zzkwVar);
                                                zznaVar.zzf(zzkwVar.zzb);
                                                while (iZzo < i27) {
                                                    iZza5 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        iZzo = zzkx.zzc(bArr, iZza5, zzkwVar);
                                                        zznaVar.zzf(zzkwVar.zzb);
                                                    }
                                                }
                                            } else {
                                                iZzo = i15;
                                            }
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            str4 = str2;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            if (i11 == 2) {
                                                iZzm = zzkx.zzm(bArr, i15, zzmoVar, zzkwVar);
                                                iZzo = iZzm;
                                                str2 = str4;
                                            } else if (i11 == 0) {
                                                str2 = str4;
                                                iZzo = zzkx.zzl(i16 == true ? 1 : 0, bArr, i15, i2, zzmoVar, zzkwVar);
                                            } else {
                                                str2 = str4;
                                                iZzo = i15;
                                            }
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            str4 = str2;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            if (i11 == 2) {
                                                if (i11 == 1) {
                                                    iZzo = i15 + 8;
                                                    int i84 = zzkx.zza;
                                                    zznaVar3 = (zzna) zzmoVar;
                                                    zznaVar3.zzf(zzkx.zze(bArr, i15));
                                                    while (iZzo < i27) {
                                                        iZza6 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i16 == zzkwVar.zza) {
                                                            zznaVar3.zzf(zzkx.zze(bArr, iZza6));
                                                            iZzo = iZza6 + 8;
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                int i85 = zzkx.zza;
                                                zznaVar4 = (zzna) zzmoVar;
                                                iZzm = zzkx.zza(bArr, i15, zzkwVar);
                                                i33 = zzkwVar.zza;
                                                i34 = iZzm + i33;
                                                if (i34 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zznaVar4.zzh(zznaVar4.size() + (i33 / 8));
                                                while (iZzm < i34) {
                                                    zznaVar4.zzf(zzkx.zze(bArr, iZzm));
                                                    iZzm += 8;
                                                }
                                                if (iZzm != i34) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzo = iZzm;
                                            }
                                            str2 = str4;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            str4 = str2;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            if (i11 == 2) {
                                                if (i11 == 5) {
                                                    iZzo = i15 + 4;
                                                    int i86 = zzkx.zza;
                                                    zzmgVar = (zzmg) zzmoVar;
                                                    zzmgVar.zzh(zzkx.zzd(bArr, i15));
                                                    while (iZzo < i27) {
                                                        iZza7 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i16 == zzkwVar.zza) {
                                                            zzmgVar.zzh(zzkx.zzd(bArr, iZza7));
                                                            iZzo = iZza7 + 4;
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                int i87 = zzkx.zza;
                                                zzmgVar2 = (zzmg) zzmoVar;
                                                iZzm = zzkx.zza(bArr, i15, zzkwVar);
                                                i35 = zzkwVar.zza;
                                                i36 = iZzm + i35;
                                                if (i36 <= bArr.length) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzmgVar2.zzi(zzmgVar2.size() + (i35 / 4));
                                                while (iZzm < i36) {
                                                    zzmgVar2.zzh(zzkx.zzd(bArr, iZzm));
                                                    iZzm += 4;
                                                }
                                                if (iZzm != i36) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzo = iZzm;
                                            }
                                            str2 = str4;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            str4 = str2;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            if (i11 == 2) {
                                                if (i11 == 0) {
                                                    int i88 = zzkx.zza;
                                                    zzkyVar = (zzky) zzmoVar;
                                                    iZzm = zzkx.zzc(bArr, i15, zzkwVar);
                                                    if (zzkwVar.zzb != 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    zzkyVar.zzf(z3);
                                                    while (iZzm < i27) {
                                                        iZza8 = zzkx.zza(bArr, iZzm, zzkwVar);
                                                        if (i16 == zzkwVar.zza) {
                                                            iZzm = zzkx.zzc(bArr, iZza8, zzkwVar);
                                                            if (zzkwVar.zzb != 0) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            zzkyVar.zzf(z4);
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                int i89 = zzkx.zza;
                                                zzkyVar2 = (zzky) zzmoVar;
                                                iZzm = zzkx.zza(bArr, i15, zzkwVar);
                                                i37 = zzkwVar.zza + iZzm;
                                                while (iZzm < i37) {
                                                    iZzm = zzkx.zzc(bArr, iZzm, zzkwVar);
                                                    if (zzkwVar.zzb != 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    zzkyVar2.zzf(z5);
                                                }
                                                if (iZzm != i37) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            iZzo = iZzm;
                                            str2 = str4;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 26:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            str4 = str2;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            if (i11 == 2) {
                                                if ((j3 & 536870912) == 0) {
                                                    iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                    i42 = zzkwVar.zza;
                                                    if (i42 >= 0) {
                                                        throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i42 == 0) {
                                                        obj3 = "";
                                                        zzmoVar.add(obj3);
                                                    } else {
                                                        obj3 = "";
                                                        zzmoVar.add(new String(bArr, iZzo, i42, zzmp.zza));
                                                        iZzo += i42;
                                                    }
                                                    while (iZzo < i27) {
                                                        iZza10 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i16 == zzkwVar.zza) {
                                                            iZzo = zzkx.zza(bArr, iZza10, zzkwVar);
                                                            i43 = zzkwVar.zza;
                                                            if (i43 >= 0) {
                                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i43 == 0) {
                                                                zzmoVar.add(obj3);
                                                            } else {
                                                                zzmoVar.add(new String(bArr, iZzo, i43, zzmp.zza));
                                                                iZzo += i43;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                    i38 = zzkwVar.zza;
                                                    if (i38 >= 0) {
                                                        throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i38 == 0) {
                                                        zzmoVar.add("");
                                                    } else {
                                                        i39 = iZzo + i38;
                                                        if (zzos.zza(bArr, iZzo, i39)) {
                                                            throw new zzmr("Protocol message had invalid UTF-8.");
                                                        }
                                                        zzmoVar.add(new String(bArr, iZzo, i38, zzmp.zza));
                                                        iZzo = i39;
                                                    }
                                                    while (iZzo < i27) {
                                                        iZza9 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i16 == zzkwVar.zza) {
                                                            iZzo = zzkx.zza(bArr, iZza9, zzkwVar);
                                                            i40 = zzkwVar.zza;
                                                            if (i40 >= 0) {
                                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i40 == 0) {
                                                                zzmoVar.add("");
                                                            } else {
                                                                i41 = iZzo + i40;
                                                                if (zzos.zza(bArr, iZzo, i41)) {
                                                                    throw new zzmr("Protocol message had invalid UTF-8.");
                                                                }
                                                                zzmoVar.add(new String(bArr, iZzo, i40, zzmp.zza));
                                                                iZzo = i41;
                                                            }
                                                        }
                                                    }
                                                }
                                                str2 = str4;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            }
                                            str2 = str4;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 27:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            if (i11 == 2) {
                                                i15 = i15;
                                                iZzo = zzkx.zzn(zzp(i9), i16 == true ? 1 : 0, bArr, i15, i2, zzmoVar, zzkwVar);
                                                zznpVar3 = this;
                                                str2 = str2;
                                            } else {
                                                i26 = i26;
                                                zznpVar3 = this;
                                                str2 = str2;
                                                iZzo = i15;
                                            }
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 28:
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            if (i11 == 2) {
                                                i26 = i26;
                                                zznpVar3 = this;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                iZza11 = zzkx.zza(bArr, i15, zzkwVar);
                                                i44 = zzkwVar.zza;
                                                if (i44 >= 0) {
                                                    throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i44 <= bArr.length - iZza11) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i44 == 0) {
                                                    zzmoVar.add(zzlh.zzb);
                                                } else {
                                                    zzmoVar.add(zzlh.zzh(bArr, iZza11, i44));
                                                    iZza11 += i44;
                                                }
                                                while (iZza11 < i27) {
                                                    iZza12 = zzkx.zza(bArr, iZza11, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        iZzo = iZza11;
                                                        i26 = i26;
                                                        str2 = str2;
                                                        i15 = i15;
                                                        zznpVar3 = this;
                                                        if (iZzo != i15) {
                                                            i26 = i26;
                                                            str = str2;
                                                            i6 = iZzo;
                                                            i69 = i16 == true ? 1 : 0;
                                                            i67 = i26;
                                                            unsafe = unsafe7;
                                                            i4 = i3;
                                                            zznpVar = zznpVar3;
                                                        } else {
                                                            i26 = i26;
                                                            zznpVar4 = zznpVar3;
                                                            i69 = i16 == true ? 1 : 0;
                                                            i68 = i9;
                                                            i65 = i27;
                                                            i70 = i7;
                                                            i71 = i8;
                                                            i67 = i26;
                                                            unsafe8 = unsafe7;
                                                            i66 = i3;
                                                        }
                                                        break;
                                                    } else {
                                                        iZza11 = zzkx.zza(bArr, iZza12, zzkwVar);
                                                        i45 = zzkwVar.zza;
                                                        if (i45 >= 0) {
                                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i45 <= bArr.length - iZza11) {
                                                            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i45 == 0) {
                                                            zzmoVar.add(zzlh.zzb);
                                                        } else {
                                                            zzmoVar.add(zzlh.zzh(bArr, iZza11, i45));
                                                            iZza11 += i45;
                                                        }
                                                    }
                                                }
                                                iZzo = iZza11;
                                                i26 = i26;
                                                str2 = str2;
                                                i15 = i15;
                                                zznpVar3 = this;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i27 = i2;
                                            if (i11 == 2) {
                                                iZzl = zzkx.zzm(bArr, i15, zzmoVar, zzkwVar);
                                            } else if (i11 == 0) {
                                                unsafe7 = unsafe8;
                                                zznpVar3 = this;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                iZzl = zzkx.zzl(i16 == true ? 1 : 0, bArr, i15, i2, zzmoVar, zzkwVar);
                                            }
                                            zzmkVarZzr3 = zznpVar4.zzr(i9);
                                            zzoiVar = zznpVar4.zzl;
                                            int i90 = zznz.zza;
                                            if (zzmkVarZzr3 != null) {
                                                i46 = iZzl;
                                                unsafe7 = unsafe8;
                                                i47 = i26;
                                            } else if (zzmoVar != null) {
                                                size = zzmoVar.size();
                                                i46 = iZzl;
                                                objZzE2 = null;
                                                i48 = 0;
                                                i49 = 0;
                                                while (i48 < size) {
                                                    Unsafe unsafe9 = unsafe8;
                                                    num = (Integer) zzmoVar.get(i48);
                                                    iIntValue2 = num.intValue();
                                                    if (zzmkVarZzr3.zza(iIntValue2)) {
                                                        if (i48 != i49) {
                                                            zzmoVar.set(i49, num);
                                                        }
                                                        i49++;
                                                        i50 = i26;
                                                    } else {
                                                        i50 = i26;
                                                        objZzE2 = zznz.zzE(obj4, i50, iIntValue2, objZzE2, zzoiVar);
                                                    }
                                                    i48++;
                                                    i26 = i50;
                                                    unsafe8 = unsafe9;
                                                }
                                                unsafe7 = unsafe8;
                                                i47 = i26;
                                                if (i49 != size) {
                                                    zzmoVar.subList(i49, size).clear();
                                                }
                                            } else {
                                                i46 = iZzl;
                                                unsafe7 = unsafe8;
                                                i47 = i26;
                                                it = zzmoVar.iterator();
                                                objZzE = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzmkVarZzr3.zza(iIntValue)) {
                                                        objZzE = zznz.zzE(obj4, i47, iIntValue, objZzE, zzoiVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            i26 = i47;
                                            iZzo = i46;
                                            str2 = str2;
                                            i15 = i15;
                                            zznpVar3 = this;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i27 = i2;
                                            if (i11 == 2) {
                                                if (i11 == 0) {
                                                    int i91 = zzkx.zza;
                                                    zzmgVar3 = (zzmg) zzmoVar;
                                                    iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                    zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                    while (iZzo < i27) {
                                                        iZza13 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i16 == zzkwVar.zza) {
                                                            iZzo = zzkx.zza(bArr, iZza13, zzkwVar);
                                                            zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                        }
                                                    }
                                                }
                                                unsafe7 = unsafe8;
                                                zznpVar3 = zznpVar4;
                                                str2 = str2;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                int i92 = zzkx.zza;
                                                zzmgVar4 = (zzmg) zzmoVar;
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                i51 = zzkwVar.zza + iZzo;
                                                while (iZzo < i51) {
                                                    iZzo = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    zzmgVar4.zzh(zzlj.zzb(zzkwVar.zza));
                                                }
                                                if (iZzo != i51) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            unsafe7 = unsafe8;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            i27 = i2;
                                            if (i11 == 2) {
                                                if (i11 == 0) {
                                                    int i93 = zzkx.zza;
                                                    zznaVar5 = (zzna) zzmoVar;
                                                    iZzo = zzkx.zzc(bArr, i15, zzkwVar);
                                                    zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                    while (iZzo < i27) {
                                                        iZza14 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                        if (i16 == zzkwVar.zza) {
                                                            iZzo = zzkx.zzc(bArr, iZza14, zzkwVar);
                                                            zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                        }
                                                    }
                                                }
                                                unsafe7 = unsafe8;
                                                zznpVar3 = zznpVar4;
                                                str2 = str2;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                int i94 = zzkx.zza;
                                                zznaVar6 = (zzna) zzmoVar;
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                i52 = zzkwVar.zza + iZzo;
                                                while (iZzo < i52) {
                                                    iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                    zznaVar6.zzf(zzlj.zzc(zzkwVar.zzb));
                                                }
                                                if (iZzo != i52) {
                                                    throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            unsafe7 = unsafe8;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                            break;
                                        default:
                                            if (i11 == 3) {
                                                i27 = i2;
                                                unsafe7 = unsafe8;
                                                zznpVar3 = zznpVar4;
                                                str2 = str2;
                                                iZzo = i15;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            } else {
                                                i53 = ((i16 == true ? 1 : 0) & (-8)) | 4;
                                                zznxVarZzp = zznpVar4.zzp(i9);
                                                iZzo = zzkx.zzi(zznxVarZzp, bArr, i15, i2, i53, zzkwVar);
                                                zzmoVar.add(zzkwVar.zzc);
                                                i54 = i2;
                                                while (iZzo < i54) {
                                                    iZza15 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        i27 = i54;
                                                        unsafe7 = unsafe8;
                                                        i15 = i15;
                                                        zznpVar3 = zznpVar4;
                                                        str2 = str2;
                                                        if (iZzo != i15) {
                                                            i26 = i26;
                                                            str = str2;
                                                            i6 = iZzo;
                                                            i69 = i16 == true ? 1 : 0;
                                                            i67 = i26;
                                                            unsafe = unsafe7;
                                                            i4 = i3;
                                                            zznpVar = zznpVar3;
                                                        } else {
                                                            i26 = i26;
                                                            zznpVar4 = zznpVar3;
                                                            i69 = i16 == true ? 1 : 0;
                                                            i68 = i9;
                                                            i65 = i27;
                                                            i70 = i7;
                                                            i71 = i8;
                                                            i67 = i26;
                                                            unsafe8 = unsafe7;
                                                            i66 = i3;
                                                        }
                                                    } else {
                                                        iZzo = zzkx.zzi(zznxVarZzp, bArr, iZza15, i2, i53, zzkwVar);
                                                        zzmoVar.add(zzkwVar.zzc);
                                                        i54 = i54;
                                                        i53 = i53;
                                                    }
                                                    break;
                                                }
                                                i27 = i54;
                                                unsafe7 = unsafe8;
                                                i15 = i15;
                                                zznpVar3 = zznpVar4;
                                                str2 = str2;
                                                if (iZzo != i15) {
                                                    i26 = i26;
                                                    str = str2;
                                                    i6 = iZzo;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i67 = i26;
                                                    unsafe = unsafe7;
                                                    i4 = i3;
                                                    zznpVar = zznpVar3;
                                                } else {
                                                    i26 = i26;
                                                    zznpVar4 = zznpVar3;
                                                    i69 = i16 == true ? 1 : 0;
                                                    i68 = i9;
                                                    i65 = i27;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i67 = i26;
                                                    unsafe8 = unsafe7;
                                                    i66 = i3;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    unsafe2 = unsafe8;
                                    i18 = i67;
                                    str3 = str2;
                                    i19 = i15;
                                    zznpVar2 = zznpVar4;
                                    if (iZzz == 50) {
                                        i69 = i16 == true ? 1 : 0;
                                        j2 = iArr[i9 + 2] & 1048575;
                                        switch (iZzz) {
                                            case 51:
                                                zznpVar = this;
                                                obj4 = obj;
                                                i9 = i9;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 1) {
                                                    iZza = i19 + 8;
                                                    unsafe.putObject(obj4, j, Double.valueOf(Double.longBitsToDouble(zzkx.zze(bArr, i19))));
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZza;
                                                } else {
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 52:
                                                zznpVar = this;
                                                obj4 = obj;
                                                i9 = i9;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 5) {
                                                    iZza = i19 + 4;
                                                    unsafe.putObject(obj4, j, Float.valueOf(Float.intBitsToFloat(zzkx.zzd(bArr, i19))));
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZza;
                                                } else {
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 53:
                                            case 54:
                                                zznpVar = this;
                                                obj4 = obj;
                                                i9 = i9;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 0) {
                                                    iZzc = zzkx.zzc(bArr, i19, zzkwVar);
                                                    unsafe.putObject(obj4, j, Long.valueOf(zzkwVar.zzb));
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZzc;
                                                } else {
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 55:
                                            case 62:
                                                zznpVar = this;
                                                obj4 = obj;
                                                i9 = i9;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 0) {
                                                    iZza = zzkx.zza(bArr, i19, zzkwVar);
                                                    unsafe.putObject(obj4, j, Integer.valueOf(zzkwVar.zza));
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZza;
                                                } else {
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 56:
                                            case 65:
                                                zznpVar = this;
                                                obj4 = obj;
                                                i9 = i9;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 1) {
                                                    iZza = i19 + 8;
                                                    unsafe.putObject(obj4, j, Long.valueOf(zzkx.zze(bArr, i19)));
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZza;
                                                } else {
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 57:
                                            case 64:
                                                zznpVar = this;
                                                obj4 = obj;
                                                i9 = i9;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 5) {
                                                    iZza = i19 + 4;
                                                    unsafe.putObject(obj4, j, Integer.valueOf(zzkx.zzd(bArr, i19)));
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZza;
                                                } else {
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 58:
                                                zznpVar = this;
                                                obj4 = obj;
                                                i9 = i9;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 0) {
                                                    iZzc = zzkx.zzc(bArr, i19, zzkwVar);
                                                    if (zzkwVar.zzb != 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    unsafe.putObject(obj4, j, Boolean.valueOf(z2));
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZzc;
                                                } else {
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 59:
                                                zznpVar = this;
                                                obj4 = obj;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                if (i11 == 2) {
                                                    iZza = zzkx.zza(bArr, i19, zzkwVar);
                                                    i20 = zzkwVar.zza;
                                                    if (i20 == 0) {
                                                        unsafe.putObject(obj4, j, "");
                                                    } else {
                                                        i21 = iZza + i20;
                                                        if ((i13 & 536870912) == 0 && !zzos.zza(bArr, iZza, i21)) {
                                                            throw new zzmr("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe.putObject(obj4, j, new String(bArr, iZza, i20, zzmp.zza));
                                                        iZza = i21;
                                                    }
                                                    unsafe.putInt(obj4, j2, i67);
                                                    iZzo = iZza;
                                                    if (iZzo != i19) {
                                                        i4 = i3;
                                                        i6 = iZzo;
                                                        i9 = i9;
                                                    } else {
                                                        i66 = i3;
                                                        zznpVar4 = zznpVar;
                                                        i67 = i67;
                                                        unsafe8 = unsafe;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i68 = i9;
                                                    }
                                                    i65 = i2;
                                                }
                                                i9 = i9;
                                                iZzo = i19;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 60:
                                                zznpVar = this;
                                                obj4 = obj;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe3 = unsafe2;
                                                if (i11 == 2) {
                                                    Object objZzu = zznpVar.zzu(obj4, i67, i9);
                                                    unsafe = unsafe3;
                                                    iZzo = zzkx.zzj(objZzu, zznpVar.zzp(i9), bArr, i19, i2, zzkwVar);
                                                    zznpVar.zzv(obj4, i67, i9, objZzu);
                                                    i69 = i69 == true ? 1 : 0;
                                                    i9 = i9;
                                                    if (iZzo != i19) {
                                                        i4 = i3;
                                                        i6 = iZzo;
                                                        i9 = i9;
                                                    } else {
                                                        i66 = i3;
                                                        zznpVar4 = zznpVar;
                                                        i67 = i67;
                                                        unsafe8 = unsafe;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i68 = i9;
                                                    }
                                                    i65 = i2;
                                                }
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                iZzo = i19;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 61:
                                                zznpVar = this;
                                                obj4 = obj;
                                                str = str3;
                                                i69 = i69 == true ? 1 : 0;
                                                i67 = i18;
                                                unsafe3 = unsafe2;
                                                if (i11 == 2) {
                                                    iZzg = zzkx.zzg(bArr, i19, zzkwVar);
                                                    unsafe3.putObject(obj4, j, zzkwVar.zzc);
                                                    unsafe3.putInt(obj4, j2, i67);
                                                    iZzo = iZzg;
                                                    unsafe = unsafe3;
                                                    i9 = i9;
                                                    if (iZzo != i19) {
                                                        i4 = i3;
                                                        i6 = iZzo;
                                                        i9 = i9;
                                                    } else {
                                                        i66 = i3;
                                                        zznpVar4 = zznpVar;
                                                        i67 = i67;
                                                        unsafe8 = unsafe;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i68 = i9;
                                                    }
                                                    i65 = i2;
                                                }
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                iZzo = i19;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 63:
                                                zznpVar = this;
                                                obj4 = obj;
                                                str = str3;
                                                i67 = i18;
                                                unsafe3 = unsafe2;
                                                if (i11 == 0) {
                                                    iZzg = zzkx.zza(bArr, i19, zzkwVar);
                                                    i22 = zzkwVar.zza;
                                                    zzmkVarZzr2 = zznpVar.zzr(i9);
                                                    if (zzmkVarZzr2 != null || zzmkVarZzr2.zza(i22)) {
                                                        i69 = i69 == true ? 1 : 0;
                                                        unsafe3.putObject(obj4, j, Integer.valueOf(i22));
                                                        unsafe3.putInt(obj4, j2, i67);
                                                    } else {
                                                        zzoj zzojVarZzg = zzg(obj);
                                                        Long lValueOf = Long.valueOf(i22);
                                                        i69 = i69 == true ? 1 : 0;
                                                        zzojVarZzg.zzk(i69 == true ? 1 : 0, lValueOf);
                                                    }
                                                    iZzo = iZzg;
                                                    unsafe = unsafe3;
                                                    i9 = i9;
                                                    if (iZzo != i19) {
                                                        i4 = i3;
                                                        i6 = iZzo;
                                                        i9 = i9;
                                                    } else {
                                                        i66 = i3;
                                                        zznpVar4 = zznpVar;
                                                        i67 = i67;
                                                        unsafe8 = unsafe;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i68 = i9;
                                                    }
                                                    i65 = i2;
                                                }
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                i69 = i69 == true ? 1 : 0;
                                                iZzo = i19;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 66:
                                                zznpVar = this;
                                                obj4 = obj;
                                                str = str3;
                                                i67 = i18;
                                                unsafe3 = unsafe2;
                                                if (i11 == 0) {
                                                    iZza2 = zzkx.zza(bArr, i19, zzkwVar);
                                                    unsafe3.putObject(obj4, j, Integer.valueOf(zzlj.zzb(zzkwVar.zza)));
                                                    unsafe3.putInt(obj4, j2, i67);
                                                    iZzo = iZza2;
                                                    unsafe = unsafe3;
                                                    i9 = i9;
                                                    i69 = i69 == true ? 1 : 0;
                                                    if (iZzo != i19) {
                                                        i4 = i3;
                                                        i6 = iZzo;
                                                        i9 = i9;
                                                    } else {
                                                        i66 = i3;
                                                        zznpVar4 = zznpVar;
                                                        i67 = i67;
                                                        unsafe8 = unsafe;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i68 = i9;
                                                    }
                                                    i65 = i2;
                                                }
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                i69 = i69 == true ? 1 : 0;
                                                iZzo = i19;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 67:
                                                zznpVar = this;
                                                obj4 = obj;
                                                str = str3;
                                                i67 = i18;
                                                if (i11 == 0) {
                                                    iZza2 = zzkx.zzc(bArr, i19, zzkwVar);
                                                    unsafe3 = unsafe2;
                                                    unsafe3.putObject(obj4, j, Long.valueOf(zzlj.zzc(zzkwVar.zzb)));
                                                    unsafe3.putInt(obj4, j2, i67);
                                                    iZzo = iZza2;
                                                    unsafe = unsafe3;
                                                    i9 = i9;
                                                    i69 = i69 == true ? 1 : 0;
                                                    if (iZzo != i19) {
                                                        i4 = i3;
                                                        i6 = iZzo;
                                                        i9 = i9;
                                                    } else {
                                                        i66 = i3;
                                                        zznpVar4 = zznpVar;
                                                        i67 = i67;
                                                        unsafe8 = unsafe;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i68 = i9;
                                                    }
                                                    i65 = i2;
                                                }
                                                unsafe = unsafe2;
                                                iZzo = i19;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            case 68:
                                                if (i11 == 3) {
                                                    int i95 = ((i69 == true ? 1 : 0) & (-8)) | 4;
                                                    obj4 = obj;
                                                    Object objZzu2 = zzu(obj4, i18, i9);
                                                    str = str3;
                                                    i67 = i18;
                                                    iZzo = zzkx.zzk(objZzu2, zzp(i9), bArr, i19, i2, i95, zzkwVar);
                                                    zzv(obj4, i67, i9, objZzu2);
                                                    zznpVar = this;
                                                    i9 = i9;
                                                    i69 = i69 == true ? 1 : 0;
                                                    unsafe = unsafe2;
                                                } else {
                                                    obj4 = obj;
                                                    str = str3;
                                                    i67 = i18;
                                                    zznpVar = this;
                                                    unsafe = unsafe2;
                                                    iZzo = i19;
                                                }
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                            default:
                                                zznpVar = this;
                                                obj4 = obj;
                                                str = str3;
                                                i67 = i18;
                                                unsafe = unsafe2;
                                                iZzo = i19;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                                break;
                                        }
                                    } else if (i11 == 2) {
                                        Object objZzq = zznpVar2.zzq(i9);
                                        unsafe5 = unsafe2;
                                        object = unsafe5.getObject(obj4, j);
                                        if (!((zzng) object).zze()) {
                                            zzng zzngVarZzc = zzng.zza().zzc();
                                            zznh.zza(zzngVarZzc, object);
                                            unsafe5.putObject(obj4, j, zzngVarZzc);
                                            object = zzngVarZzc;
                                        }
                                        zzne zzneVarZze = ((zznf) objZzq).zze();
                                        zzng zzngVar2 = (zzng) object;
                                        int iZza17 = zzkx.zza(bArr, i19, zzkwVar);
                                        i23 = zzkwVar.zza;
                                        if (i23 >= 0 || i23 > i2 - iZza17) {
                                            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                        }
                                        int i96 = iZza17 + i23;
                                        Object obj5 = zzneVarZze.zzb;
                                        Object obj6 = zzneVarZze.zzd;
                                        Object obj7 = obj6;
                                        while (iZza17 < i96) {
                                            Object obj8 = obj5;
                                            int iZzb2 = iZza17 + 1;
                                            int i97 = bArr[iZza17];
                                            if (i97 < 0) {
                                                iZzb2 = zzkx.zzb(i97, bArr, iZzb2, zzkwVar);
                                                i97 = zzkwVar.zza;
                                            }
                                            int i98 = i96;
                                            int i99 = i97 >>> 3;
                                            zzng zzngVar3 = zzngVar2;
                                            int i100 = i97 & 7;
                                            Unsafe unsafe10 = unsafe5;
                                            if (i99 != 1) {
                                                if (i99 == 2) {
                                                    zzot zzotVar = zzneVarZze.zzc;
                                                    if (i100 == zzotVar.zzb()) {
                                                        obj2 = obj6;
                                                        zzngVar = zzngVar3;
                                                        i24 = i16;
                                                        unsafe6 = unsafe10;
                                                        obj8 = obj8;
                                                        iZza17 = zzO(bArr, iZzb2, i2, zzotVar, obj6.getClass(), zzkwVar);
                                                        i96 = i98;
                                                        obj7 = zzkwVar.zzc;
                                                    }
                                                    zzngVar2 = zzngVar;
                                                    obj5 = obj8;
                                                    obj6 = obj2;
                                                    i16 = i24;
                                                    unsafe5 = unsafe6;
                                                }
                                                i24 = i16;
                                                i25 = i98;
                                                zzngVar = zzngVar3;
                                                unsafe6 = unsafe10;
                                                obj2 = obj6;
                                            } else {
                                                i24 = i16;
                                                i25 = i98;
                                                zzngVar = zzngVar3;
                                                unsafe6 = unsafe10;
                                                obj2 = obj6;
                                                zzot zzotVar2 = zzneVarZze.zza;
                                                if (i100 == zzotVar2.zzb()) {
                                                    iZza17 = zzO(bArr, iZzb2, i2, zzotVar2, null, zzkwVar);
                                                    obj5 = zzkwVar.zzc;
                                                    i96 = i25;
                                                    zzngVar2 = zzngVar;
                                                }
                                                obj6 = obj2;
                                                i16 = i24;
                                                unsafe5 = unsafe6;
                                            }
                                            iZza17 = zzkx.zzp(i97, bArr, iZzb2, i2, zzkwVar);
                                            i96 = i25;
                                            zzngVar2 = zzngVar;
                                            obj5 = obj8;
                                            obj6 = obj2;
                                            i16 = i24;
                                            unsafe5 = unsafe6;
                                        }
                                        int i101 = i96;
                                        zzng zzngVar4 = zzngVar2;
                                        Unsafe unsafe11 = unsafe5;
                                        int i102 = i16;
                                        Object obj9 = obj5;
                                        if (iZza17 != i101) {
                                            throw new zzmr(str3);
                                        }
                                        zzngVar4.put(obj9, obj7);
                                        if (i101 != i19) {
                                            zznpVar4 = this;
                                            iZzo = i101;
                                            i68 = i9;
                                            i65 = i2;
                                            i70 = i7;
                                            i71 = i8;
                                            i69 = i102 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe8 = unsafe11;
                                            obj4 = obj;
                                            i66 = i3;
                                        } else {
                                            zznpVar = this;
                                            i4 = i3;
                                            i6 = i101;
                                            str = str3;
                                            i69 = i102 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe11;
                                            obj4 = obj;
                                        }
                                    } else {
                                        unsafe4 = unsafe2;
                                    }
                                }
                            } else if (i11 == 2) {
                                zzmoVarZzg2 = (zzmo) unsafe8.getObject(obj4, j);
                                if (!zzmoVarZzg2.zza()) {
                                    size2 = zzmoVarZzg2.size();
                                    if (size2 == 0) {
                                        i55 = 10;
                                    } else {
                                        i55 = size2 + size2;
                                    }
                                    zzmoVarZzg2 = zzmoVarZzg2.zzg(i55);
                                    unsafe8.putObject(obj4, j, zzmoVarZzg2);
                                }
                                i8 = i14;
                                iZzo = zzkx.zzn(zznpVar4.zzp(i9), i16 == true ? 1 : 0, bArr, i15, i2, zzmoVarZzg2, zzkwVar);
                                i69 = i16 == true ? 1 : 0;
                                i68 = i9;
                                i70 = i17;
                                i71 = i8;
                                i65 = i2;
                                i66 = i3;
                            } else {
                                i8 = i14;
                                unsafe4 = unsafe8;
                                i18 = i67;
                                i7 = i17;
                                str3 = str2;
                                i19 = i15;
                            }
                            zznpVar = this;
                            obj4 = obj;
                            i4 = i3;
                            i6 = i19;
                            str = str3;
                            i69 = i16 == true ? 1 : 0;
                            i67 = i18;
                            unsafe = unsafe4;
                        }
                    }
                    if (i69 == i4 || i4 == 0) {
                        if (zznpVar.zzh) {
                            zzlrVar = zzkwVar.zzd;
                            int i103 = zzlr.zzb;
                            int i104 = zznu.zza;
                            if (zzlrVar != zzlr.zza) {
                                zznmVar = zznpVar.zzg;
                                int i105 = zzkx.zza;
                                if (zzlrVar.zzb(zznmVar, i67) == null) {
                                    throw null;
                                }
                                i10 = i69;
                                iZzo = zzkx.zzo(i69 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                            } else {
                                i10 = i69;
                                iZzo = zzkx.zzo(i10 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                            }
                        } else {
                            i10 = i69;
                            iZzo = zzkx.zzo(i10 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                        }
                        i69 = i10;
                        i68 = i9;
                        i67 = i67;
                        unsafe8 = unsafe;
                        i70 = i7;
                        i71 = i8;
                        i66 = i4;
                        zznpVar4 = zznpVar;
                        i65 = i2;
                    } else {
                        iZzo = i6;
                        i70 = i7;
                        i71 = i8;
                    }
                }
                i5 = -1;
                if (iZzN == i5) {
                    zznpVar = zznpVar4;
                    i6 = iZzb;
                    i7 = i70;
                    i8 = i71;
                    str = "Failed to parse the message.";
                    i4 = i66;
                    unsafe = unsafe8;
                    i9 = 0;
                } else {
                    i11 = (i69 == true ? 1 : 0) & 7;
                    iArr = zznpVar4.zzc;
                    i12 = iZzb;
                    i13 = iArr[iZzN + 1];
                    z = i69 == true ? 1 : 0;
                    iZzz = zzz(i13);
                    str2 = "Failed to parse the message.";
                    j = i13 & 1048575;
                    if (iZzz <= 17) {
                        int i710 = iArr[iZzN + 2];
                        i56 = 1 << (i710 >>> 20);
                        i57 = 1048575;
                        i58 = i710 & 1048575;
                        if (i58 != i71) {
                            if (i71 != 1048575) {
                                unsafe8.putInt(obj4, i71, i70);
                                i57 = 1048575;
                            }
                            if (i58 == i57) {
                                i70 = 0;
                            } else {
                                i70 = unsafe8.getInt(obj4, i58);
                            }
                            i59 = i58;
                        } else {
                            i59 = i71;
                        }
                        switch (iZzz) {
                            case 0:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 1) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    iZzo = i61 + 8;
                                    i70 |= i56;
                                    zzop.zzm(obj4, j, Double.longBitsToDouble(zzkx.zze(bArr, i61)));
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 1:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 5) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    iZzo = i61 + 4;
                                    i70 |= i56;
                                    zzop.zzk(obj4, j, Float.intBitsToFloat(zzkx.zzd(bArr, i61)));
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 2:
                            case 3:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 0) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    i62 = i56 | i70;
                                    iZzc2 = zzkx.zzc(bArr, i61, zzkwVar);
                                    unsafe8.putLong(obj, j, zzkwVar.zzb);
                                    i69 = i60;
                                    i68 = i9;
                                    i70 = i62;
                                    iZzo = iZzc2;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 4:
                            case 11:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 0) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    i70 |= i56;
                                    iZzo = zzkx.zza(bArr, i61, zzkwVar);
                                    unsafe8.putInt(obj4, j, zzkwVar.zza);
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 5:
                            case 14:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 1) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    iZzc2 = i61 + 8;
                                    i62 = i56 | i70;
                                    unsafe8.putLong(obj, j, zzkx.zze(bArr, i61));
                                    i69 = i60;
                                    i68 = i9;
                                    i70 = i62;
                                    iZzo = iZzc2;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 6:
                            case 13:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 5) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    iZzo = i61 + 4;
                                    i70 |= i56;
                                    unsafe8.putInt(obj4, j, zzkx.zzd(bArr, i61));
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 7:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 0) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    i70 |= i56;
                                    iZzo = zzkx.zzc(bArr, i61, zzkwVar);
                                    if (zzkwVar.zzb != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    zzop.zzi(obj4, j, z6);
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 8:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 2) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    if ((i13 & 536870912) != 0) {
                                        i70 |= i56;
                                        iZzo = zzkx.zzf(bArr, i61, zzkwVar);
                                    } else {
                                        iZzo = zzkx.zza(bArr, i61, zzkwVar);
                                        i63 = zzkwVar.zza;
                                        if (i63 >= 0) {
                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i711 = i70 | i56;
                                        if (i63 == 0) {
                                            zzkwVar.zzc = "";
                                        } else {
                                            zzkwVar.zzc = new String(bArr, iZzo, i63, zzmp.zza);
                                            iZzo += i63;
                                        }
                                        i70 = i711;
                                    }
                                    unsafe8.putObject(obj4, j, zzkwVar.zzc);
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 9:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 2) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    int i712 = i70 | i56;
                                    Object objZzs3 = zznpVar4.zzs(obj4, i9);
                                    iZzo = zzkx.zzj(objZzs3, zznpVar4.zzp(i9), bArr, i61, i2, zzkwVar);
                                    zznpVar4.zzt(obj4, i9, objZzs3);
                                    i70 = i712;
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 10:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 2) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    i70 |= i56;
                                    iZzo = zzkx.zzg(bArr, i61, zzkwVar);
                                    unsafe8.putObject(obj4, j, zzkwVar.zzc);
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 12:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 0) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    int iZza18 = zzkx.zza(bArr, i61, zzkwVar);
                                    i64 = zzkwVar.zza;
                                    zzmk zzmkVarZzr5 = zznpVar4.zzr(i9);
                                    if ((i13 & Integer.MIN_VALUE) != 0) {
                                        i70 |= i56;
                                        unsafe8.putInt(obj4, j, i64);
                                    } else {
                                        i70 |= i56;
                                        unsafe8.putInt(obj4, j, i64);
                                    }
                                    iZzo = iZza18;
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 15:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 0) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    i70 |= i56;
                                    iZzo = zzkx.zza(bArr, i61, zzkwVar);
                                    unsafe8.putInt(obj4, j, zzlj.zzb(zzkwVar.zza));
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            case 16:
                                i60 = z ? 1 : 0;
                                i61 = i12;
                                i8 = i59;
                                i9 = iZzN;
                                if (i11 == 0) {
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    int i713 = i70 | i56;
                                    int iZzc4 = zzkx.zzc(bArr, i61, zzkwVar);
                                    unsafe8.putLong(obj, j, zzlj.zzc(zzkwVar.zzb));
                                    i70 = i713;
                                    i69 = i60 == true ? 1 : 0;
                                    i68 = i9;
                                    iZzo = iZzc4;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                            default:
                                if (i11 == 3) {
                                    i60 = z ? 1 : 0;
                                    i61 = i12;
                                    i8 = i59;
                                    i9 = iZzN;
                                    i6 = i61;
                                    i7 = i70;
                                    i69 = i60;
                                    unsafe = unsafe8;
                                    str = str2;
                                    zznpVar = zznpVar4;
                                    i4 = i3;
                                } else {
                                    Object objZzs4 = zznpVar4.zzs(obj4, iZzN);
                                    zznx zznxVarZzp3 = zznpVar4.zzp(iZzN);
                                    i60 = z ? 1 : 0;
                                    i8 = i59;
                                    i9 = iZzN;
                                    iZzo = zzkx.zzk(objZzs4, zznxVarZzp3, bArr, i12, i2, (i67 << 3) | 4, zzkwVar);
                                    zznpVar4.zzt(obj4, i9, objZzs4);
                                    i70 = i56 | i70;
                                    i69 = i60;
                                    i68 = i9;
                                    i71 = i8;
                                    i65 = i2;
                                    i66 = i3;
                                }
                                break;
                        }
                    } else {
                        i14 = i71;
                        i15 = i12;
                        i9 = iZzN;
                        i16 = z ? 1 : 0;
                        i17 = i70;
                        if (iZzz == 27) {
                            i8 = i14;
                            i7 = i17;
                            if (iZzz <= 49) {
                                i26 = i67;
                                j3 = i13;
                                zzmoVarZzg = (zzmo) unsafe8.getObject(obj4, j);
                                if (!zzmoVarZzg.zza()) {
                                    int size4 = zzmoVarZzg.size();
                                    zzmoVarZzg = zzmoVarZzg.zzg(size4 + size4);
                                    unsafe8.putObject(obj4, j, zzmoVarZzg);
                                }
                                zzmoVar = zzmoVarZzg;
                                switch (iZzz) {
                                    case 18:
                                    case 35:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        str2 = str2;
                                        if (i11 == 2) {
                                            int i714 = zzkx.zza;
                                            zzloVar2 = (zzlo) zzmoVar;
                                            iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                            i28 = zzkwVar.zza;
                                            i29 = iZzo + i28;
                                            if (i29 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzloVar2.zzh(zzloVar2.size() + (i28 / 8));
                                            while (iZzo < i29) {
                                                zzloVar2.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZzo)));
                                                iZzo += 8;
                                            }
                                            if (iZzo != i29) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i11 == 1) {
                                            iZzo = i15 + 8;
                                            int i715 = zzkx.zza;
                                            zzloVar = (zzlo) zzmoVar;
                                            zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, i15)));
                                            while (iZzo < i27) {
                                                iZza3 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                if (i16 == zzkwVar.zza) {
                                                    zzloVar.zzf(Double.longBitsToDouble(zzkx.zze(bArr, iZza3)));
                                                    iZzo = iZza3 + 8;
                                                }
                                            }
                                        } else {
                                            iZzo = i15;
                                        }
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        str2 = str2;
                                        if (i11 == 2) {
                                            int i810 = zzkx.zza;
                                            zzlyVar2 = (zzly) zzmoVar;
                                            iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                            i30 = zzkwVar.zza;
                                            i31 = iZzo + i30;
                                            if (i31 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzlyVar2.zzh(zzlyVar2.size() + (i30 / 4));
                                            while (iZzo < i31) {
                                                zzlyVar2.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZzo)));
                                                iZzo += 4;
                                            }
                                            if (iZzo != i31) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i11 == 5) {
                                            iZzo = i15 + 4;
                                            int i811 = zzkx.zza;
                                            zzlyVar = (zzly) zzmoVar;
                                            zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, i15)));
                                            while (iZzo < i27) {
                                                iZza4 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                if (i16 == zzkwVar.zza) {
                                                    zzlyVar.zzf(Float.intBitsToFloat(zzkx.zzd(bArr, iZza4)));
                                                    iZzo = iZza4 + 4;
                                                }
                                            }
                                        } else {
                                            iZzo = i15;
                                        }
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        str2 = str2;
                                        if (i11 == 2) {
                                            int i812 = zzkx.zza;
                                            zznaVar2 = (zzna) zzmoVar;
                                            iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                            i32 = zzkwVar.zza + iZzo;
                                            while (iZzo < i32) {
                                                iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                zznaVar2.zzf(zzkwVar.zzb);
                                            }
                                            if (iZzo != i32) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i11 == 0) {
                                            int i813 = zzkx.zza;
                                            zznaVar = (zzna) zzmoVar;
                                            iZzo = zzkx.zzc(bArr, i15, zzkwVar);
                                            zznaVar.zzf(zzkwVar.zzb);
                                            while (iZzo < i27) {
                                                iZza5 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                if (i16 == zzkwVar.zza) {
                                                    iZzo = zzkx.zzc(bArr, iZza5, zzkwVar);
                                                    zznaVar.zzf(zzkwVar.zzb);
                                                }
                                            }
                                        } else {
                                            iZzo = i15;
                                        }
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        str4 = str2;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        if (i11 == 2) {
                                            iZzm = zzkx.zzm(bArr, i15, zzmoVar, zzkwVar);
                                            iZzo = iZzm;
                                            str2 = str4;
                                        } else if (i11 == 0) {
                                            str2 = str4;
                                            iZzo = zzkx.zzl(i16 == true ? 1 : 0, bArr, i15, i2, zzmoVar, zzkwVar);
                                        } else {
                                            str2 = str4;
                                            iZzo = i15;
                                        }
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        str4 = str2;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        if (i11 == 2) {
                                            if (i11 == 1) {
                                                iZzo = i15 + 8;
                                                int i814 = zzkx.zza;
                                                zznaVar3 = (zzna) zzmoVar;
                                                zznaVar3.zzf(zzkx.zze(bArr, i15));
                                                while (iZzo < i27) {
                                                    iZza6 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        zznaVar3.zzf(zzkx.zze(bArr, iZza6));
                                                        iZzo = iZza6 + 8;
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            int i815 = zzkx.zza;
                                            zznaVar4 = (zzna) zzmoVar;
                                            iZzm = zzkx.zza(bArr, i15, zzkwVar);
                                            i33 = zzkwVar.zza;
                                            i34 = iZzm + i33;
                                            if (i34 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zznaVar4.zzh(zznaVar4.size() + (i33 / 8));
                                            while (iZzm < i34) {
                                                zznaVar4.zzf(zzkx.zze(bArr, iZzm));
                                                iZzm += 8;
                                            }
                                            if (iZzm != i34) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzo = iZzm;
                                        }
                                        str2 = str4;
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        str4 = str2;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        if (i11 == 2) {
                                            if (i11 == 5) {
                                                iZzo = i15 + 4;
                                                int i816 = zzkx.zza;
                                                zzmgVar = (zzmg) zzmoVar;
                                                zzmgVar.zzh(zzkx.zzd(bArr, i15));
                                                while (iZzo < i27) {
                                                    iZza7 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        zzmgVar.zzh(zzkx.zzd(bArr, iZza7));
                                                        iZzo = iZza7 + 4;
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            int i817 = zzkx.zza;
                                            zzmgVar2 = (zzmg) zzmoVar;
                                            iZzm = zzkx.zza(bArr, i15, zzkwVar);
                                            i35 = zzkwVar.zza;
                                            i36 = iZzm + i35;
                                            if (i36 <= bArr.length) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzmgVar2.zzi(zzmgVar2.size() + (i35 / 4));
                                            while (iZzm < i36) {
                                                zzmgVar2.zzh(zzkx.zzd(bArr, iZzm));
                                                iZzm += 4;
                                            }
                                            if (iZzm != i36) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzo = iZzm;
                                        }
                                        str2 = str4;
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        str4 = str2;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        if (i11 == 2) {
                                            if (i11 == 0) {
                                                int i818 = zzkx.zza;
                                                zzkyVar = (zzky) zzmoVar;
                                                iZzm = zzkx.zzc(bArr, i15, zzkwVar);
                                                if (zzkwVar.zzb != 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                zzkyVar.zzf(z3);
                                                while (iZzm < i27) {
                                                    iZza8 = zzkx.zza(bArr, iZzm, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        iZzm = zzkx.zzc(bArr, iZza8, zzkwVar);
                                                        if (zzkwVar.zzb != 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        zzkyVar.zzf(z4);
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            int i819 = zzkx.zza;
                                            zzkyVar2 = (zzky) zzmoVar;
                                            iZzm = zzkx.zza(bArr, i15, zzkwVar);
                                            i37 = zzkwVar.zza + iZzm;
                                            while (iZzm < i37) {
                                                iZzm = zzkx.zzc(bArr, iZzm, zzkwVar);
                                                if (zzkwVar.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                zzkyVar2.zzf(z5);
                                            }
                                            if (iZzm != i37) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzo = iZzm;
                                        str2 = str4;
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 26:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        str4 = str2;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        if (i11 == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                i42 = zzkwVar.zza;
                                                if (i42 >= 0) {
                                                    throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i42 == 0) {
                                                    obj3 = "";
                                                    zzmoVar.add(obj3);
                                                } else {
                                                    obj3 = "";
                                                    zzmoVar.add(new String(bArr, iZzo, i42, zzmp.zza));
                                                    iZzo += i42;
                                                }
                                                while (iZzo < i27) {
                                                    iZza10 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        iZzo = zzkx.zza(bArr, iZza10, zzkwVar);
                                                        i43 = zzkwVar.zza;
                                                        if (i43 >= 0) {
                                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i43 == 0) {
                                                            zzmoVar.add(obj3);
                                                        } else {
                                                            zzmoVar.add(new String(bArr, iZzo, i43, zzmp.zza));
                                                            iZzo += i43;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                i38 = zzkwVar.zza;
                                                if (i38 >= 0) {
                                                    throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i38 == 0) {
                                                    zzmoVar.add("");
                                                } else {
                                                    i39 = iZzo + i38;
                                                    if (zzos.zza(bArr, iZzo, i39)) {
                                                        throw new zzmr("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzmoVar.add(new String(bArr, iZzo, i38, zzmp.zza));
                                                    iZzo = i39;
                                                }
                                                while (iZzo < i27) {
                                                    iZza9 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        iZzo = zzkx.zza(bArr, iZza9, zzkwVar);
                                                        i40 = zzkwVar.zza;
                                                        if (i40 >= 0) {
                                                            throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i40 == 0) {
                                                            zzmoVar.add("");
                                                        } else {
                                                            i41 = iZzo + i40;
                                                            if (zzos.zza(bArr, iZzo, i41)) {
                                                                throw new zzmr("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzmoVar.add(new String(bArr, iZzo, i40, zzmp.zza));
                                                            iZzo = i41;
                                                        }
                                                    }
                                                }
                                            }
                                            str2 = str4;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        }
                                        str2 = str4;
                                        iZzo = i15;
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 27:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        if (i11 == 2) {
                                            i15 = i15;
                                            iZzo = zzkx.zzn(zzp(i9), i16 == true ? 1 : 0, bArr, i15, i2, zzmoVar, zzkwVar);
                                            zznpVar3 = this;
                                            str2 = str2;
                                        } else {
                                            i26 = i26;
                                            zznpVar3 = this;
                                            str2 = str2;
                                            iZzo = i15;
                                        }
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 28:
                                        i27 = i2;
                                        unsafe7 = unsafe8;
                                        if (i11 == 2) {
                                            i26 = i26;
                                            zznpVar3 = this;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            iZza11 = zzkx.zza(bArr, i15, zzkwVar);
                                            i44 = zzkwVar.zza;
                                            if (i44 >= 0) {
                                                throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i44 <= bArr.length - iZza11) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i44 == 0) {
                                                zzmoVar.add(zzlh.zzb);
                                            } else {
                                                zzmoVar.add(zzlh.zzh(bArr, iZza11, i44));
                                                iZza11 += i44;
                                            }
                                            while (iZza11 < i27) {
                                                iZza12 = zzkx.zza(bArr, iZza11, zzkwVar);
                                                if (i16 == zzkwVar.zza) {
                                                    iZzo = iZza11;
                                                    i26 = i26;
                                                    str2 = str2;
                                                    i15 = i15;
                                                    zznpVar3 = this;
                                                    if (iZzo != i15) {
                                                        i26 = i26;
                                                        str = str2;
                                                        i6 = iZzo;
                                                        i69 = i16 == true ? 1 : 0;
                                                        i67 = i26;
                                                        unsafe = unsafe7;
                                                        i4 = i3;
                                                        zznpVar = zznpVar3;
                                                    } else {
                                                        i26 = i26;
                                                        zznpVar4 = zznpVar3;
                                                        i69 = i16 == true ? 1 : 0;
                                                        i68 = i9;
                                                        i65 = i27;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i67 = i26;
                                                        unsafe8 = unsafe7;
                                                        i66 = i3;
                                                    }
                                                    break;
                                                } else {
                                                    iZza11 = zzkx.zza(bArr, iZza12, zzkwVar);
                                                    i45 = zzkwVar.zza;
                                                    if (i45 >= 0) {
                                                        throw new zzmr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i45 <= bArr.length - iZza11) {
                                                        throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i45 == 0) {
                                                        zzmoVar.add(zzlh.zzb);
                                                    } else {
                                                        zzmoVar.add(zzlh.zzh(bArr, iZza11, i45));
                                                        iZza11 += i45;
                                                    }
                                                }
                                            }
                                            iZzo = iZza11;
                                            i26 = i26;
                                            str2 = str2;
                                            i15 = i15;
                                            zznpVar3 = this;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i27 = i2;
                                        if (i11 == 2) {
                                            iZzl = zzkx.zzm(bArr, i15, zzmoVar, zzkwVar);
                                        } else if (i11 == 0) {
                                            unsafe7 = unsafe8;
                                            zznpVar3 = this;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            iZzl = zzkx.zzl(i16 == true ? 1 : 0, bArr, i15, i2, zzmoVar, zzkwVar);
                                        }
                                        zzmkVarZzr3 = zznpVar4.zzr(i9);
                                        zzoiVar = zznpVar4.zzl;
                                        int i910 = zznz.zza;
                                        if (zzmkVarZzr3 != null) {
                                            i46 = iZzl;
                                            unsafe7 = unsafe8;
                                            i47 = i26;
                                        } else if (zzmoVar != null) {
                                            size = zzmoVar.size();
                                            i46 = iZzl;
                                            objZzE2 = null;
                                            i48 = 0;
                                            i49 = 0;
                                            while (i48 < size) {
                                                Unsafe unsafe12 = unsafe8;
                                                num = (Integer) zzmoVar.get(i48);
                                                iIntValue2 = num.intValue();
                                                if (zzmkVarZzr3.zza(iIntValue2)) {
                                                    if (i48 != i49) {
                                                        zzmoVar.set(i49, num);
                                                    }
                                                    i49++;
                                                    i50 = i26;
                                                } else {
                                                    i50 = i26;
                                                    objZzE2 = zznz.zzE(obj4, i50, iIntValue2, objZzE2, zzoiVar);
                                                }
                                                i48++;
                                                i26 = i50;
                                                unsafe8 = unsafe12;
                                            }
                                            unsafe7 = unsafe8;
                                            i47 = i26;
                                            if (i49 != size) {
                                                zzmoVar.subList(i49, size).clear();
                                            }
                                        } else {
                                            i46 = iZzl;
                                            unsafe7 = unsafe8;
                                            i47 = i26;
                                            it = zzmoVar.iterator();
                                            objZzE = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzmkVarZzr3.zza(iIntValue)) {
                                                    objZzE = zznz.zzE(obj4, i47, iIntValue, objZzE, zzoiVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        i26 = i47;
                                        iZzo = i46;
                                        str2 = str2;
                                        i15 = i15;
                                        zznpVar3 = this;
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i27 = i2;
                                        if (i11 == 2) {
                                            if (i11 == 0) {
                                                int i911 = zzkx.zza;
                                                zzmgVar3 = (zzmg) zzmoVar;
                                                iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                                zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                while (iZzo < i27) {
                                                    iZza13 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        iZzo = zzkx.zza(bArr, iZza13, zzkwVar);
                                                        zzmgVar3.zzh(zzlj.zzb(zzkwVar.zza));
                                                    }
                                                }
                                            }
                                            unsafe7 = unsafe8;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            int i912 = zzkx.zza;
                                            zzmgVar4 = (zzmg) zzmoVar;
                                            iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                            i51 = zzkwVar.zza + iZzo;
                                            while (iZzo < i51) {
                                                iZzo = zzkx.zza(bArr, iZzo, zzkwVar);
                                                zzmgVar4.zzh(zzlj.zzb(zzkwVar.zza));
                                            }
                                            if (iZzo != i51) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        unsafe7 = unsafe8;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        str2 = str2;
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i27 = i2;
                                        if (i11 == 2) {
                                            if (i11 == 0) {
                                                int i913 = zzkx.zza;
                                                zznaVar5 = (zzna) zzmoVar;
                                                iZzo = zzkx.zzc(bArr, i15, zzkwVar);
                                                zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                while (iZzo < i27) {
                                                    iZza14 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                    if (i16 == zzkwVar.zza) {
                                                        iZzo = zzkx.zzc(bArr, iZza14, zzkwVar);
                                                        zznaVar5.zzf(zzlj.zzc(zzkwVar.zzb));
                                                    }
                                                }
                                            }
                                            unsafe7 = unsafe8;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            int i914 = zzkx.zza;
                                            zznaVar6 = (zzna) zzmoVar;
                                            iZzo = zzkx.zza(bArr, i15, zzkwVar);
                                            i52 = zzkwVar.zza + iZzo;
                                            while (iZzo < i52) {
                                                iZzo = zzkx.zzc(bArr, iZzo, zzkwVar);
                                                zznaVar6.zzf(zzlj.zzc(zzkwVar.zzb));
                                            }
                                            if (iZzo != i52) {
                                                throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        unsafe7 = unsafe8;
                                        i15 = i15;
                                        zznpVar3 = zznpVar4;
                                        str2 = str2;
                                        if (iZzo != i15) {
                                            i26 = i26;
                                            str = str2;
                                            i6 = iZzo;
                                            i69 = i16 == true ? 1 : 0;
                                            i67 = i26;
                                            unsafe = unsafe7;
                                            i4 = i3;
                                            zznpVar = zznpVar3;
                                        } else {
                                            i26 = i26;
                                            zznpVar4 = zznpVar3;
                                            i69 = i16 == true ? 1 : 0;
                                            i68 = i9;
                                            i65 = i27;
                                            i70 = i7;
                                            i71 = i8;
                                            i67 = i26;
                                            unsafe8 = unsafe7;
                                            i66 = i3;
                                        }
                                        break;
                                    default:
                                        if (i11 == 3) {
                                            i27 = i2;
                                            unsafe7 = unsafe8;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            iZzo = i15;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        } else {
                                            i53 = ((i16 == true ? 1 : 0) & (-8)) | 4;
                                            zznxVarZzp = zznpVar4.zzp(i9);
                                            iZzo = zzkx.zzi(zznxVarZzp, bArr, i15, i2, i53, zzkwVar);
                                            zzmoVar.add(zzkwVar.zzc);
                                            i54 = i2;
                                            while (iZzo < i54) {
                                                iZza15 = zzkx.zza(bArr, iZzo, zzkwVar);
                                                if (i16 == zzkwVar.zza) {
                                                    i27 = i54;
                                                    unsafe7 = unsafe8;
                                                    i15 = i15;
                                                    zznpVar3 = zznpVar4;
                                                    str2 = str2;
                                                    if (iZzo != i15) {
                                                        i26 = i26;
                                                        str = str2;
                                                        i6 = iZzo;
                                                        i69 = i16 == true ? 1 : 0;
                                                        i67 = i26;
                                                        unsafe = unsafe7;
                                                        i4 = i3;
                                                        zznpVar = zznpVar3;
                                                    } else {
                                                        i26 = i26;
                                                        zznpVar4 = zznpVar3;
                                                        i69 = i16 == true ? 1 : 0;
                                                        i68 = i9;
                                                        i65 = i27;
                                                        i70 = i7;
                                                        i71 = i8;
                                                        i67 = i26;
                                                        unsafe8 = unsafe7;
                                                        i66 = i3;
                                                    }
                                                } else {
                                                    iZzo = zzkx.zzi(zznxVarZzp, bArr, iZza15, i2, i53, zzkwVar);
                                                    zzmoVar.add(zzkwVar.zzc);
                                                    i54 = i54;
                                                    i53 = i53;
                                                }
                                                break;
                                            }
                                            i27 = i54;
                                            unsafe7 = unsafe8;
                                            i15 = i15;
                                            zznpVar3 = zznpVar4;
                                            str2 = str2;
                                            if (iZzo != i15) {
                                                i26 = i26;
                                                str = str2;
                                                i6 = iZzo;
                                                i69 = i16 == true ? 1 : 0;
                                                i67 = i26;
                                                unsafe = unsafe7;
                                                i4 = i3;
                                                zznpVar = zznpVar3;
                                            } else {
                                                i26 = i26;
                                                zznpVar4 = zznpVar3;
                                                i69 = i16 == true ? 1 : 0;
                                                i68 = i9;
                                                i65 = i27;
                                                i70 = i7;
                                                i71 = i8;
                                                i67 = i26;
                                                unsafe8 = unsafe7;
                                                i66 = i3;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                unsafe2 = unsafe8;
                                i18 = i67;
                                str3 = str2;
                                i19 = i15;
                                zznpVar2 = zznpVar4;
                                if (iZzz == 50) {
                                    i69 = i16 == true ? 1 : 0;
                                    j2 = iArr[i9 + 2] & 1048575;
                                    switch (iZzz) {
                                        case 51:
                                            zznpVar = this;
                                            obj4 = obj;
                                            i9 = i9;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 1) {
                                                iZza = i19 + 8;
                                                unsafe.putObject(obj4, j, Double.valueOf(Double.longBitsToDouble(zzkx.zze(bArr, i19))));
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZza;
                                            } else {
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 52:
                                            zznpVar = this;
                                            obj4 = obj;
                                            i9 = i9;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 5) {
                                                iZza = i19 + 4;
                                                unsafe.putObject(obj4, j, Float.valueOf(Float.intBitsToFloat(zzkx.zzd(bArr, i19))));
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZza;
                                            } else {
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 53:
                                        case 54:
                                            zznpVar = this;
                                            obj4 = obj;
                                            i9 = i9;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 0) {
                                                iZzc = zzkx.zzc(bArr, i19, zzkwVar);
                                                unsafe.putObject(obj4, j, Long.valueOf(zzkwVar.zzb));
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZzc;
                                            } else {
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 55:
                                        case 62:
                                            zznpVar = this;
                                            obj4 = obj;
                                            i9 = i9;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 0) {
                                                iZza = zzkx.zza(bArr, i19, zzkwVar);
                                                unsafe.putObject(obj4, j, Integer.valueOf(zzkwVar.zza));
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZza;
                                            } else {
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 56:
                                        case 65:
                                            zznpVar = this;
                                            obj4 = obj;
                                            i9 = i9;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 1) {
                                                iZza = i19 + 8;
                                                unsafe.putObject(obj4, j, Long.valueOf(zzkx.zze(bArr, i19)));
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZza;
                                            } else {
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 57:
                                        case 64:
                                            zznpVar = this;
                                            obj4 = obj;
                                            i9 = i9;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 5) {
                                                iZza = i19 + 4;
                                                unsafe.putObject(obj4, j, Integer.valueOf(zzkx.zzd(bArr, i19)));
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZza;
                                            } else {
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 58:
                                            zznpVar = this;
                                            obj4 = obj;
                                            i9 = i9;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 0) {
                                                iZzc = zzkx.zzc(bArr, i19, zzkwVar);
                                                if (zzkwVar.zzb != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                unsafe.putObject(obj4, j, Boolean.valueOf(z2));
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZzc;
                                            } else {
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 59:
                                            zznpVar = this;
                                            obj4 = obj;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            if (i11 == 2) {
                                                iZza = zzkx.zza(bArr, i19, zzkwVar);
                                                i20 = zzkwVar.zza;
                                                if (i20 == 0) {
                                                    unsafe.putObject(obj4, j, "");
                                                } else {
                                                    i21 = iZza + i20;
                                                    if ((i13 & 536870912) == 0) {
                                                    }
                                                    unsafe.putObject(obj4, j, new String(bArr, iZza, i20, zzmp.zza));
                                                    iZza = i21;
                                                }
                                                unsafe.putInt(obj4, j2, i67);
                                                iZzo = iZza;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                            }
                                            i9 = i9;
                                            iZzo = i19;
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 60:
                                            zznpVar = this;
                                            obj4 = obj;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe3 = unsafe2;
                                            if (i11 == 2) {
                                                Object objZzu3 = zznpVar.zzu(obj4, i67, i9);
                                                unsafe = unsafe3;
                                                iZzo = zzkx.zzj(objZzu3, zznpVar.zzp(i9), bArr, i19, i2, zzkwVar);
                                                zznpVar.zzv(obj4, i67, i9, objZzu3);
                                                i69 = i69 == true ? 1 : 0;
                                                i9 = i9;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                            }
                                            unsafe = unsafe3;
                                            i9 = i9;
                                            iZzo = i19;
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 61:
                                            zznpVar = this;
                                            obj4 = obj;
                                            str = str3;
                                            i69 = i69 == true ? 1 : 0;
                                            i67 = i18;
                                            unsafe3 = unsafe2;
                                            if (i11 == 2) {
                                                iZzg = zzkx.zzg(bArr, i19, zzkwVar);
                                                unsafe3.putObject(obj4, j, zzkwVar.zzc);
                                                unsafe3.putInt(obj4, j2, i67);
                                                iZzo = iZzg;
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                            }
                                            unsafe = unsafe3;
                                            i9 = i9;
                                            iZzo = i19;
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 63:
                                            zznpVar = this;
                                            obj4 = obj;
                                            str = str3;
                                            i67 = i18;
                                            unsafe3 = unsafe2;
                                            if (i11 == 0) {
                                                iZzg = zzkx.zza(bArr, i19, zzkwVar);
                                                i22 = zzkwVar.zza;
                                                zzmkVarZzr2 = zznpVar.zzr(i9);
                                                if (zzmkVarZzr2 != null) {
                                                    i69 = i69 == true ? 1 : 0;
                                                    unsafe3.putObject(obj4, j, Integer.valueOf(i22));
                                                    unsafe3.putInt(obj4, j2, i67);
                                                } else {
                                                    i69 = i69 == true ? 1 : 0;
                                                    unsafe3.putObject(obj4, j, Integer.valueOf(i22));
                                                    unsafe3.putInt(obj4, j2, i67);
                                                }
                                                iZzo = iZzg;
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                            }
                                            unsafe = unsafe3;
                                            i9 = i9;
                                            i69 = i69 == true ? 1 : 0;
                                            iZzo = i19;
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 66:
                                            zznpVar = this;
                                            obj4 = obj;
                                            str = str3;
                                            i67 = i18;
                                            unsafe3 = unsafe2;
                                            if (i11 == 0) {
                                                iZza2 = zzkx.zza(bArr, i19, zzkwVar);
                                                unsafe3.putObject(obj4, j, Integer.valueOf(zzlj.zzb(zzkwVar.zza)));
                                                unsafe3.putInt(obj4, j2, i67);
                                                iZzo = iZza2;
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                i69 = i69 == true ? 1 : 0;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                            }
                                            unsafe = unsafe3;
                                            i9 = i9;
                                            i69 = i69 == true ? 1 : 0;
                                            iZzo = i19;
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 67:
                                            zznpVar = this;
                                            obj4 = obj;
                                            str = str3;
                                            i67 = i18;
                                            if (i11 == 0) {
                                                iZza2 = zzkx.zzc(bArr, i19, zzkwVar);
                                                unsafe3 = unsafe2;
                                                unsafe3.putObject(obj4, j, Long.valueOf(zzlj.zzc(zzkwVar.zzb)));
                                                unsafe3.putInt(obj4, j2, i67);
                                                iZzo = iZza2;
                                                unsafe = unsafe3;
                                                i9 = i9;
                                                i69 = i69 == true ? 1 : 0;
                                                if (iZzo != i19) {
                                                    i4 = i3;
                                                    i6 = iZzo;
                                                    i9 = i9;
                                                } else {
                                                    i66 = i3;
                                                    zznpVar4 = zznpVar;
                                                    i67 = i67;
                                                    unsafe8 = unsafe;
                                                    i70 = i7;
                                                    i71 = i8;
                                                    i68 = i9;
                                                }
                                                i65 = i2;
                                            }
                                            unsafe = unsafe2;
                                            iZzo = i19;
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        case 68:
                                            if (i11 == 3) {
                                                int i915 = ((i69 == true ? 1 : 0) & (-8)) | 4;
                                                obj4 = obj;
                                                Object objZzu4 = zzu(obj4, i18, i9);
                                                str = str3;
                                                i67 = i18;
                                                iZzo = zzkx.zzk(objZzu4, zzp(i9), bArr, i19, i2, i915, zzkwVar);
                                                zzv(obj4, i67, i9, objZzu4);
                                                zznpVar = this;
                                                i9 = i9;
                                                i69 = i69 == true ? 1 : 0;
                                                unsafe = unsafe2;
                                            } else {
                                                obj4 = obj;
                                                str = str3;
                                                i67 = i18;
                                                zznpVar = this;
                                                unsafe = unsafe2;
                                                iZzo = i19;
                                            }
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                        default:
                                            zznpVar = this;
                                            obj4 = obj;
                                            str = str3;
                                            i67 = i18;
                                            unsafe = unsafe2;
                                            iZzo = i19;
                                            if (iZzo != i19) {
                                                i4 = i3;
                                                i6 = iZzo;
                                                i9 = i9;
                                            } else {
                                                i66 = i3;
                                                zznpVar4 = zznpVar;
                                                i67 = i67;
                                                unsafe8 = unsafe;
                                                i70 = i7;
                                                i71 = i8;
                                                i68 = i9;
                                            }
                                            i65 = i2;
                                            break;
                                    }
                                } else {
                                    if (i11 == 2) {
                                        Object objZzq2 = zznpVar2.zzq(i9);
                                        unsafe5 = unsafe2;
                                        object = unsafe5.getObject(obj4, j);
                                        if (!((zzng) object).zze()) {
                                            zzng zzngVarZzc2 = zzng.zza().zzc();
                                            zznh.zza(zzngVarZzc2, object);
                                            unsafe5.putObject(obj4, j, zzngVarZzc2);
                                            object = zzngVarZzc2;
                                        }
                                        zzne zzneVarZze2 = ((zznf) objZzq2).zze();
                                        zzng zzngVar5 = (zzng) object;
                                        int iZza19 = zzkx.zza(bArr, i19, zzkwVar);
                                        i23 = zzkwVar.zza;
                                        if (i23 >= 0) {
                                        }
                                        throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                    }
                                    unsafe4 = unsafe2;
                                }
                            }
                        } else if (i11 == 2) {
                            zzmoVarZzg2 = (zzmo) unsafe8.getObject(obj4, j);
                            if (!zzmoVarZzg2.zza()) {
                                size2 = zzmoVarZzg2.size();
                                if (size2 == 0) {
                                    i55 = 10;
                                } else {
                                    i55 = size2 + size2;
                                }
                                zzmoVarZzg2 = zzmoVarZzg2.zzg(i55);
                                unsafe8.putObject(obj4, j, zzmoVarZzg2);
                            }
                            i8 = i14;
                            iZzo = zzkx.zzn(zznpVar4.zzp(i9), i16 == true ? 1 : 0, bArr, i15, i2, zzmoVarZzg2, zzkwVar);
                            i69 = i16 == true ? 1 : 0;
                            i68 = i9;
                            i70 = i17;
                            i71 = i8;
                            i65 = i2;
                            i66 = i3;
                        } else {
                            i8 = i14;
                            unsafe4 = unsafe8;
                            i18 = i67;
                            i7 = i17;
                            str3 = str2;
                            i19 = i15;
                        }
                        zznpVar = this;
                        obj4 = obj;
                        i4 = i3;
                        i6 = i19;
                        str = str3;
                        i69 = i16 == true ? 1 : 0;
                        i67 = i18;
                        unsafe = unsafe4;
                    }
                }
                if (i69 == i4) {
                }
                if (zznpVar.zzh) {
                    zzlrVar = zzkwVar.zzd;
                    int i106 = zzlr.zzb;
                    int i107 = zznu.zza;
                    if (zzlrVar != zzlr.zza) {
                        zznmVar = zznpVar.zzg;
                        int i108 = zzkx.zza;
                        if (zzlrVar.zzb(zznmVar, i67) == null) {
                            throw null;
                        }
                        i10 = i69;
                        iZzo = zzkx.zzo(i69 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                    } else {
                        i10 = i69;
                        iZzo = zzkx.zzo(i10 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                    }
                } else {
                    i10 = i69;
                    iZzo = zzkx.zzo(i10 == true ? 1 : 0, bArr, i6, i2, zzg(obj), zzkwVar);
                }
                i69 = i10;
                i68 = i9;
                i67 = i67;
                unsafe8 = unsafe;
                i70 = i7;
                i71 = i8;
                i66 = i4;
                zznpVar4 = zznpVar;
                i65 = i2;
            } else {
                zznpVar = zznpVar4;
                str = "Failed to parse the message.";
                i4 = i66;
                unsafe = unsafe8;
            }
        }
        if (i71 != 1048575) {
            unsafe.putInt(obj4, i71, i70);
        }
        int i109 = zznpVar.zzj;
        ?? Zza = 0;
        while (i109 < zznpVar.zzk) {
            int[] iArr2 = zznpVar.zzi;
            zzoi zzoiVar2 = zznpVar.zzl;
            int[] iArr3 = zznpVar.zzc;
            int i110 = iArr2[i109];
            int i111 = iArr3[i110];
            Object objZzn = zzop.zzn(obj4, zznpVar.zzx(i110) & 1048575);
            if (objZzn != null && (zzmkVarZzr = zznpVar.zzr(i110)) != null) {
                zzne zzneVarZze3 = ((zznf) zznpVar.zzq(i110)).zze();
                Iterator it2 = ((zzng) objZzn).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!zzmkVarZzr.zza(((Integer) entry.getValue()).intValue())) {
                        if (Zza == 0) {
                            Zza = zzoiVar2.zza(obj4);
                        }
                        int iZzc5 = zznf.zzc(zzneVarZze3, entry.getKey(), entry.getValue());
                        zzlh zzlhVar = zzlh.zzb;
                        byte[] bArr2 = new byte[iZzc5];
                        int i112 = zzlm.zzb;
                        zzoi zzoiVar3 = zzoiVar2;
                        zzlk zzlkVar = new zzlk(bArr2, 0, iZzc5);
                        try {
                            zznf.zzb(zzlkVar, zzneVarZze3, entry.getKey(), entry.getValue());
                            ((zzoj) Zza).zzk((i111 << 3) | 2, zzle.zza(zzlkVar, bArr2));
                            it2.remove();
                            zzoiVar2 = zzoiVar3;
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
            i109++;
            Zza = (zzoj) Zza;
        }
        if (Zza != 0) {
            ((zzmf) obj4).zzc = Zza;
        }
        if (i4 != 0) {
            String str5 = str;
            if (iZzo > i2 || i69 != i4) {
                throw new zzmr(str5);
            }
        } else if (iZzo != i2) {
            throw new zzmr(str);
        }
        return iZzo;
    }

    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzkw zzkwVar) throws IOException {
        zzh(obj, bArr, i, i2, 0, zzkwVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final void zzj(Object obj) {
        if (zzA(obj)) {
            if (obj instanceof zzmf) {
                zzmf zzmfVar = (zzmf) obj;
                zzmfVar.zzcm(Integer.MAX_VALUE);
                zzmfVar.zza = 0;
                zzmfVar.zzcg();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzx = zzx(i);
                int i2 = 1048575 & iZzx;
                int iZzz = zzz(iZzx);
                long j = i2;
                if (iZzz != 9) {
                    if (iZzz != 60 && iZzz != 68) {
                        switch (iZzz) {
                            case 17:
                                if (zzJ(obj, i)) {
                                    zzp(i).zzj(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzmo) zzop.zzn(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzng) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzL(obj, iArr[i], i)) {
                        zzp(i).zzj(zzb.getObject(obj, j));
                    }
                } else if (zzJ(obj, i)) {
                    zzp(i).zzj(zzb.getObject(obj, j));
                }
            }
            this.zzl.zzb(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1 A[LOOP:2: B:53:0x00e0->B:58:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x010e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zznx
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        List list;
        zznx zznxVarZzp;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzx = zzx(i7);
            int i9 = iArr2[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i2 = i4;
                i = i10;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZzx) != 0 && !zzI(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzz = zzz(iZzx);
            if (iZzz == 9 || iZzz == 17) {
                if (zzI(obj, i7, i, i2, i11) && !zzw(obj, iZzx, zzp(i7))) {
                    return false;
                }
            } else if (iZzz == 27) {
                list = (List) zzop.zzn(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zznxVarZzp = zzp(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zznxVarZzp.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzz == 60 || iZzz == 68) {
                if (zzL(obj, i8, i7) && !zzw(obj, iZzx, zzp(i7))) {
                    return false;
                }
            } else if (iZzz == 49) {
                list = (List) zzop.zzn(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    zznxVarZzp = zzp(i7);
                    while (i3 < list.size()) {
                        if (!zznxVarZzp.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzz != 50) {
                continue;
            } else {
                zzng zzngVar = (zzng) zzop.zzn(obj, iZzx & 1048575);
                if (!zzngVar.isEmpty() && ((zznf) zzq(i7)).zze().zzc.zza() == zzou.MESSAGE) {
                    zznx zznxVarZzb = null;
                    for (Object obj2 : zzngVar.values()) {
                        if (zznxVarZzb == null) {
                            zznxVarZzb = zznu.zza().zzb(obj2.getClass());
                        }
                        if (!zznxVarZzb.zzk(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzmc) obj).zzb.zze();
    }
}
