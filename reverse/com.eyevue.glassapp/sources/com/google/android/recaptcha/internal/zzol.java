package com.google.android.recaptcha.internal;

import defpackage.nu2;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzol<T> implements zzow<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzps.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzoi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzpl zzm;
    private final zzmp zzn;

    private zzol(int[] iArr, Object[] objArr, int i, int i2, zzoi zzoiVar, boolean z, int[] iArr2, int i3, int i4, zzoo zzooVar, zznv zznvVar, zzpl zzplVar, zzmp zzmpVar, zzod zzodVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzoiVar instanceof zznd;
        boolean z2 = false;
        if (zzmpVar != null && (zzoiVar instanceof zzna)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zzplVar;
        this.zzn = zzmpVar;
        this.zzg = zzoiVar;
    }

    private final Object zzA(Object obj, int i) {
        zzow zzowVarZzx = zzx(i);
        int iZzu = zzu(i) & 1048575;
        if (!zzN(obj, i)) {
            return zzowVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzowVarZzx.zze();
        if (object != null) {
            zzowVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i, int i2) {
        zzow zzowVarZzx = zzx(i2);
        if (!zzR(obj, i, i2)) {
            return zzowVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i2) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzowVarZzx.zze();
        if (object != null) {
            zzowVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i) {
        if (zzN(obj2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzow zzowVarZzx = zzx(i);
            if (!zzN(obj, i)) {
                if (zzQ(object)) {
                    Object objZze = zzowVarZzx.zze();
                    zzowVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzowVarZzx.zze();
                zzowVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzowVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzR(obj2, i2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzow zzowVarZzx = zzx(i);
            if (!zzR(obj, i2, i)) {
                if (zzQ(object)) {
                    Object objZze = zzowVarZzx.zze();
                    zzowVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzowVarZzx.zze();
                zzowVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzowVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i, zzov zzovVar) throws IOException {
        long j = i & 1048575;
        if (zzM(i)) {
            zzps.zzs(obj, j, zzovVar.zzs());
        } else if (this.zzi) {
            zzps.zzs(obj, j, zzovVar.zzr());
        } else {
            zzps.zzs(obj, j, zzovVar.zzp());
        }
    }

    private final void zzH(Object obj, int i) {
        int iZzr = zzr(i);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzps.zzq(obj, j, (1 << (iZzr >>> 20)) | zzps.zzc(obj, j));
    }

    private final void zzI(Object obj, int i, int i2) {
        zzps.zzq(obj, zzr(i2) & 1048575, i);
    }

    private final void zzJ(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzu(i) & 1048575, obj2);
        zzH(obj, i);
    }

    private final void zzK(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzI(obj, i, i2);
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        return zzN(obj, i) == zzN(obj2, i);
    }

    private static boolean zzM(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i) {
        int iZzr = zzr(i);
        long j = iZzr & 1048575;
        if (j != 1048575) {
            return (zzps.zzc(obj, j) & (1 << (iZzr >>> 20))) != 0;
        }
        int iZzu = zzu(i);
        long j2 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzps.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzps.zzb(obj, j2)) != 0;
            case 2:
                return zzps.zzd(obj, j2) != 0;
            case 3:
                return zzps.zzd(obj, j2) != 0;
            case 4:
                return zzps.zzc(obj, j2) != 0;
            case 5:
                return zzps.zzd(obj, j2) != 0;
            case 6:
                return zzps.zzc(obj, j2) != 0;
            case 7:
                return zzps.zzw(obj, j2);
            case 8:
                Object objZzf = zzps.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzle) {
                    return !zzle.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzps.zzf(obj, j2) != null;
            case 10:
                return !zzle.zzb.equals(zzps.zzf(obj, j2));
            case 11:
                return zzps.zzc(obj, j2) != 0;
            case 12:
                return zzps.zzc(obj, j2) != 0;
            case 13:
                return zzps.zzc(obj, j2) != 0;
            case 14:
                return zzps.zzd(obj, j2) != 0;
            case 15:
                return zzps.zzc(obj, j2) != 0;
            case 16:
                return zzps.zzd(obj, j2) != 0;
            case 17:
                return zzps.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzN(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzP(Object obj, int i, zzow zzowVar) {
        return zzowVar.zzl(zzps.zzf(obj, i & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zznd) {
            return ((zznd) obj).zzL();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i, int i2) {
        return zzps.zzc(obj, (long) (zzr(i2) & 1048575)) == i;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzps.zzf(obj, j)).booleanValue();
    }

    private static final void zzT(int i, Object obj, zzpy zzpyVar) throws IOException {
        if (obj instanceof String) {
            zzpyVar.zzG(i, (String) obj);
        } else {
            zzpyVar.zzd(i, (zzle) obj);
        }
    }

    public static zzpm zzd(Object obj) {
        zznd zzndVar = (zznd) obj;
        zzpm zzpmVar = zzndVar.zzc;
        if (zzpmVar != zzpm.zzc()) {
            return zzpmVar;
        }
        zzpm zzpmVarZzf = zzpm.zzf();
        zzndVar.zzc = zzpmVarZzf;
        return zzpmVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:170:0x0349  */
    /* JADX WARN: Code duplicated, block: B:185:0x0396  */
    /* JADX WARN: Code duplicated, block: B:188:0x039f  */
    public static zzol zzm(Class cls, zzof zzofVar, zzoo zzooVar, zznv zznvVar, zzpl zzplVar, zzmp zzmpVar, zzod zzodVar) {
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
        Field fieldZzC;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldZzC2;
        int i28;
        Object obj2;
        Field fieldZzC3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zzofVar instanceof zzou)) {
            throw null;
        }
        zzou zzouVar = (zzou) zzofVar;
        String strZzd = zzouVar.zzd();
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
        Object[] objArrZze = zzouVar.zze();
        Class<?> cls2 = zzouVar.zza().getClass();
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
                        if (zzouVar.zzc() == 1 || i78 != 0) {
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
                        fieldZzC2 = (Field) obj;
                    } else {
                        fieldZzC2 = zzC(cls2, (String) obj);
                        objArrZze[i27] = fieldZzC2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                    i28 = i27 + 1;
                    obj2 = objArrZze[i28];
                    int i88 = i78;
                    if (obj2 instanceof Field) {
                        fieldZzC3 = (Field) obj2;
                    } else {
                        fieldZzC3 = zzC(cls2, (String) obj2);
                        objArrZze[i28] = fieldZzC3;
                    }
                    i18 = i4;
                    i19 = i85;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC3);
                    i20 = 0;
                    strZzd = strZzd;
                    zzouVar = zzouVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i88;
                }
                i4 = i26;
                i27 = iCharAt12 + iCharAt12;
                obj = objArrZze[i27];
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i27] = fieldZzC2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzC2);
                i28 = i27 + 1;
                obj2 = objArrZze[i28];
                int i89 = i78;
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i28] = fieldZzC3;
                }
                i18 = i4;
                i19 = i85;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC3);
                i20 = 0;
                strZzd = strZzd;
                zzouVar = zzouVar;
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = i89;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i4]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldZzC4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i24 = i4 + 2;
                            i23 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            zzouVar = zzouVar;
                            if (zzouVar.zzc() == 1 || i78 != 0) {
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
                                zzouVar = zzouVar;
                            } else {
                                i18 = i92;
                                i64 = i93;
                                i78 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
                                fieldZzC = (Field) obj3;
                            } else {
                                fieldZzC = zzC(cls2, (String) obj3);
                                objArrZze[i99] = fieldZzC;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
            zzouVar = zzouVar;
            i34 = i19;
            i2 = i17;
            c = 55296;
        }
        return new zzol(iArr3, objArr, i2, i5, zzouVar.zza(), false, iArr, i3, i62, zzooVar, zznvVar, zzplVar, zzmpVar, zzodVar);
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzps.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzps.zzf(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzps.zzf(obj, j)).intValue();
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final int zzr(int i) {
        return this.zzc[i + 2];
    }

    private final int zzs(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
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

    private static int zzt(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzu(int i) {
        return this.zzc[i + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzps.zzf(obj, j)).longValue();
    }

    private final zznh zzw(int i) {
        int i2 = i / 3;
        return (zznh) this.zzd[i2 + i2 + 1];
    }

    private final zzow zzx(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzow zzowVar = (zzow) objArr[i3];
        if (zzowVar != null) {
            return zzowVar;
        }
        zzow zzowVarZzb = zzos.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzowVarZzb;
        return zzowVarZzb;
    }

    private final Object zzy(Object obj, int i, Object obj2, zzpl zzplVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzf = zzps.zzf(obj, zzu(i) & 1048575);
        if (objZzf == null || zzw(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0484  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v256, types: [int] */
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
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r0v279 */
    /* JADX WARN: Type inference failed for: r0v280 */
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
    /* JADX WARN: Type inference failed for: r1v118, types: [int] */
    /* JADX WARN: Type inference failed for: r1v121, types: [int] */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v169 */
    /* JADX WARN: Type inference failed for: r1v170 */
    /* JADX WARN: Type inference failed for: r1v78, types: [int] */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37, types: [int] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v42, types: [int] */
    /* JADX WARN: Type inference failed for: r2v46, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55, types: [int] */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v39, types: [int] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v46, types: [int] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [int] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final int zza(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzA;
        int iZzA2;
        int iZzA3;
        int iZzB;
        int iZzA4;
        int iZzA5;
        int iZzd;
        int iZzA6;
        ?? Zzg;
        int size;
        int iZzA7;
        int iZzz;
        int iZzz2;
        ?? r3;
        int iZzy;
        ?? ZzA;
        ?? Zzh;
        int iZze;
        int iZzA8;
        int iZzA9;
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
        while (i3 < this.zzc.length) {
            int iZzu = zzu(i3);
            int iZzt = zzt(iZzu);
            int[] iArr = this.zzc;
            int i6 = iArr[i3];
            int i7 = iArr[i3 + 2];
            int i8 = i7 & i2;
            if (iZzt <= 17) {
                if (i8 != i5) {
                    i5 = i8;
                    r1 = i8 == i2 ? z : unsafe.getInt(obj, i8);
                }
                i = i5;
                r16 = r1;
                r5 = 1 << (i7 >>> 20);
            } else {
                r1 = r2;
                i = i5;
                r16 = r2;
                r5 = z;
            }
            int i9 = iZzu & i2;
            if (iZzt >= zzmu.zzJ.zza()) {
                zzmu.zzW.zza();
            }
            long j = i9;
            switch (iZzt) {
                case 0:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA = zzln.zzA(i6 << 3);
                        Zzh = iZzA + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 1:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA2 = zzln.zzA(i6 << 3);
                        Zzh = iZzA2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 2:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(j2);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 3:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(j3);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 4:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(j4);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 5:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA = zzln.zzA(i6 << 3);
                        Zzh = iZzA + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 6:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA2 = zzln.zzA(i6 << 3);
                        Zzh = iZzA2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 7:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA4 = zzln.zzA(i6 << 3);
                        Zzh = iZzA4 + 1;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 8:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i10 = i6 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzle) {
                            iZzA5 = zzln.zzA(i10);
                            iZzd = ((zzle) object).zzd();
                            iZzA6 = zzln.zzA(iZzd);
                            Zzh = iZzA5 + iZzA6 + iZzd;
                            i4 += Zzh;
                        } else {
                            iZzA3 = zzln.zzA(i10);
                            iZzB = zzln.zzz((String) object);
                            Zzh = iZzA3 + iZzB;
                            i4 += Zzh;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 9:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzh = zzoy.zzh(i6, unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 10:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzle zzleVar = (zzle) unsafe.getObject(obj, j);
                        iZzA5 = zzln.zzA(i6 << 3);
                        iZzd = zzleVar.zzd();
                        iZzA6 = zzln.zzA(iZzd);
                        Zzh = iZzA5 + iZzA6 + iZzd;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 11:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = unsafe.getInt(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzA(i11);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 12:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(j5);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 13:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA2 = zzln.zzA(i6 << 3);
                        Zzh = iZzA2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 14:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA = zzln.zzA(i6 << 3);
                        Zzh = iZzA + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 15:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzA((i12 >> 31) ^ (i12 + i12));
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 16:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB((j6 >> 63) ^ (j6 + j6));
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 17:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzh = zzln.zzw(i6, (zzoi) unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 18:
                    Zzh = zzoy.zzd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 19:
                    Zzh = zzoy.zzb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zzoy.zza;
                    if (list.size() == 0) {
                        Zzg = z;
                    } else {
                        Zzg = zzoy.zzg(list) + (list.size() * zzln.zzA(i6 << 3));
                    }
                    i4 += Zzg;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i14 = zzoy.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzA3 = zzoy.zzl(list2);
                        iZzA7 = zzln.zzA(i6 << 3);
                        iZzB = size * iZzA7;
                        Zzh = iZzA3 + iZzB;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i15 = zzoy.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzA3 = zzoy.zzf(list3);
                        iZzA7 = zzln.zzA(i6 << 3);
                        iZzB = size * iZzA7;
                        Zzh = iZzA3 + iZzB;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 23:
                    Zzh = zzoy.zzd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 24:
                    Zzh = zzoy.zzb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i16 = zzoy.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzh = z;
                    } else {
                        Zzh = size2 * (zzln.zzA(i6 << 3) + 1);
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i17 = zzoy.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzg = z;
                    } else {
                        int iZzA10 = zzln.zzA(i6 << 3) * size3;
                        if (r0 instanceof zznu) {
                            zznu zznuVar = (zznu) r0;
                            for (?? r7 = z; r7 < size3; r7++) {
                                Object objZzc = zznuVar.zzc();
                                if (objZzc instanceof zzle) {
                                    Zzg = iZzA10;
                                    int iZzd2 = ((zzle) objZzc).zzd();
                                    iZzz2 = Zzg + zzln.zzA(iZzd2) + iZzd2;
                                } else {
                                    Zzg = iZzA10;
                                    iZzz2 = Zzg + zzln.zzz((String) objZzc);
                                }
                                Zzg = iZzz2;
                            }
                            Zzg = iZzA10;
                        } else {
                            for (?? r8 = z; r8 < size3; r8++) {
                                Object obj2 = r0.get(r8);
                                if (obj2 instanceof zzle) {
                                    Zzg = iZzA10;
                                    int iZzd3 = ((zzle) obj2).zzd();
                                    iZzz = Zzg + zzln.zzA(iZzd3) + iZzd3;
                                } else {
                                    Zzg = iZzA10;
                                    iZzz = Zzg + zzln.zzz((String) obj2);
                                }
                                Zzg = iZzz;
                            }
                            Zzg = iZzA10;
                        }
                    }
                    i4 += Zzg;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 27:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx = zzx(i3);
                    int i18 = zzoy.zza;
                    int size4 = r9.size();
                    if (size4 == 0) {
                        r3 = z;
                    } else {
                        int iZzA11 = zzln.zzA(i6 << 3) * size4;
                        for (?? r10 = z; r10 < size4; r10++) {
                            Object obj3 = r9.get(r10);
                            if (obj3 instanceof zznt) {
                                r3 = iZzA11;
                                int iZza = ((zznt) obj3).zza();
                                iZzy = (r3 == true ? 1 : 0) + zzln.zzA(iZza) + iZza;
                            } else {
                                r3 = iZzA11;
                                iZzy = (r3 == true ? 1 : 0) + zzln.zzy((zzoi) obj3, zzowVarZzx);
                            }
                            r3 = iZzy;
                        }
                        r3 = iZzA11;
                    }
                    i4 += r3;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 28:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    int i19 = zzoy.zza;
                    int size5 = r11.size();
                    if (size5 == 0) {
                        ZzA = z;
                    } else {
                        ZzA = size5 * zzln.zzA(i6 << 3);
                        for (?? r12 = z; r12 < r11.size(); r12++) {
                            int iZzd4 = ((zzle) r11.get(r12)).zzd();
                            ZzA += zzln.zzA(iZzd4) + iZzd4;
                        }
                    }
                    i4 += ZzA;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i20 = zzoy.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzA3 = zzoy.zzk(list5);
                        iZzA7 = zzln.zzA(i6 << 3);
                        iZzB = size * iZzA7;
                        Zzh = iZzA3 + iZzB;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i21 = zzoy.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzA3 = zzoy.zza(list6);
                        iZzA7 = zzln.zzA(i6 << 3);
                        iZzB = size * iZzA7;
                        Zzh = iZzA3 + iZzB;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 31:
                    Zzh = zzoy.zzb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 32:
                    Zzh = zzoy.zzd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i22 = zzoy.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzA3 = zzoy.zzi(list7);
                        iZzA7 = zzln.zzA(i6 << 3);
                        iZzB = size * iZzA7;
                        Zzh = iZzA3 + iZzB;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i23 = zzoy.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzA3 = zzoy.zzj(list8);
                        iZzA7 = zzln.zzA(i6 << 3);
                        iZzB = size * iZzA7;
                        Zzh = iZzA3 + iZzB;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 35:
                    iZze = zzoy.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 36:
                    iZze = zzoy.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 37:
                    iZze = zzoy.zzg((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 38:
                    iZze = zzoy.zzl((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 39:
                    iZze = zzoy.zzf((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 40:
                    iZze = zzoy.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 41:
                    iZze = zzoy.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i24 = zzoy.zza;
                    iZze = list9.size();
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 43:
                    iZze = zzoy.zzk((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 44:
                    iZze = zzoy.zza((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 45:
                    iZze = zzoy.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 46:
                    iZze = zzoy.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 47:
                    iZze = zzoy.zzi((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 48:
                    iZze = zzoy.zzj((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA8 = zzln.zzA(i6 << 3);
                        iZzA9 = zzln.zzA(iZze);
                        ZzA = iZzA8 + iZzA9 + iZze;
                        i4 += ZzA;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 49:
                    ?? r13 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx2 = zzx(i3);
                    int i25 = zzoy.zza;
                    int size6 = r13.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        while (r6 < size6) {
                            r6 = z2;
                            int iZzw = zzln.zzw(i6, (zzoi) r13.get(r6), zzowVarZzx2);
                            r6++;
                            r4 = (r4 == true ? 1 : 0) + iZzw;
                        }
                        r6 = z2;
                    }
                    i4 += r4;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 50:
                    zzoc zzocVar = (zzoc) unsafe.getObject(obj, j);
                    if (zzocVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzocVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                case 51:
                    if (zzR(obj, i6, i3)) {
                        iZzA = zzln.zzA(i6 << 3);
                        Zzh = iZzA + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 52:
                    if (zzR(obj, i6, i3)) {
                        iZzA2 = zzln.zzA(i6 << 3);
                        Zzh = iZzA2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 53:
                    if (zzR(obj, i6, i3)) {
                        long jZzv = zzv(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(jZzv);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 54:
                    if (zzR(obj, i6, i3)) {
                        long jZzv2 = zzv(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(jZzv2);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 55:
                    if (zzR(obj, i6, i3)) {
                        long jZzp = zzp(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(jZzp);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 56:
                    if (zzR(obj, i6, i3)) {
                        iZzA = zzln.zzA(i6 << 3);
                        Zzh = iZzA + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 57:
                    if (zzR(obj, i6, i3)) {
                        iZzA2 = zzln.zzA(i6 << 3);
                        Zzh = iZzA2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 58:
                    if (zzR(obj, i6, i3)) {
                        iZzA4 = zzln.zzA(i6 << 3);
                        Zzh = iZzA4 + 1;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 59:
                    if (zzR(obj, i6, i3)) {
                        int i26 = i6 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzle) {
                            iZzA5 = zzln.zzA(i26);
                            iZzd = ((zzle) object2).zzd();
                            iZzA6 = zzln.zzA(iZzd);
                            Zzh = iZzA5 + iZzA6 + iZzd;
                            i4 += Zzh;
                        } else {
                            iZzA3 = zzln.zzA(i26);
                            iZzB = zzln.zzz((String) object2);
                            Zzh = iZzA3 + iZzB;
                            i4 += Zzh;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 60:
                    if (zzR(obj, i6, i3)) {
                        Zzh = zzoy.zzh(i6, unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 61:
                    if (zzR(obj, i6, i3)) {
                        zzle zzleVar2 = (zzle) unsafe.getObject(obj, j);
                        iZzA5 = zzln.zzA(i6 << 3);
                        iZzd = zzleVar2.zzd();
                        iZzA6 = zzln.zzA(iZzd);
                        Zzh = iZzA5 + iZzA6 + iZzd;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 62:
                    if (zzR(obj, i6, i3)) {
                        int iZzp = zzp(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzA(iZzp);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 63:
                    if (zzR(obj, i6, i3)) {
                        long jZzp2 = zzp(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB(jZzp2);
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 64:
                    if (zzR(obj, i6, i3)) {
                        iZzA2 = zzln.zzA(i6 << 3);
                        Zzh = iZzA2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 65:
                    if (zzR(obj, i6, i3)) {
                        iZzA = zzln.zzA(i6 << 3);
                        Zzh = iZzA + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 66:
                    if (zzR(obj, i6, i3)) {
                        int iZzp2 = zzp(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzA((iZzp2 >> 31) ^ (iZzp2 + iZzp2));
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 67:
                    if (zzR(obj, i6, i3)) {
                        long jZzv3 = zzv(obj, j);
                        iZzA3 = zzln.zzA(i6 << 3);
                        iZzB = zzln.zzB((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        Zzh = iZzA3 + iZzB;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 68:
                    if (zzR(obj, i6, i3)) {
                        Zzh = zzln.zzw(i6, (zzoi) unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                default:
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
            }
        }
        int iZza2 = i4 + ((zznd) obj).zzc.zza();
        if (!this.zzh) {
            return iZza2;
        }
        zzmt zzmtVar = ((zzna) obj).zzb;
        int iZzc = zzmtVar.zza.zzc();
        int iZza3 = 0;
        for (int i27 = 0; i27 < iZzc; i27++) {
            Map.Entry entryZzg = zzmtVar.zza.zzg(i27);
            iZza3 += zzmt.zza((zzms) ((zzpa) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzmtVar.zza.zzd()) {
            iZza3 += zzmt.zza((zzms) entry2.getKey(), entry2.getValue());
        }
        return iZza2 + iZza3;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int iZzu = zzu(i4);
            int[] iArr = this.zzc;
            int i5 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzps.zza(obj, j));
                    byte[] bArr = zznl.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzps.zzb(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr2 = zznl.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr3 = zznl.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr4 = zznl.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = zznl.zza(zzps.zzw(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) zzps.zzf(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objZzf = zzps.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr5 = zznl.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr6 = zznl.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objZzf2 = zzps.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i3 = i2 + iHashCode;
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
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        byte[] bArr7 = zznl.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr8 = zznl.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr9 = zznl.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr10 = zznl.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zznl.zza(zzS(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) zzps.zzf(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr11 = zznl.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr12 = zznl.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + ((zznd) obj).zzc.hashCode();
        return this.zzh ? (iHashCode2 * 53) + ((zzna) obj).zzb.zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:392:0x0917 A[PHI: r7 r8 r9 r10 r11 r12
      0x0917: PHI (r7v26 int) = (r7v6 int), (r7v7 int), (r7v9 int), (r7v13 int), (r7v15 int), (r7v27 int) binds: [B:386:0x08ec, B:367:0x087c, B:347:0x0814, B:292:0x06f6, B:264:0x068c, B:142:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0917: PHI (r8v80 int) = (r8v51 int), (r8v52 int), (r8v54 int), (r8v64 int), (r8v66 int), (r8v81 int) binds: [B:386:0x08ec, B:367:0x087c, B:347:0x0814, B:292:0x06f6, B:264:0x068c, B:142:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0917: PHI (r9v61 int) = (r9v35 int), (r9v36 int), (r9v38 int), (r9v40 int), (r9v50 int), (r9v62 int) binds: [B:386:0x08ec, B:367:0x087c, B:347:0x0814, B:292:0x06f6, B:264:0x068c, B:142:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0917: PHI (r10v61 boolean) = (r10v44 boolean), (r10v45 boolean), (r10v47 boolean), (r10v49 boolean), (r10v50 boolean), (r10v62 boolean) binds: [B:386:0x08ec, B:367:0x087c, B:347:0x0814, B:292:0x06f6, B:264:0x068c, B:142:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0917: PHI (r11v68 int) = (r11v46 int), (r11v47 int), (r11v49 int), (r11v53 int), (r11v55 int), (r11v69 int) binds: [B:386:0x08ec, B:367:0x087c, B:347:0x0814, B:292:0x06f6, B:264:0x068c, B:142:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x0917: PHI (r12v52 sun.misc.Unsafe) = 
      (r12v36 sun.misc.Unsafe)
      (r12v37 sun.misc.Unsafe)
      (r12v39 sun.misc.Unsafe)
      (r12v43 sun.misc.Unsafe)
      (r12v45 sun.misc.Unsafe)
      (r12v53 sun.misc.Unsafe)
     binds: [B:386:0x08ec, B:367:0x087c, B:347:0x0814, B:292:0x06f6, B:264:0x068c, B:142:0x0449] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:482:0x0bee A[PHI: r0 r4 r5 r6 r12 r22 r31
      0x0bee: PHI (r0v165 int) = (r0v146 int), (r0v147 int), (r0v148 int), (r0v149 int), (r0v151 int), (r0v160 int), (r0v166 int) binds: [B:480:0x0bd6, B:477:0x0bb2, B:474:0x0b91, B:471:0x0b71, B:467:0x0b4f, B:422:0x0a10, B:410:0x09a7] A[DONT_GENERATE, DONT_INLINE]
      0x0bee: PHI (r4v94 int) = (r4v66 int), (r4v67 int), (r4v68 int), (r4v69 int), (r4v71 int), (r4v82 int), (r22v31 int) binds: [B:480:0x0bd6, B:477:0x0bb2, B:474:0x0b91, B:471:0x0b71, B:467:0x0b4f, B:422:0x0a10, B:410:0x09a7] A[DONT_GENERATE, DONT_INLINE]
      0x0bee: PHI (r5v96 boolean) = (r5v69 boolean), (r5v70 boolean), (r5v71 boolean), (r5v72 boolean), (r5v74 boolean), (r5v87 boolean), (r5v97 boolean) binds: [B:480:0x0bd6, B:477:0x0bb2, B:474:0x0b91, B:471:0x0b71, B:467:0x0b4f, B:422:0x0a10, B:410:0x09a7] A[DONT_GENERATE, DONT_INLINE]
      0x0bee: PHI (r6v28 'this' com.google.android.recaptcha.internal.zzol<T>) = 
      (r6v5 'this' com.google.android.recaptcha.internal.zzol<T>)
      (r6v6 'this' com.google.android.recaptcha.internal.zzol<T>)
      (r6v7 'this' com.google.android.recaptcha.internal.zzol<T>)
      (r6v8 'this' com.google.android.recaptcha.internal.zzol<T>)
      (r6v10 'this' com.google.android.recaptcha.internal.zzol<T>)
      (r6v19 'this' com.google.android.recaptcha.internal.zzol<T>)
      (r33v0 'this' com.google.android.recaptcha.internal.zzol<T> A[IMMUTABLE_TYPE, THIS])
     binds: [B:480:0x0bd6, B:477:0x0bb2, B:474:0x0b91, B:471:0x0b71, B:467:0x0b4f, B:422:0x0a10, B:410:0x09a7] A[DONT_GENERATE, DONT_INLINE]
      0x0bee: PHI (r12v83 com.google.android.recaptcha.internal.zzkt) = 
      (r12v59 com.google.android.recaptcha.internal.zzkt)
      (r12v60 com.google.android.recaptcha.internal.zzkt)
      (r12v61 com.google.android.recaptcha.internal.zzkt)
      (r12v62 com.google.android.recaptcha.internal.zzkt)
      (r12v64 com.google.android.recaptcha.internal.zzkt)
      (r12v73 com.google.android.recaptcha.internal.zzkt)
      (r14v44 com.google.android.recaptcha.internal.zzkt)
     binds: [B:480:0x0bd6, B:477:0x0bb2, B:474:0x0b91, B:471:0x0b71, B:467:0x0b4f, B:422:0x0a10, B:410:0x09a7] A[DONT_GENERATE, DONT_INLINE]
      0x0bee: PHI (r22v50 int) = (r22v32 int), (r22v33 int), (r22v34 int), (r22v35 int), (r22v37 int), (r22v43 int), (r22v51 int) binds: [B:480:0x0bd6, B:477:0x0bb2, B:474:0x0b91, B:471:0x0b71, B:467:0x0b4f, B:422:0x0a10, B:410:0x09a7] A[DONT_GENERATE, DONT_INLINE]
      0x0bee: PHI (r31v30 sun.misc.Unsafe) = 
      (r31v7 sun.misc.Unsafe)
      (r31v8 sun.misc.Unsafe)
      (r31v9 sun.misc.Unsafe)
      (r31v10 sun.misc.Unsafe)
      (r31v12 sun.misc.Unsafe)
      (r31v21 sun.misc.Unsafe)
      (r26v5 sun.misc.Unsafe)
     binds: [B:480:0x0bd6, B:477:0x0bb2, B:474:0x0b91, B:471:0x0b71, B:467:0x0b4f, B:422:0x0a10, B:410:0x09a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:524:0x0d04  */
    /* JADX WARN: Code duplicated, block: B:586:0x091a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0bf1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x092d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x0c03 A[SYNTHETIC] */
    public final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzkt zzktVar) throws IOException {
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        zzkt zzktVar2;
        int iZzl;
        int i10;
        int iZzh;
        int i11;
        Object obj2;
        int i12;
        Unsafe unsafe2;
        int i13;
        int i14;
        boolean z2;
        zzkt zzktVar3;
        int i15;
        int i16;
        int iZzi;
        int iZzl2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Unsafe unsafe3;
        int i22;
        int i23;
        int i24;
        boolean z3;
        Unsafe unsafe4;
        int iZzl3;
        int iZzi2;
        int i25;
        int i26;
        boolean z4;
        int iZzi3;
        Object obj3;
        int iZzi4;
        int iZzk;
        int i27;
        int iZzl4;
        int iZzl5;
        int i28;
        int i29;
        int iZza;
        this = this;
        Object obj4 = obj;
        i2 = i2;
        i3 = i3;
        zzkt zzktVar4 = zzktVar;
        zzD(obj);
        Unsafe unsafe5 = zzb;
        int i30 = -1;
        int iZzm = i;
        int i31 = -1;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        int i35 = 1048575;
        while (true) {
            if (iZzm < i2) {
                int i36 = iZzm + 1;
                int i37 = bArr[iZzm];
                if (i37 < 0) {
                    int iZzj = zzku.zzj(i37, bArr, i36, zzktVar4);
                    i7 = zzktVar4.zza;
                    i36 = iZzj;
                } else {
                    i7 = i37;
                }
                int i38 = i7 >>> 3;
                int iZzs = i38 > i31 ? (i38 < this.zze || i38 > this.zzf) ? i30 : this.zzs(i38, i32 / 3) : this.zzq(i38);
                Object objValueOf = null;
                if (iZzs != i30) {
                    int i39 = i7 & 7;
                    int[] iArr = this.zzc;
                    int i40 = iArr[iZzs + 1];
                    int iZzt = zzt(i40);
                    int i41 = i36;
                    int i42 = i7;
                    long j = i40 & 1048575;
                    if (iZzt <= 17) {
                        int i43 = iArr[iZzs + 2];
                        int i44 = 1 << (i43 >>> 20);
                        int i45 = i43 & 1048575;
                        if (i45 != i35) {
                            if (i35 != 1048575) {
                                unsafe5.putInt(obj4, i35, i34);
                            }
                            i12 = i45;
                            i34 = i45 == 1048575 ? 0 : unsafe5.getInt(obj4, i45);
                        } else {
                            i12 = i35;
                        }
                        switch (iZzt) {
                            case 0:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                z2 = true;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 1) {
                                    iZzi = i14 + 8;
                                    i34 |= i44;
                                    zzps.zzo(obj4, j, Double.longBitsToDouble(zzku.zzp(bArr, i14)));
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    iZzm = iZzi;
                                } else {
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i46 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i46;
                                }
                                break;
                            case 1:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 5) {
                                    iZzi = i14 + 4;
                                    i34 |= i44;
                                    zzps.zzp(obj4, j, Float.intBitsToFloat(zzku.zzb(bArr, i14)));
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    iZzm = iZzi;
                                } else {
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i47 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i47;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 0) {
                                    i34 |= i44;
                                    iZzl2 = zzku.zzl(bArr, i14, zzktVar3);
                                    unsafe2.putLong(obj, j, zzktVar3.zzb);
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    iZzm = iZzl2;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                } else {
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i48 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i48;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 0) {
                                    i34 |= i44;
                                    iZzi = zzku.zzi(bArr, i14, zzktVar3);
                                    unsafe2.putInt(obj4, j, zzktVar3.zza);
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    iZzm = iZzi;
                                } else {
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i49 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i49;
                                }
                                break;
                            case 5:
                            case 14:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                z2 = true;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 1) {
                                    iZzl2 = i14 + 8;
                                    i34 |= i44;
                                    unsafe2.putLong(obj, j, zzku.zzp(bArr, i14));
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    iZzm = iZzl2;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                } else {
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i410 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i410;
                                }
                                break;
                            case 6:
                            case 13:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 5) {
                                    iZzi = i14 + 4;
                                    i34 |= i44;
                                    unsafe2.putInt(obj4, j, zzku.zzb(bArr, i14));
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    iZzm = iZzi;
                                } else {
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i411 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i411;
                                }
                                break;
                            case 7:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 0) {
                                    i34 |= i44;
                                    iZzi = zzku.zzl(bArr, i14, zzktVar3);
                                    zzps.zzm(obj4, j, zzktVar3.zzb != 0);
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    iZzm = iZzi;
                                } else {
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i412 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i412;
                                }
                                break;
                            case 8:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                i16 = i42;
                                if (i39 == 2) {
                                    if (zzM(i40)) {
                                        iZzi = zzku.zzi(bArr, i14, zzktVar3);
                                        int i50 = zzktVar3.zza;
                                        if (i50 < 0) {
                                            throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i51 = i34 | i44;
                                        if (i50 == 0) {
                                            zzktVar3.zzc = "";
                                        } else {
                                            zzktVar3.zzc = zzpv.zzd(bArr, iZzi, i50);
                                            iZzi += i50;
                                        }
                                        i34 = i51;
                                    } else {
                                        i34 |= i44;
                                        iZzi = zzku.zzg(bArr, i14, zzktVar3);
                                    }
                                    unsafe2.putObject(obj4, j, zzktVar3.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i33 = i16;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    iZzm = iZzi;
                                } else {
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i413 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i413;
                                }
                                break;
                            case 9:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i17 = i42;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                if (i39 == 2) {
                                    i34 |= i44;
                                    Object objZzA = this.zzA(obj4, i13);
                                    i2 = i2;
                                    int iZzn = zzku.zzn(objZzA, this.zzx(i13), bArr, i14, i2, zzktVar);
                                    this.zzJ(obj4, i13, objZzA);
                                    iZzm = iZzn;
                                    i33 = i17;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                } else {
                                    i16 = i17;
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i414 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i414;
                                }
                                break;
                            case 10:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i17 = i42;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                if (i39 == 2) {
                                    i34 |= i44;
                                    iZzm = zzku.zza(bArr, i14, zzktVar3);
                                    unsafe2.putObject(obj4, j, zzktVar3.zzc);
                                    i2 = i2;
                                    i33 = i17;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                } else {
                                    i16 = i17;
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i415 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i415;
                                }
                                break;
                            case 12:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i18 = i42;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                if (i39 == 0) {
                                    iZzm = zzku.zzi(bArr, i14, zzktVar3);
                                    int i52 = zzktVar3.zza;
                                    zznh zznhVarZzw = this.zzw(i13);
                                    if ((Integer.MIN_VALUE & i40) == 0 || zznhVarZzw == null || zznhVarZzw.zza(i52)) {
                                        i17 = i18;
                                        i34 |= i44;
                                        unsafe2.putInt(obj4, j, i52);
                                    } else {
                                        i17 = i18;
                                        zzd(obj).zzj(i17, Long.valueOf(i52));
                                    }
                                    i2 = i2;
                                    i33 = i17;
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                } else {
                                    i16 = i18;
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i416 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i416;
                                }
                                break;
                            case 15:
                                unsafe2 = unsafe5;
                                i13 = iZzs;
                                i18 = i42;
                                i14 = i41;
                                i8 = -1;
                                zzktVar3 = zzktVar;
                                i15 = i38;
                                if (i39 == 0) {
                                    i34 |= i44;
                                    iZzm = zzku.zzi(bArr, i14, zzktVar3);
                                    unsafe2.putInt(obj4, j, zzli.zzF(zzktVar3.zza));
                                    zzktVar4 = zzktVar3;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    i33 = i18;
                                } else {
                                    i16 = i18;
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i417 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i417;
                                }
                                break;
                            case 16:
                                i13 = iZzs;
                                i18 = i42;
                                if (i39 == 0) {
                                    i34 |= i44;
                                    iZzm = zzku.zzl(bArr, i41, zzktVar);
                                    i8 = -1;
                                    i15 = i38;
                                    unsafe2 = unsafe5;
                                    unsafe5.putLong(obj, j, zzli.zzG(zzktVar.zzb));
                                    zzktVar4 = zzktVar;
                                    i32 = i13;
                                    unsafe5 = unsafe2;
                                    i35 = i12;
                                    i30 = i8;
                                    i31 = i15;
                                    i33 = i18;
                                } else {
                                    zzktVar3 = zzktVar;
                                    unsafe2 = unsafe5;
                                    i15 = i38;
                                    i14 = i41;
                                    i8 = -1;
                                    i16 = i18;
                                    z2 = true;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i418 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i418;
                                }
                                break;
                            default:
                                if (i39 == 3) {
                                    Object objZzA2 = this.zzA(obj4, iZzs);
                                    iZzm = zzku.zzm(objZzA2, this.zzx(iZzs), bArr, i41, i2, (i38 << 3) | 4, zzktVar);
                                    this.zzJ(obj4, iZzs, objZzA2);
                                    zzktVar4 = zzktVar;
                                    i34 |= i44;
                                    i31 = i38;
                                    i32 = iZzs;
                                    i35 = i12;
                                    i33 = i42;
                                    i30 = -1;
                                    i2 = i2;
                                    i3 = i3;
                                } else {
                                    unsafe2 = unsafe5;
                                    i13 = iZzs;
                                    i14 = i41;
                                    z2 = true;
                                    i8 = -1;
                                    zzktVar3 = zzktVar;
                                    i15 = i38;
                                    i16 = i42;
                                    i4 = i3;
                                    z = z2;
                                    iZzl = i14;
                                    unsafe = unsafe2;
                                    i35 = i12;
                                    i9 = i15;
                                    i33 = i16;
                                    int i419 = i13;
                                    zzktVar2 = zzktVar3;
                                    i32 = i419;
                                }
                                break;
                        }
                    } else {
                        int i53 = i35;
                        i8 = -1;
                        Unsafe unsafe6 = unsafe5;
                        i9 = i38;
                        if (iZzt != 27) {
                            i19 = i34;
                            zzktVar2 = zzktVar;
                            if (iZzt <= 49) {
                                long j2 = i40;
                                Unsafe unsafe7 = zzb;
                                zznk zznkVarZzd = (zznk) unsafe7.getObject(obj4, j);
                                if (!zznkVarZzd.zzc()) {
                                    int size = zznkVarZzd.size();
                                    zznkVarZzd = zznkVarZzd.zzd(size + size);
                                    unsafe7.putObject(obj4, j, zznkVarZzd);
                                }
                                zznk zznkVar = zznkVarZzd;
                                switch (iZzt) {
                                    case 18:
                                    case 35:
                                        i22 = i2;
                                        i23 = iZzs;
                                        i24 = i41;
                                        i33 = i42;
                                        z3 = true;
                                        unsafe4 = unsafe6;
                                        if (i39 == 2) {
                                            int i54 = zzku.zza;
                                            zzmi zzmiVar = (zzmi) zznkVar;
                                            iZzi2 = zzku.zzi(bArr, i24, zzktVar2);
                                            int i55 = zzktVar2.zza;
                                            int i56 = iZzi2 + i55;
                                            if (i56 > bArr.length) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzmiVar.zzg(zzmiVar.size() + (i55 / 8));
                                            while (iZzi2 < i56) {
                                                zzmiVar.zzf(Double.longBitsToDouble(zzku.zzp(bArr, iZzi2)));
                                                iZzi2 += 8;
                                            }
                                            if (iZzi2 != i56) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi2;
                                        } else if (i39 == 1) {
                                            iZzl3 = i24 + 8;
                                            int i57 = zzku.zza;
                                            zzmi zzmiVar2 = (zzmi) zznkVar;
                                            zzmiVar2.zzf(Double.longBitsToDouble(zzku.zzp(bArr, i24)));
                                            while (iZzl3 < i22) {
                                                int iZzi5 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                if (i33 == zzktVar2.zza) {
                                                    zzmiVar2.zzf(Double.longBitsToDouble(zzku.zzp(bArr, iZzi5)));
                                                    iZzl3 = iZzi5 + 8;
                                                }
                                            }
                                        } else {
                                            iZzl3 = i24;
                                        }
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i22 = i2;
                                        i23 = iZzs;
                                        i24 = i41;
                                        i33 = i42;
                                        z3 = true;
                                        unsafe4 = unsafe6;
                                        if (i39 == 2) {
                                            int i58 = zzku.zza;
                                            zzmv zzmvVar = (zzmv) zznkVar;
                                            iZzi2 = zzku.zzi(bArr, i24, zzktVar2);
                                            int i59 = zzktVar2.zza;
                                            int i60 = iZzi2 + i59;
                                            if (i60 > bArr.length) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzmvVar.zzg(zzmvVar.size() + (i59 / 4));
                                            while (iZzi2 < i60) {
                                                zzmvVar.zzf(Float.intBitsToFloat(zzku.zzb(bArr, iZzi2)));
                                                iZzi2 += 4;
                                            }
                                            if (iZzi2 != i60) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi2;
                                        } else if (i39 == 5) {
                                            iZzl3 = i24 + 4;
                                            int i61 = zzku.zza;
                                            zzmv zzmvVar2 = (zzmv) zznkVar;
                                            zzmvVar2.zzf(Float.intBitsToFloat(zzku.zzb(bArr, i24)));
                                            while (iZzl3 < i22) {
                                                int iZzi6 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                if (i33 == zzktVar2.zza) {
                                                    zzmvVar2.zzf(Float.intBitsToFloat(zzku.zzb(bArr, iZzi6)));
                                                    iZzl3 = iZzi6 + 4;
                                                }
                                            }
                                        } else {
                                            iZzl3 = i24;
                                        }
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i22 = i2;
                                        i23 = iZzs;
                                        i24 = i41;
                                        i33 = i42;
                                        z3 = true;
                                        unsafe4 = unsafe6;
                                        if (i39 == 2) {
                                            int i62 = zzku.zza;
                                            zznx zznxVar = (zznx) zznkVar;
                                            iZzi2 = zzku.zzi(bArr, i24, zzktVar2);
                                            int i63 = zzktVar2.zza + iZzi2;
                                            while (iZzi2 < i63) {
                                                iZzi2 = zzku.zzl(bArr, iZzi2, zzktVar2);
                                                zznxVar.zzg(zzktVar2.zzb);
                                            }
                                            if (iZzi2 != i63) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi2;
                                        } else if (i39 == 0) {
                                            int i64 = zzku.zza;
                                            zznx zznxVar2 = (zznx) zznkVar;
                                            iZzl3 = zzku.zzl(bArr, i24, zzktVar2);
                                            zznxVar2.zzg(zzktVar2.zzb);
                                            while (iZzl3 < i22) {
                                                int iZzi7 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                if (i33 == zzktVar2.zza) {
                                                    iZzl3 = zzku.zzl(bArr, iZzi7, zzktVar2);
                                                    zznxVar2.zzg(zzktVar2.zzb);
                                                }
                                            }
                                        } else {
                                            iZzl3 = i24;
                                        }
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i22 = i2;
                                        i25 = iZzs;
                                        i26 = i41;
                                        i33 = i42;
                                        z4 = true;
                                        unsafe4 = unsafe6;
                                        if (i39 == 2) {
                                            iZzl3 = zzku.zzf(bArr, i26, zznkVar, zzktVar2);
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = z4;
                                        } else if (i39 == 0) {
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = true;
                                            iZzl3 = zzku.zzk(i33, bArr, i26, i2, zznkVar, zzktVar);
                                        } else {
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = z4;
                                            iZzl3 = i24;
                                        }
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i22 = i2;
                                        i25 = iZzs;
                                        i26 = i41;
                                        i33 = i42;
                                        unsafe4 = unsafe6;
                                        if (i39 != 2) {
                                            z4 = true;
                                            if (i39 == 1) {
                                                iZzl3 = i26 + 8;
                                                int i65 = zzku.zza;
                                                zznx zznxVar3 = (zznx) zznkVar;
                                                zznxVar3.zzg(zzku.zzp(bArr, i26));
                                                while (iZzl3 < i22) {
                                                    int iZzi8 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                    if (i33 != zzktVar2.zza) {
                                                        i24 = i26;
                                                        i23 = i25;
                                                        z3 = z4;
                                                        if (iZzl3 != i24) {
                                                            zzktVar2 = zzktVar2;
                                                            i3 = i3;
                                                            iZzm = iZzl3;
                                                            i2 = i22;
                                                            i32 = i23;
                                                            unsafe5 = unsafe4;
                                                            zzktVar4 = zzktVar2;
                                                            i35 = i53;
                                                            i30 = -1;
                                                            i31 = i9;
                                                            i34 = i19;
                                                            obj4 = obj;
                                                        } else {
                                                            zzktVar2 = zzktVar2;
                                                            obj4 = obj;
                                                            iZzl = iZzl3;
                                                            z = z3;
                                                            unsafe = unsafe4;
                                                            zzktVar2 = zzktVar2;
                                                            i35 = i53;
                                                            i9 = i9;
                                                            i34 = i19;
                                                            i32 = i23;
                                                            i4 = i3;
                                                        }
                                                    } else {
                                                        zznxVar3.zzg(zzku.zzp(bArr, iZzi8));
                                                        iZzl3 = iZzi8 + 8;
                                                    }
                                                    break;
                                                }
                                                i24 = i26;
                                                i23 = i25;
                                                z3 = z4;
                                                if (iZzl3 != i24) {
                                                    zzktVar2 = zzktVar2;
                                                    i3 = i3;
                                                    iZzm = iZzl3;
                                                    i2 = i22;
                                                    i32 = i23;
                                                    unsafe5 = unsafe4;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i31 = i9;
                                                    i34 = i19;
                                                    obj4 = obj;
                                                } else {
                                                    zzktVar2 = zzktVar2;
                                                    obj4 = obj;
                                                    iZzl = iZzl3;
                                                    z = z3;
                                                    unsafe = unsafe4;
                                                    zzktVar2 = zzktVar2;
                                                    i35 = i53;
                                                    i9 = i9;
                                                    i34 = i19;
                                                    i32 = i23;
                                                    i4 = i3;
                                                }
                                            }
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = z4;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                            break;
                                        } else {
                                            int i66 = zzku.zza;
                                            zznx zznxVar4 = (zznx) zznkVar;
                                            iZzi3 = zzku.zzi(bArr, i26, zzktVar2);
                                            int i67 = zzktVar2.zza;
                                            int i68 = iZzi3 + i67;
                                            if (i68 > bArr.length) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zznxVar4.zzh(zznxVar4.size() + (i67 / 8));
                                            while (iZzi3 < i68) {
                                                zznxVar4.zzg(zzku.zzp(bArr, iZzi3));
                                                iZzi3 += 8;
                                            }
                                            if (iZzi3 != i68) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi3;
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = true;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i22 = i2;
                                        i25 = iZzs;
                                        i26 = i41;
                                        i33 = i42;
                                        unsafe4 = unsafe6;
                                        if (i39 != 2) {
                                            if (i39 == 5) {
                                                iZzl3 = i26 + 4;
                                                int i69 = zzku.zza;
                                                zzne zzneVar = (zzne) zznkVar;
                                                zzneVar.zzh(zzku.zzb(bArr, i26));
                                                while (iZzl3 < i22) {
                                                    int iZzi9 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                    if (i33 == zzktVar2.zza) {
                                                        zzneVar.zzh(zzku.zzb(bArr, iZzi9));
                                                        iZzl3 = iZzi9 + 4;
                                                    }
                                                }
                                            }
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = true;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else {
                                            int i70 = zzku.zza;
                                            zzne zzneVar2 = (zzne) zznkVar;
                                            iZzi3 = zzku.zzi(bArr, i26, zzktVar2);
                                            int i71 = zzktVar2.zza;
                                            int i72 = iZzi3 + i71;
                                            if (i72 > bArr.length) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzneVar2.zzi(zzneVar2.size() + (i71 / 4));
                                            while (iZzi3 < i72) {
                                                zzneVar2.zzh(zzku.zzb(bArr, iZzi3));
                                                iZzi3 += 4;
                                            }
                                            if (iZzi3 != i72) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi3;
                                        }
                                        i24 = i26;
                                        i23 = i25;
                                        z3 = true;
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i22 = i2;
                                        i25 = iZzs;
                                        i26 = i41;
                                        i33 = i42;
                                        unsafe4 = unsafe6;
                                        if (i39 != 2) {
                                            if (i39 == 0) {
                                                int i73 = zzku.zza;
                                                zzkv zzkvVar = (zzkv) zznkVar;
                                                iZzl3 = zzku.zzl(bArr, i26, zzktVar2);
                                                zzkvVar.zze(zzktVar2.zzb != 0);
                                                while (iZzl3 < i22) {
                                                    int iZzi10 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                    if (i33 == zzktVar2.zza) {
                                                        iZzl3 = zzku.zzl(bArr, iZzi10, zzktVar2);
                                                        zzkvVar.zze(zzktVar2.zzb != 0);
                                                    }
                                                }
                                            }
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = true;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else {
                                            int i74 = zzku.zza;
                                            zzkv zzkvVar2 = (zzkv) zznkVar;
                                            iZzi3 = zzku.zzi(bArr, i26, zzktVar2);
                                            int i75 = zzktVar2.zza + iZzi3;
                                            while (iZzi3 < i75) {
                                                iZzi3 = zzku.zzl(bArr, iZzi3, zzktVar2);
                                                zzkvVar2.zze(zzktVar2.zzb != 0);
                                            }
                                            if (iZzi3 != i75) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi3;
                                        }
                                        i24 = i26;
                                        i23 = i25;
                                        z3 = true;
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 26:
                                        i22 = i2;
                                        i25 = iZzs;
                                        i26 = i41;
                                        z4 = true;
                                        unsafe4 = unsafe6;
                                        if (i39 != 2) {
                                            i33 = i42;
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = z4;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else if ((j2 & 536870912) != 0) {
                                            iZzi3 = zzku.zzi(bArr, i26, zzktVar2);
                                            int i76 = zzktVar2.zza;
                                            if (i76 < 0) {
                                                throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i76 == 0) {
                                                zznkVar.add(r5);
                                            } else {
                                                int i77 = iZzi3 + i76;
                                                if (!zzpv.zze(bArr, iZzi3, i77)) {
                                                    throw new zznn("Protocol message had invalid UTF-8.");
                                                }
                                                zznkVar.add(new String(bArr, iZzi3, i76, zznl.zza));
                                                iZzi3 = i77;
                                            }
                                            while (iZzi3 < i22) {
                                                int iZzi11 = zzku.zzi(bArr, iZzi3, zzktVar2);
                                                if (i42 != zzktVar2.zza) {
                                                    i33 = i42;
                                                    iZzl3 = iZzi3;
                                                    i24 = i26;
                                                    i23 = i25;
                                                    z3 = true;
                                                    if (iZzl3 != i24) {
                                                        zzktVar2 = zzktVar2;
                                                        i3 = i3;
                                                        iZzm = iZzl3;
                                                        i2 = i22;
                                                        i32 = i23;
                                                        unsafe5 = unsafe4;
                                                        zzktVar4 = zzktVar2;
                                                        i35 = i53;
                                                        i30 = -1;
                                                        i31 = i9;
                                                        i34 = i19;
                                                        obj4 = obj;
                                                    } else {
                                                        zzktVar2 = zzktVar2;
                                                        obj4 = obj;
                                                        iZzl = iZzl3;
                                                        z = z3;
                                                        unsafe = unsafe4;
                                                        zzktVar2 = zzktVar2;
                                                        i35 = i53;
                                                        i9 = i9;
                                                        i34 = i19;
                                                        i32 = i23;
                                                        i4 = i3;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi3 = zzku.zzi(bArr, iZzi11, zzktVar2);
                                                    int i78 = zzktVar2.zza;
                                                    if (i78 < 0) {
                                                        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i78 == 0) {
                                                        zznkVar.add(r5);
                                                    } else {
                                                        int i79 = iZzi3 + i78;
                                                        if (!zzpv.zze(bArr, iZzi3, i79)) {
                                                            throw new zznn("Protocol message had invalid UTF-8.");
                                                        }
                                                        zznkVar.add(new String(bArr, iZzi3, i78, zznl.zza));
                                                        iZzi3 = i79;
                                                    }
                                                }
                                            }
                                            i33 = i42;
                                            iZzl3 = iZzi3;
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = true;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else {
                                            int iZzi12 = zzku.zzi(bArr, i26, zzktVar2);
                                            int i80 = zzktVar2.zza;
                                            if (i80 < 0) {
                                                throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i80 == 0) {
                                                obj3 = "";
                                                zznkVar.add(obj3);
                                            } else {
                                                obj3 = r5;
                                                zznkVar.add(new String(bArr, iZzi12, i80, zznl.zza));
                                                iZzi12 += i80;
                                            }
                                            while (iZzi12 < i22) {
                                                int iZzi13 = zzku.zzi(bArr, iZzi12, zzktVar2);
                                                if (i42 != zzktVar2.zza) {
                                                    i33 = i42;
                                                    iZzl3 = iZzi12;
                                                    i24 = i26;
                                                    i23 = i25;
                                                    z3 = z4;
                                                    if (iZzl3 != i24) {
                                                        zzktVar2 = zzktVar2;
                                                        i3 = i3;
                                                        iZzm = iZzl3;
                                                        i2 = i22;
                                                        i32 = i23;
                                                        unsafe5 = unsafe4;
                                                        zzktVar4 = zzktVar2;
                                                        i35 = i53;
                                                        i30 = -1;
                                                        i31 = i9;
                                                        i34 = i19;
                                                        obj4 = obj;
                                                    } else {
                                                        zzktVar2 = zzktVar2;
                                                        obj4 = obj;
                                                        iZzl = iZzl3;
                                                        z = z3;
                                                        unsafe = unsafe4;
                                                        zzktVar2 = zzktVar2;
                                                        i35 = i53;
                                                        i9 = i9;
                                                        i34 = i19;
                                                        i32 = i23;
                                                        i4 = i3;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi12 = zzku.zzi(bArr, iZzi13, zzktVar2);
                                                    int i81 = zzktVar2.zza;
                                                    if (i81 < 0) {
                                                        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i81 == 0) {
                                                        zznkVar.add(obj3);
                                                    } else {
                                                        zznkVar.add(new String(bArr, iZzi12, i81, zznl.zza));
                                                        iZzi12 += i81;
                                                    }
                                                }
                                            }
                                            i33 = i42;
                                            iZzl3 = iZzi12;
                                            i24 = i26;
                                            i23 = i25;
                                            z3 = z4;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        }
                                        break;
                                    case 27:
                                        i22 = i2;
                                        if (i39 == 2) {
                                            int iZze = zzku.zze(this.zzx(iZzs), i42, bArr, i41, i2, zznkVar, zzktVar);
                                            i33 = i42;
                                            unsafe4 = unsafe6;
                                            i23 = iZzs;
                                            z3 = true;
                                            iZzl3 = iZze;
                                            i24 = i41;
                                        } else {
                                            i23 = iZzs;
                                            i24 = i41;
                                            i33 = i42;
                                            z3 = true;
                                            unsafe4 = unsafe6;
                                            iZzl3 = i24;
                                        }
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 28:
                                        i22 = i2;
                                        if (i39 == 2) {
                                            iZzi4 = zzku.zzi(bArr, i41, zzktVar2);
                                            int i82 = zzktVar2.zza;
                                            if (i82 < 0) {
                                                throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i82 > bArr.length - iZzi4) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i82 == 0) {
                                                zznkVar.add(zzle.zzb);
                                            } else {
                                                zznkVar.add(zzle.zzk(bArr, iZzi4, i82));
                                                iZzi4 += i82;
                                            }
                                            while (iZzi4 < i22) {
                                                int iZzi14 = zzku.zzi(bArr, iZzi4, zzktVar2);
                                                if (i42 != zzktVar2.zza) {
                                                    iZzl3 = iZzi4;
                                                    i23 = iZzs;
                                                    i24 = i41;
                                                    i33 = i42;
                                                    z3 = true;
                                                    unsafe4 = unsafe6;
                                                    if (iZzl3 != i24) {
                                                        zzktVar2 = zzktVar2;
                                                        i3 = i3;
                                                        iZzm = iZzl3;
                                                        i2 = i22;
                                                        i32 = i23;
                                                        unsafe5 = unsafe4;
                                                        zzktVar4 = zzktVar2;
                                                        i35 = i53;
                                                        i30 = -1;
                                                        i31 = i9;
                                                        i34 = i19;
                                                        obj4 = obj;
                                                    } else {
                                                        zzktVar2 = zzktVar2;
                                                        obj4 = obj;
                                                        iZzl = iZzl3;
                                                        z = z3;
                                                        unsafe = unsafe4;
                                                        zzktVar2 = zzktVar2;
                                                        i35 = i53;
                                                        i9 = i9;
                                                        i34 = i19;
                                                        i32 = i23;
                                                        i4 = i3;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi4 = zzku.zzi(bArr, iZzi14, zzktVar2);
                                                    int i83 = zzktVar2.zza;
                                                    if (i83 < 0) {
                                                        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i83 > bArr.length - iZzi4) {
                                                        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i83 == 0) {
                                                        zznkVar.add(zzle.zzb);
                                                    } else {
                                                        zznkVar.add(zzle.zzk(bArr, iZzi4, i83));
                                                        iZzi4 += i83;
                                                    }
                                                }
                                            }
                                            iZzl3 = iZzi4;
                                            i23 = iZzs;
                                            i24 = i41;
                                            i33 = i42;
                                            z3 = true;
                                            unsafe4 = unsafe6;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        }
                                        i23 = iZzs;
                                        i24 = i41;
                                        i33 = i42;
                                        z3 = true;
                                        unsafe4 = unsafe6;
                                        iZzl3 = i24;
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i22 = i2;
                                        if (i39 != 2) {
                                            if (i39 == 0) {
                                                iZzk = zzku.zzk(i42, bArr, i41, i2, zznkVar, zzktVar);
                                            }
                                            i23 = iZzs;
                                            i24 = i41;
                                            i33 = i42;
                                            z3 = true;
                                            unsafe4 = unsafe6;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else {
                                            iZzk = zzku.zzf(bArr, i41, zznkVar, zzktVar2);
                                        }
                                        int i84 = iZzk;
                                        zzoy.zzn(obj, i9, zznkVar, this.zzw(iZzs), null, this.zzm);
                                        iZzl3 = i84;
                                        i23 = iZzs;
                                        i24 = i41;
                                        i33 = i42;
                                        z3 = true;
                                        unsafe4 = unsafe6;
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i22 = i2;
                                        if (i39 != 2) {
                                            if (i39 == 0) {
                                                int i85 = zzku.zza;
                                                zzne zzneVar3 = (zzne) zznkVar;
                                                iZzl3 = zzku.zzi(bArr, i41, zzktVar2);
                                                zzneVar3.zzh(zzli.zzF(zzktVar2.zza));
                                                while (iZzl3 < i22) {
                                                    int iZzi15 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                    if (i42 == zzktVar2.zza) {
                                                        iZzl3 = zzku.zzi(bArr, iZzi15, zzktVar2);
                                                        zzneVar3.zzh(zzli.zzF(zzktVar2.zza));
                                                    }
                                                }
                                            }
                                            i23 = iZzs;
                                            i24 = i41;
                                            i33 = i42;
                                            z3 = true;
                                            unsafe4 = unsafe6;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else {
                                            int i86 = zzku.zza;
                                            zzne zzneVar4 = (zzne) zznkVar;
                                            iZzi4 = zzku.zzi(bArr, i41, zzktVar2);
                                            int i87 = zzktVar2.zza + iZzi4;
                                            while (iZzi4 < i87) {
                                                iZzi4 = zzku.zzi(bArr, iZzi4, zzktVar2);
                                                zzneVar4.zzh(zzli.zzF(zzktVar2.zza));
                                            }
                                            if (iZzi4 != i87) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi4;
                                        }
                                        i23 = iZzs;
                                        i24 = i41;
                                        i33 = i42;
                                        z3 = true;
                                        unsafe4 = unsafe6;
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i22 = i2;
                                        if (i39 != 2) {
                                            if (i39 == 0) {
                                                int i88 = zzku.zza;
                                                zznx zznxVar5 = (zznx) zznkVar;
                                                iZzl3 = zzku.zzl(bArr, i41, zzktVar2);
                                                zznxVar5.zzg(zzli.zzG(zzktVar2.zzb));
                                                while (iZzl3 < i22) {
                                                    int iZzi16 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                    if (i42 == zzktVar2.zza) {
                                                        iZzl3 = zzku.zzl(bArr, iZzi16, zzktVar2);
                                                        zznxVar5.zzg(zzli.zzG(zzktVar2.zzb));
                                                    }
                                                }
                                            }
                                            i23 = iZzs;
                                            i24 = i41;
                                            i33 = i42;
                                            z3 = true;
                                            unsafe4 = unsafe6;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else {
                                            int i89 = zzku.zza;
                                            zznx zznxVar6 = (zznx) zznkVar;
                                            iZzi4 = zzku.zzi(bArr, i41, zzktVar2);
                                            int i90 = zzktVar2.zza + iZzi4;
                                            while (iZzi4 < i90) {
                                                iZzi4 = zzku.zzl(bArr, iZzi4, zzktVar2);
                                                zznxVar6.zzg(zzli.zzG(zzktVar2.zzb));
                                            }
                                            if (iZzi4 != i90) {
                                                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl3 = iZzi4;
                                        }
                                        i23 = iZzs;
                                        i24 = i41;
                                        i33 = i42;
                                        z3 = true;
                                        unsafe4 = unsafe6;
                                        if (iZzl3 != i24) {
                                            zzktVar2 = zzktVar2;
                                            i3 = i3;
                                            iZzm = iZzl3;
                                            i2 = i22;
                                            i32 = i23;
                                            unsafe5 = unsafe4;
                                            zzktVar4 = zzktVar2;
                                            i35 = i53;
                                            i30 = -1;
                                            i31 = i9;
                                            i34 = i19;
                                            obj4 = obj;
                                        } else {
                                            zzktVar2 = zzktVar2;
                                            obj4 = obj;
                                            iZzl = iZzl3;
                                            z = z3;
                                            unsafe = unsafe4;
                                            zzktVar2 = zzktVar2;
                                            i35 = i53;
                                            i9 = i9;
                                            i34 = i19;
                                            i32 = i23;
                                            i4 = i3;
                                        }
                                        break;
                                    default:
                                        if (i39 == 3) {
                                            int i91 = (i42 & (-8)) | 4;
                                            zzow zzowVarZzx = this.zzx(iZzs);
                                            iZzl3 = zzku.zzc(zzowVarZzx, bArr, i41, i2, i91, zzktVar);
                                            zznkVar.add(zzktVar2.zzc);
                                            for (int i92 = i2; iZzl3 < i92; i92 = i92) {
                                                int iZzi17 = zzku.zzi(bArr, iZzl3, zzktVar2);
                                                if (i42 != zzktVar2.zza) {
                                                    i22 = i92;
                                                    i23 = iZzs;
                                                    i24 = i41;
                                                    i33 = i42;
                                                    z3 = true;
                                                    unsafe4 = unsafe6;
                                                    if (iZzl3 != i24) {
                                                        zzktVar2 = zzktVar2;
                                                        i3 = i3;
                                                        iZzm = iZzl3;
                                                        i2 = i22;
                                                        i32 = i23;
                                                        unsafe5 = unsafe4;
                                                        zzktVar4 = zzktVar2;
                                                        i35 = i53;
                                                        i30 = -1;
                                                        i31 = i9;
                                                        i34 = i19;
                                                        obj4 = obj;
                                                    } else {
                                                        zzktVar2 = zzktVar2;
                                                        obj4 = obj;
                                                        iZzl = iZzl3;
                                                        z = z3;
                                                        unsafe = unsafe4;
                                                        zzktVar2 = zzktVar2;
                                                        i35 = i53;
                                                        i9 = i9;
                                                        i34 = i19;
                                                        i32 = i23;
                                                        i4 = i3;
                                                    }
                                                } else {
                                                    iZzl3 = zzku.zzc(zzowVarZzx, bArr, iZzi17, i2, i91, zzktVar);
                                                    zznkVar.add(zzktVar2.zzc);
                                                }
                                                break;
                                            }
                                            i22 = i92;
                                            i23 = iZzs;
                                            i24 = i41;
                                            i33 = i42;
                                            z3 = true;
                                            unsafe4 = unsafe6;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        } else {
                                            i22 = i2;
                                            i23 = iZzs;
                                            i24 = i41;
                                            i33 = i42;
                                            z3 = true;
                                            unsafe4 = unsafe6;
                                            iZzl3 = i24;
                                            if (iZzl3 != i24) {
                                                zzktVar2 = zzktVar2;
                                                i3 = i3;
                                                iZzm = iZzl3;
                                                i2 = i22;
                                                i32 = i23;
                                                unsafe5 = unsafe4;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i31 = i9;
                                                i34 = i19;
                                                obj4 = obj;
                                            } else {
                                                zzktVar2 = zzktVar2;
                                                obj4 = obj;
                                                iZzl = iZzl3;
                                                z = z3;
                                                unsafe = unsafe4;
                                                zzktVar2 = zzktVar2;
                                                i35 = i53;
                                                i9 = i9;
                                                i34 = i19;
                                                i32 = i23;
                                                i4 = i3;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                i20 = i41;
                                i33 = i42;
                                unsafe3 = unsafe6;
                                i21 = iZzs;
                                if (iZzt != 50) {
                                    obj4 = obj;
                                    Unsafe unsafe8 = zzb;
                                    unsafe = unsafe3;
                                    long j3 = iArr[i21 + 2] & 1048575;
                                    switch (iZzt) {
                                        case 51:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            z = true;
                                            this = this;
                                            if (i39 == 1) {
                                                iZzl4 = i27 + 8;
                                                unsafe8.putObject(obj4, j, Double.valueOf(Double.longBitsToDouble(zzku.zzp(bArr, i27))));
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl4;
                                            } else {
                                                iZzm = i27;
                                            }
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 52:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            z = true;
                                            this = this;
                                            if (i39 == 5) {
                                                iZzl4 = i27 + 4;
                                                unsafe8.putObject(obj4, j, Float.valueOf(Float.intBitsToFloat(zzku.zzb(bArr, i27))));
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl4;
                                            } else {
                                                iZzm = i27;
                                            }
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            z = true;
                                            this = this;
                                            if (i39 == 0) {
                                                iZzl4 = zzku.zzl(bArr, i27, zzktVar2);
                                                unsafe8.putObject(obj4, j, Long.valueOf(zzktVar2.zzb));
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl4;
                                            } else {
                                                iZzm = i27;
                                            }
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            z = true;
                                            this = this;
                                            if (i39 == 0) {
                                                iZzl4 = zzku.zzi(bArr, i27, zzktVar2);
                                                unsafe8.putObject(obj4, j, Integer.valueOf(zzktVar2.zza));
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl4;
                                            } else {
                                                iZzm = i27;
                                            }
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            z = true;
                                            this = this;
                                            if (i39 == 1) {
                                                iZzl4 = i27 + 8;
                                                unsafe8.putObject(obj4, j, Long.valueOf(zzku.zzp(bArr, i27)));
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl4;
                                            } else {
                                                iZzm = i27;
                                            }
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            this = this;
                                            if (i39 == 5) {
                                                iZzl5 = i27 + 4;
                                                unsafe8.putObject(obj4, j, Integer.valueOf(zzku.zzb(bArr, i27)));
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl5;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 58:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            this = this;
                                            if (i39 == 0) {
                                                iZzl5 = zzku.zzl(bArr, i27, zzktVar2);
                                                unsafe8.putObject(obj4, j, Boolean.valueOf(zzktVar2.zzb != 0));
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl5;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 59:
                                            zzktVar2 = zzktVar2;
                                            i9 = i9;
                                            unsafe = unsafe;
                                            i21 = i21;
                                            i27 = i20;
                                            this = this;
                                            if (i39 == 2) {
                                                iZzl5 = zzku.zzi(bArr, i27, zzktVar2);
                                                int i93 = zzktVar2.zza;
                                                if (i93 == 0) {
                                                    unsafe8.putObject(obj4, j, "");
                                                } else {
                                                    int i94 = iZzl5 + i93;
                                                    if ((i40 & 536870912) != 0 && !zzpv.zze(bArr, iZzl5, i94)) {
                                                        throw new zznn("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe8.putObject(obj4, j, new String(bArr, iZzl5, i93, zznl.zza));
                                                    iZzl5 = i94;
                                                }
                                                unsafe8.putInt(obj4, j3, i9);
                                                iZzm = iZzl5;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 60:
                                            this = this;
                                            zzktVar2 = zzktVar2;
                                            i28 = i9;
                                            unsafe = unsafe;
                                            i29 = i20;
                                            if (i39 == 2) {
                                                Object objZzB = this.zzB(obj4, i28, i21);
                                                int iZzn2 = zzku.zzn(objZzB, this.zzx(i21), bArr, i29, i2, zzktVar);
                                                this.zzK(obj4, i28, i21, objZzB);
                                                iZzm = iZzn2;
                                                i21 = i21;
                                                i27 = i29;
                                                i9 = i28;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            i21 = i21;
                                            i27 = i29;
                                            i9 = i28;
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 61:
                                            zzktVar2 = zzktVar2;
                                            unsafe = unsafe;
                                            i29 = i20;
                                            i28 = i9;
                                            this = this;
                                            if (i39 == 2) {
                                                iZza = zzku.zza(bArr, i29, zzktVar2);
                                                unsafe8.putObject(obj4, j, zzktVar2.zzc);
                                                unsafe8.putInt(obj4, j3, i28);
                                                iZzm = iZza;
                                                i27 = i29;
                                                i9 = i28;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            i21 = i21;
                                            i27 = i29;
                                            i9 = i28;
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 63:
                                            zzktVar2 = zzktVar2;
                                            unsafe = unsafe;
                                            i29 = i20;
                                            i28 = i9;
                                            this = this;
                                            if (i39 == 0) {
                                                iZza = zzku.zzi(bArr, i29, zzktVar2);
                                                int i95 = zzktVar2.zza;
                                                zznh zznhVarZzw2 = this.zzw(i21);
                                                if (zznhVarZzw2 == null || zznhVarZzw2.zza(i95)) {
                                                    unsafe8.putObject(obj4, j, Integer.valueOf(i95));
                                                    unsafe8.putInt(obj4, j3, i28);
                                                } else {
                                                    zzd(obj).zzj(i33, Long.valueOf(i95));
                                                }
                                                iZzm = iZza;
                                                i27 = i29;
                                                i9 = i28;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            i21 = i21;
                                            i27 = i29;
                                            i9 = i28;
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 66:
                                            zzktVar2 = zzktVar2;
                                            unsafe = unsafe;
                                            i29 = i20;
                                            i28 = i9;
                                            this = this;
                                            if (i39 == 0) {
                                                iZza = zzku.zzi(bArr, i29, zzktVar2);
                                                unsafe8.putObject(obj4, j, Integer.valueOf(zzli.zzF(zzktVar2.zza)));
                                                unsafe8.putInt(obj4, j3, i28);
                                                iZzm = iZza;
                                                i27 = i29;
                                                i9 = i28;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            i21 = i21;
                                            i27 = i29;
                                            i9 = i28;
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 67:
                                            zzktVar2 = zzktVar2;
                                            unsafe = unsafe;
                                            i29 = i20;
                                            i28 = i9;
                                            this = this;
                                            if (i39 == 0) {
                                                iZza = zzku.zzl(bArr, i29, zzktVar2);
                                                unsafe8.putObject(obj4, j, Long.valueOf(zzli.zzG(zzktVar2.zzb)));
                                                unsafe8.putInt(obj4, j3, i28);
                                                iZzm = iZza;
                                                i27 = i29;
                                                i9 = i28;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            i21 = i21;
                                            i27 = i29;
                                            i9 = i28;
                                            z = true;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                        case 68:
                                            if (i39 == 3) {
                                                this = this;
                                                i28 = i9;
                                                Object objZzB2 = this.zzB(obj4, i28, i21);
                                                i29 = i20;
                                                unsafe = unsafe;
                                                iZzm = zzku.zzm(objZzB2, this.zzx(i21), bArr, i29, i2, (i33 & (-8)) | 4, zzktVar);
                                                this.zzK(obj4, i28, i21, objZzB2);
                                                zzktVar2 = zzktVar2;
                                                i33 = i33;
                                                i27 = i29;
                                                i9 = i28;
                                                z = true;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            } else {
                                                z = true;
                                                i21 = i21;
                                                i27 = i20;
                                                iZzm = i27;
                                                if (iZzm != i27) {
                                                    i3 = i3;
                                                    i31 = i9;
                                                    zzktVar4 = zzktVar2;
                                                    i35 = i53;
                                                    i30 = -1;
                                                    i32 = i21;
                                                    i34 = i19;
                                                    unsafe5 = unsafe;
                                                    i2 = i2;
                                                } else {
                                                    i4 = i3;
                                                    iZzl = iZzm;
                                                    i35 = i53;
                                                    i32 = i21;
                                                    i34 = i19;
                                                }
                                            }
                                            break;
                                        default:
                                            z = true;
                                            i21 = i21;
                                            i27 = i20;
                                            iZzm = i27;
                                            if (iZzm != i27) {
                                                i3 = i3;
                                                i31 = i9;
                                                zzktVar4 = zzktVar2;
                                                i35 = i53;
                                                i30 = -1;
                                                i32 = i21;
                                                i34 = i19;
                                                unsafe5 = unsafe;
                                                i2 = i2;
                                            } else {
                                                i4 = i3;
                                                iZzl = iZzm;
                                                i35 = i53;
                                                i32 = i21;
                                                i34 = i19;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i39 == 2) {
                                        Unsafe unsafe9 = zzb;
                                        Object objZzz = this.zzz(i21);
                                        Object object = unsafe9.getObject(obj, j);
                                        if (zzod.zza(object)) {
                                            zzoc zzocVarZzb = zzoc.zza().zzb();
                                            zzod.zzb(zzocVarZzb, object);
                                            unsafe9.putObject(obj, j, zzocVarZzb);
                                        }
                                        throw null;
                                    }
                                    obj4 = obj;
                                    i4 = i3;
                                    i32 = i21;
                                    iZzl = i20;
                                    unsafe = unsafe3;
                                    zzktVar2 = zzktVar2;
                                    i35 = i53;
                                    i9 = i9;
                                    i34 = i19;
                                    z = true;
                                }
                            }
                        } else if (i39 == 2) {
                            zznk zznkVarZzd2 = (zznk) unsafe6.getObject(obj4, j);
                            if (!zznkVarZzd2.zzc()) {
                                int size2 = zznkVarZzd2.size();
                                zznkVarZzd2 = zznkVarZzd2.zzd(size2 == 0 ? 10 : size2 + size2);
                                unsafe6.putObject(obj4, j, zznkVarZzd2);
                            }
                            zzktVar4 = zzktVar;
                            iZzm = zzku.zze(this.zzx(iZzs), i42, bArr, i41, i2, zznkVarZzd2, zzktVar);
                            i2 = i2;
                            i3 = i3;
                            i33 = i42;
                            i32 = iZzs;
                            i35 = i53;
                            i30 = -1;
                            i31 = i9;
                            i34 = i34;
                            unsafe5 = unsafe6;
                        } else {
                            i19 = i34;
                            i20 = i41;
                            i21 = iZzs;
                            unsafe3 = unsafe6;
                            i33 = i42;
                            zzktVar2 = zzktVar;
                            i4 = i3;
                            i32 = i21;
                            iZzl = i20;
                            unsafe = unsafe3;
                            zzktVar2 = zzktVar2;
                            i35 = i53;
                            i9 = i9;
                            i34 = i19;
                            z = true;
                        }
                    }
                } else {
                    i8 = i30;
                    unsafe = unsafe5;
                    i4 = i3;
                    i9 = i38;
                    i32 = 0;
                    z = true;
                    int i96 = i7;
                    zzktVar2 = zzktVar4;
                    iZzl = i36;
                    i33 = i96;
                }
                if (i33 != i4 || i4 == 0) {
                    if (this.zzh) {
                        zzmo zzmoVar = zzktVar2.zzd;
                        int i97 = zzmo.zzb;
                        int i98 = zzos.zza;
                        if (zzmoVar != zzmo.zza) {
                            zzoi zzoiVar = this.zzg;
                            int i99 = zzku.zza;
                            zznc zzncVarZza = zzmoVar.zza(zzoiVar, i9);
                            if (zzncVarZza != null) {
                                i10 = i9;
                                zzna zznaVar = (zzna) obj4;
                                zznaVar.zzi();
                                zzmt zzmtVar = zznaVar.zzb;
                                zzpw zzpwVar = zzncVarZza.zza.zzb;
                                if (zzpwVar == zzpw.zzn) {
                                    zzku.zzi(bArr, iZzl, zzktVar2);
                                    throw null;
                                }
                                switch (zzpwVar.ordinal()) {
                                    case 0:
                                        i11 = iZzl + 8;
                                        objValueOf = Double.valueOf(Double.longBitsToDouble(zzku.zzp(bArr, iZzl)));
                                        iZzl = i11;
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 1:
                                        i11 = iZzl + 4;
                                        objValueOf = Float.valueOf(Float.intBitsToFloat(zzku.zzb(bArr, iZzl)));
                                        iZzl = i11;
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 2:
                                    case 3:
                                        iZzl = zzku.zzl(bArr, iZzl, zzktVar2);
                                        objValueOf = Long.valueOf(zzktVar2.zzb);
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 4:
                                    case 12:
                                        iZzl = zzku.zzi(bArr, iZzl, zzktVar2);
                                        objValueOf = Integer.valueOf(zzktVar2.zza);
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 5:
                                    case 15:
                                        i11 = iZzl + 8;
                                        objValueOf = Long.valueOf(zzku.zzp(bArr, iZzl));
                                        iZzl = i11;
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 6:
                                    case 14:
                                        i11 = iZzl + 4;
                                        objValueOf = Integer.valueOf(zzku.zzb(bArr, iZzl));
                                        iZzl = i11;
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 7:
                                        iZzl = zzku.zzl(bArr, iZzl, zzktVar2);
                                        if (zzktVar2.zzb == 0) {
                                            z = false;
                                        }
                                        objValueOf = Boolean.valueOf(z);
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 8:
                                        iZzl = zzku.zzg(bArr, iZzl, zzktVar2);
                                        obj2 = zzktVar2.zzc;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 9:
                                        throw null;
                                    case 10:
                                        throw null;
                                    case 11:
                                        iZzl = zzku.zza(bArr, iZzl, zzktVar2);
                                        obj2 = zzktVar2.zzc;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 13:
                                        throw new IllegalStateException("Shouldn't reach here.");
                                    case 16:
                                        iZzl = zzku.zzi(bArr, iZzl, zzktVar2);
                                        objValueOf = Integer.valueOf(zzli.zzF(zzktVar2.zza));
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    case 17:
                                        iZzl = zzku.zzl(bArr, iZzl, zzktVar2);
                                        objValueOf = Long.valueOf(zzli.zzG(zzktVar2.zzb));
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                    default:
                                        obj2 = objValueOf;
                                        zzmtVar.zzi(zzncVarZza.zza, obj2);
                                        iZzh = iZzl;
                                        break;
                                }
                            } else {
                                i10 = i9;
                                iZzh = zzku.zzh(i33, bArr, iZzl, i2, zzd(obj), zzktVar);
                            }
                        } else {
                            i10 = i9;
                            iZzh = zzku.zzh(i33, bArr, iZzl, i2, zzd(obj), zzktVar);
                        }
                    } else {
                        i10 = i9;
                        iZzh = zzku.zzh(i33, bArr, iZzl, i2, zzd(obj), zzktVar);
                    }
                    i2 = i2;
                    iZzm = iZzh;
                    i3 = i4;
                    zzktVar4 = zzktVar2;
                    i30 = i8;
                    i31 = i10;
                    unsafe5 = unsafe;
                } else {
                    i6 = iZzl;
                    i5 = 1048575;
                }
            } else {
                unsafe = unsafe5;
                i4 = i3;
                int i100 = iZzm;
                i5 = 1048575;
                i6 = i100;
            }
        }
        if (i35 != i5) {
            unsafe.putInt(obj4, i35, i34);
        }
        for (int i101 = this.zzk; i101 < this.zzl; i101++) {
            zzy(obj, this.zzj[i101], null, this.zzm, obj);
        }
        if (i4 == 0) {
            if (i6 != i2) {
                throw new zznn("Failed to parse the message.");
            }
        } else if (i6 > i2 || i33 != i4) {
            throw new zznn("Failed to parse the message.");
        }
        return i6;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final Object zze() {
        return ((zznd) this.zzg).zzv();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zznd) {
                zznd zzndVar = (zznd) obj;
                zzndVar.zzJ(Integer.MAX_VALUE);
                zzndVar.zza = 0;
                zzndVar.zzH();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzu = zzu(i);
                int i2 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j = i2;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i)) {
                                    zzx(i).zzf(zzb.getObject(obj, j));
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
                                ((zznk) zzps.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzoc) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i], i)) {
                        zzx(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i)) {
                    zzx(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            int i2 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i)) {
                        zzps.zzo(obj, j, zzps.zza(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i)) {
                        zzps.zzp(obj, j, zzps.zzb(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i)) {
                        zzps.zzm(obj, j, zzps.zzw(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i);
                    break;
                case 10:
                    if (zzN(obj2, i)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i);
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
                    zznk zznkVarZzd = (zznk) zzps.zzf(obj, j);
                    zznk zznkVar = (zznk) zzps.zzf(obj2, j);
                    int size = zznkVarZzd.size();
                    int size2 = zznkVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zznkVarZzd.zzc()) {
                            zznkVarZzd = zznkVarZzd.zzd(size2 + size);
                        }
                        zznkVarZzd.addAll(zznkVar);
                    }
                    if (size > 0) {
                        zznkVar = zznkVarZzd;
                    }
                    zzps.zzs(obj, j, zznkVar);
                    break;
                case 50:
                    int i4 = zzoy.zza;
                    zzps.zzs(obj, j, zzod.zzb(zzps.zzf(obj, j), zzps.zzf(obj2, j)));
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
                    if (zzR(obj2, i3, i)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 60:
                    zzF(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i3, i)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i);
                    break;
            }
        }
        zzoy.zzq(this.zzm, obj, obj2);
        if (this.zzh) {
            zzoy.zzp(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:188:0x064d  */
    /* JADX WARN: Code duplicated, block: B:392:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzh(Object obj, zzov zzovVar, zzmo zzmoVar) throws IOException {
        Object objValueOf;
        Object objZze;
        zzmoVar.getClass();
        zzD(obj);
        zzpl zzplVar = this.zzm;
        Object objZza = null;
        zzmt zzmtVarZzi = null;
        while (true) {
            try {
                int iZzc = zzovVar.zzc();
                int iZzq = zzq(iZzc);
                if (iZzq >= 0) {
                    int iZzu = zzu(iZzq);
                    try {
                        switch (zzt(iZzu)) {
                            case 0:
                                zzps.zzo(obj, iZzu & 1048575, zzovVar.zza());
                                zzH(obj, iZzq);
                                break;
                            case 1:
                                zzps.zzp(obj, iZzu & 1048575, zzovVar.zzb());
                                zzH(obj, iZzq);
                                break;
                            case 2:
                                zzps.zzr(obj, iZzu & 1048575, zzovVar.zzl());
                                zzH(obj, iZzq);
                                break;
                            case 3:
                                zzps.zzr(obj, iZzu & 1048575, zzovVar.zzo());
                                zzH(obj, iZzq);
                                break;
                            case 4:
                                zzps.zzq(obj, iZzu & 1048575, zzovVar.zzg());
                                zzH(obj, iZzq);
                                break;
                            case 5:
                                zzps.zzr(obj, iZzu & 1048575, zzovVar.zzk());
                                zzH(obj, iZzq);
                                break;
                            case 6:
                                zzps.zzq(obj, iZzu & 1048575, zzovVar.zzf());
                                zzH(obj, iZzq);
                                break;
                            case 7:
                                zzps.zzm(obj, iZzu & 1048575, zzovVar.zzN());
                                zzH(obj, iZzq);
                                break;
                            case 8:
                                zzG(obj, iZzu, zzovVar);
                                zzH(obj, iZzq);
                                break;
                            case 9:
                                zzoi zzoiVar = (zzoi) zzA(obj, iZzq);
                                zzovVar.zzu(zzoiVar, zzx(iZzq), zzmoVar);
                                zzJ(obj, iZzq, zzoiVar);
                                break;
                            case 10:
                                zzps.zzs(obj, iZzu & 1048575, zzovVar.zzp());
                                zzH(obj, iZzq);
                                break;
                            case 11:
                                zzps.zzq(obj, iZzu & 1048575, zzovVar.zzj());
                                zzH(obj, iZzq);
                                break;
                            case 12:
                                int iZze = zzovVar.zze();
                                zznh zznhVarZzw = zzw(iZzq);
                                if (zznhVarZzw == null || zznhVarZzw.zza(iZze)) {
                                    zzps.zzq(obj, iZzu & 1048575, iZze);
                                    zzH(obj, iZzq);
                                } else {
                                    objZza = zzoy.zzo(obj, iZzc, iZze, objZza, zzplVar);
                                }
                                break;
                            case 13:
                                zzps.zzq(obj, iZzu & 1048575, zzovVar.zzh());
                                zzH(obj, iZzq);
                                break;
                            case 14:
                                zzps.zzr(obj, iZzu & 1048575, zzovVar.zzm());
                                zzH(obj, iZzq);
                                break;
                            case 15:
                                zzps.zzq(obj, iZzu & 1048575, zzovVar.zzi());
                                zzH(obj, iZzq);
                                break;
                            case 16:
                                zzps.zzr(obj, iZzu & 1048575, zzovVar.zzn());
                                zzH(obj, iZzq);
                                break;
                            case 17:
                                zzoi zzoiVar2 = (zzoi) zzA(obj, iZzq);
                                zzovVar.zzt(zzoiVar2, zzx(iZzq), zzmoVar);
                                zzJ(obj, iZzq, zzoiVar2);
                                break;
                            case 18:
                                zzovVar.zzx(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 19:
                                zzovVar.zzB(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 20:
                                zzovVar.zzE(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 21:
                                zzovVar.zzM(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 22:
                                zzovVar.zzD(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 23:
                                zzovVar.zzA(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 24:
                                zzovVar.zzz(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 25:
                                zzovVar.zzv(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 26:
                                if (zzM(iZzu)) {
                                    ((zzlj) zzovVar).zzK(zznv.zza(obj, iZzu & 1048575), true);
                                } else {
                                    ((zzlj) zzovVar).zzK(zznv.zza(obj, iZzu & 1048575), false);
                                }
                                break;
                            case 27:
                                zzovVar.zzF(zznv.zza(obj, iZzu & 1048575), zzx(iZzq), zzmoVar);
                                break;
                            case 28:
                                zzovVar.zzw(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 29:
                                zzovVar.zzL(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 30:
                                List listZza = zznv.zza(obj, iZzu & 1048575);
                                zzovVar.zzy(listZza);
                                objZza = zzoy.zzn(obj, iZzc, listZza, zzw(iZzq), objZza, zzplVar);
                                break;
                            case 31:
                                zzovVar.zzG(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 32:
                                zzovVar.zzH(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 33:
                                zzovVar.zzI(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 34:
                                zzovVar.zzJ(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 35:
                                zzovVar.zzx(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 36:
                                zzovVar.zzB(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 37:
                                zzovVar.zzE(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 38:
                                zzovVar.zzM(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 39:
                                zzovVar.zzD(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 40:
                                zzovVar.zzA(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 41:
                                zzovVar.zzz(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 42:
                                zzovVar.zzv(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 43:
                                zzovVar.zzL(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 44:
                                List listZza2 = zznv.zza(obj, iZzu & 1048575);
                                zzovVar.zzy(listZza2);
                                objZza = zzoy.zzn(obj, iZzc, listZza2, zzw(iZzq), objZza, zzplVar);
                                break;
                            case 45:
                                zzovVar.zzG(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 46:
                                zzovVar.zzH(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 47:
                                zzovVar.zzI(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 48:
                                zzovVar.zzJ(zznv.zza(obj, iZzu & 1048575));
                                break;
                            case 49:
                                zzovVar.zzC(zznv.zza(obj, iZzu & 1048575), zzx(iZzq), zzmoVar);
                                break;
                            case 50:
                                Object objZzz = zzz(iZzq);
                                long jZzu = zzu(iZzq) & 1048575;
                                Object objZzf = zzps.zzf(obj, jZzu);
                                if (objZzf == null) {
                                    objZzf = zzoc.zza().zzb();
                                    zzps.zzs(obj, jZzu, objZzf);
                                } else if (zzod.zza(objZzf)) {
                                    Object objZzb = zzoc.zza().zzb();
                                    zzod.zzb(objZzb, objZzf);
                                    zzps.zzs(obj, jZzu, objZzb);
                                    objZzf = objZzb;
                                }
                                throw null;
                            case 51:
                                zzps.zzs(obj, iZzu & 1048575, Double.valueOf(zzovVar.zza()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 52:
                                zzps.zzs(obj, iZzu & 1048575, Float.valueOf(zzovVar.zzb()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 53:
                                zzps.zzs(obj, iZzu & 1048575, Long.valueOf(zzovVar.zzl()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 54:
                                zzps.zzs(obj, iZzu & 1048575, Long.valueOf(zzovVar.zzo()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 55:
                                zzps.zzs(obj, iZzu & 1048575, Integer.valueOf(zzovVar.zzg()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 56:
                                zzps.zzs(obj, iZzu & 1048575, Long.valueOf(zzovVar.zzk()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 57:
                                zzps.zzs(obj, iZzu & 1048575, Integer.valueOf(zzovVar.zzf()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 58:
                                zzps.zzs(obj, iZzu & 1048575, Boolean.valueOf(zzovVar.zzN()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 59:
                                zzG(obj, iZzu, zzovVar);
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 60:
                                zzoi zzoiVar3 = (zzoi) zzB(obj, iZzc, iZzq);
                                zzovVar.zzu(zzoiVar3, zzx(iZzq), zzmoVar);
                                zzK(obj, iZzc, iZzq, zzoiVar3);
                                break;
                            case 61:
                                zzps.zzs(obj, iZzu & 1048575, zzovVar.zzp());
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 62:
                                zzps.zzs(obj, iZzu & 1048575, Integer.valueOf(zzovVar.zzj()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 63:
                                int iZze2 = zzovVar.zze();
                                zznh zznhVarZzw2 = zzw(iZzq);
                                if (zznhVarZzw2 == null || zznhVarZzw2.zza(iZze2)) {
                                    zzps.zzs(obj, iZzu & 1048575, Integer.valueOf(iZze2));
                                    zzI(obj, iZzc, iZzq);
                                } else {
                                    objZza = zzoy.zzo(obj, iZzc, iZze2, objZza, zzplVar);
                                }
                                break;
                            case 64:
                                zzps.zzs(obj, iZzu & 1048575, Integer.valueOf(zzovVar.zzh()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 65:
                                zzps.zzs(obj, iZzu & 1048575, Long.valueOf(zzovVar.zzm()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 66:
                                zzps.zzs(obj, iZzu & 1048575, Integer.valueOf(zzovVar.zzi()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 67:
                                zzps.zzs(obj, iZzu & 1048575, Long.valueOf(zzovVar.zzn()));
                                zzI(obj, iZzc, iZzq);
                                break;
                            case 68:
                                zzoi zzoiVar4 = (zzoi) zzB(obj, iZzc, iZzq);
                                zzovVar.zzt(zzoiVar4, zzx(iZzq), zzmoVar);
                                zzK(obj, iZzc, iZzq, zzoiVar4);
                                break;
                            default:
                                if (objZza == null) {
                                    objZza = zzplVar.zza(obj);
                                }
                                if (!zzplVar.zzk(objZza, zzovVar, 0)) {
                                    for (int i = this.zzk; i < this.zzl; i++) {
                                        zzy(obj, this.zzj[i], objZza, zzplVar, obj);
                                    }
                                }
                                break;
                        }
                    } catch (zznm unused) {
                        if (objZza == null) {
                            objZza = zzplVar.zza(obj);
                        }
                        if (!zzplVar.zzk(objZza, zzovVar, 0)) {
                            for (int i2 = this.zzk; i2 < this.zzl; i2++) {
                                zzy(obj, this.zzj[i2], objZza, zzplVar, obj);
                            }
                            if (objZza != null) {
                                zzplVar.zzj(obj, objZza);
                            }
                        }
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                        zzy(obj, this.zzj[i3], objZza, zzplVar, obj);
                    }
                } else {
                    zznc zzncVarZza = !this.zzh ? null : zzmoVar.zza(this.zzg, iZzc);
                    if (zzncVarZza != null) {
                        if (zzmtVarZzi == null) {
                            zzmtVarZzi = ((zzna) obj).zzi();
                        }
                        zznb zznbVar = zzncVarZza.zza;
                        zzpw zzpwVar = zzpw.zzn;
                        zzpw zzpwVar2 = zznbVar.zzb;
                        if (zzpwVar2 == zzpwVar) {
                            zzovVar.zzg();
                            throw null;
                        }
                        switch (zzpwVar2.ordinal()) {
                            case 0:
                                objValueOf = Double.valueOf(zzovVar.zza());
                                break;
                            case 1:
                                objValueOf = Float.valueOf(zzovVar.zzb());
                                break;
                            case 2:
                                objValueOf = Long.valueOf(zzovVar.zzl());
                                break;
                            case 3:
                                objValueOf = Long.valueOf(zzovVar.zzo());
                                break;
                            case 4:
                                objValueOf = Integer.valueOf(zzovVar.zzg());
                                break;
                            case 5:
                                objValueOf = Long.valueOf(zzovVar.zzk());
                                break;
                            case 6:
                                objValueOf = Integer.valueOf(zzovVar.zzf());
                                break;
                            case 7:
                                objValueOf = Boolean.valueOf(zzovVar.zzN());
                                break;
                            case 8:
                                objValueOf = zzovVar.zzr();
                                break;
                            case 9:
                                Object objZze2 = zzmtVarZzi.zze(zzncVarZza.zza);
                                if (!(objZze2 instanceof zznd)) {
                                    throw null;
                                }
                                zzow zzowVarZzb = zzos.zza().zzb(objZze2.getClass());
                                if (!((zznd) objZze2).zzL()) {
                                    Object objZze3 = zzowVarZzb.zze();
                                    zzowVarZzb.zzg(objZze3, objZze2);
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objZze3);
                                    objZze2 = objZze3;
                                }
                                zzovVar.zzt(objZze2, zzowVarZzb, zzmoVar);
                                continue;
                                break;
                            case 10:
                                Object objZze4 = zzmtVarZzi.zze(zzncVarZza.zza);
                                if (!(objZze4 instanceof zznd)) {
                                    throw null;
                                }
                                zzow zzowVarZzb2 = zzos.zza().zzb(objZze4.getClass());
                                if (!((zznd) objZze4).zzL()) {
                                    Object objZze5 = zzowVarZzb2.zze();
                                    zzowVarZzb2.zzg(objZze5, objZze4);
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objZze5);
                                    objZze4 = objZze5;
                                }
                                zzovVar.zzu(objZze4, zzowVarZzb2, zzmoVar);
                                continue;
                                break;
                            case 11:
                                objValueOf = zzovVar.zzp();
                                break;
                            case 12:
                                objValueOf = Integer.valueOf(zzovVar.zzj());
                                break;
                            case 13:
                                throw new IllegalStateException("Shouldn't reach here.");
                            case 14:
                                objValueOf = Integer.valueOf(zzovVar.zzh());
                                break;
                            case 15:
                                objValueOf = Long.valueOf(zzovVar.zzm());
                                break;
                            case 16:
                                objValueOf = Integer.valueOf(zzovVar.zzi());
                                break;
                            case 17:
                                objValueOf = Long.valueOf(zzovVar.zzn());
                                break;
                            default:
                                objValueOf = null;
                                break;
                        }
                        int iOrdinal = zzncVarZza.zza.zzb.ordinal();
                        if ((iOrdinal == 9 || iOrdinal == 10) && (objZze = zzmtVarZzi.zze(zzncVarZza.zza)) != null) {
                            byte[] bArr = zznl.zzb;
                            objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                        }
                        zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                    } else {
                        if (objZza == null) {
                            objZza = zzplVar.zza(obj);
                        }
                        if (!zzplVar.zzk(objZza, zzovVar, 0)) {
                            for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                                zzy(obj, this.zzj[i4], objZza, zzplVar, obj);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.zzk; i5 < this.zzl; i5++) {
                    zzy(obj, this.zzj[i5], objZza, zzplVar, obj);
                }
                if (objZza != null) {
                    zzplVar.zzj(obj, objZza);
                }
                throw th;
            }
        }
        if (objZza != null) {
            zzplVar.zzj(obj, objZza);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzkt zzktVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzktVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzj(Object obj, zzpy zzpyVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        Map.Entry entry2;
        int i2;
        boolean z;
        boolean z2;
        if (this.zzh) {
            zzmt zzmtVar = ((zzna) obj).zzb;
            if (zzmtVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzmtVar.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < iArr.length) {
            int iZzu = zzu(i5);
            int[] iArr2 = this.zzc;
            int iZzt = zzt(iZzu);
            int i6 = iArr2[i5];
            if (iZzt <= 17) {
                int i7 = iArr2[i5 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i3) {
                    i4 = i8 == 1048575 ? 0 : unsafe.getInt(obj, i8);
                    i3 = i8;
                } else {
                    entry = entry;
                }
                i2 = 1 << (i7 >>> 20);
                i = i4;
                entry2 = entry;
            } else {
                i = i4;
                entry2 = entry;
                i2 = 0;
            }
            int i9 = i3;
            while (entry2 != null && ((zznb) entry2.getKey()).zza <= i6) {
                this.zzn.zzb(zzpyVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzf(i6, zzps.zza(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 1:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzo(i6, zzps.zzb(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 2:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzt(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 3:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzK(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 4:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzr(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 5:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzm(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 6:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzk(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 7:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzb(i6, zzps.zzw(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 8:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzT(i6, unsafe.getObject(obj, j), zzpyVar);
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 9:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzv(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 10:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzd(i6, (zzle) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 11:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzI(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 12:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzi(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 13:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzx(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 14:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzz(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 15:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzB(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 16:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzD(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 17:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i5, i9, i, i2)) {
                        zzpyVar.zzq(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 18:
                    z = false;
                    zzoy.zzs(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 19:
                    z = false;
                    zzoy.zzw(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 20:
                    z = false;
                    zzoy.zzy(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 21:
                    z = false;
                    zzoy.zzE(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 22:
                    z = false;
                    zzoy.zzx(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 23:
                    z = false;
                    zzoy.zzv(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 24:
                    z = false;
                    zzoy.zzu(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 25:
                    z = false;
                    zzoy.zzr(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 26:
                    int i10 = this.zzc[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i11 = zzoy.zza;
                    if (list != null && !list.isEmpty()) {
                        zzpyVar.zzH(i10, list);
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 27:
                    int i12 = this.zzc[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx = zzx(i5);
                    int i13 = zzoy.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((zzlo) zzpyVar).zzv(i12, list2.get(i14), zzowVarZzx);
                        }
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 28:
                    int i15 = this.zzc[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzoy.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzpyVar.zze(i15, list3);
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 29:
                    z2 = false;
                    zzoy.zzD(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 30:
                    z2 = false;
                    zzoy.zzt(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 31:
                    z2 = false;
                    zzoy.zzz(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 32:
                    z2 = false;
                    zzoy.zzA(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 33:
                    z2 = false;
                    zzoy.zzB(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 34:
                    z2 = false;
                    zzoy.zzC(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    it = it;
                    iArr = iArr;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 35:
                    zzoy.zzs(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 36:
                    zzoy.zzw(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 37:
                    zzoy.zzy(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 38:
                    zzoy.zzE(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 39:
                    zzoy.zzx(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 40:
                    zzoy.zzv(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 41:
                    zzoy.zzu(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 42:
                    zzoy.zzr(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 43:
                    zzoy.zzD(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 44:
                    zzoy.zzt(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 45:
                    zzoy.zzz(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 46:
                    zzoy.zzA(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 47:
                    zzoy.zzB(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 48:
                    zzoy.zzC(this.zzc[i5], (List) unsafe.getObject(obj, j), zzpyVar, true);
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 49:
                    int i17 = this.zzc[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx2 = zzx(i5);
                    int i18 = zzoy.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            ((zzlo) zzpyVar).zzq(i17, list4.get(i19), zzowVarZzx2);
                        }
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 51:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzf(i6, zzn(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 52:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzo(i6, zzo(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 53:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzt(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 54:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzK(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 55:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzr(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 56:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzm(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 57:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzk(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 58:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzb(i6, zzS(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 59:
                    if (zzR(obj, i6, i5)) {
                        zzT(i6, unsafe.getObject(obj, j), zzpyVar);
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 60:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzv(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 61:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzd(i6, (zzle) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 62:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzI(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 63:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzi(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 64:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzx(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 65:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzz(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 66:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzB(i6, zzp(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 67:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzD(i6, zzv(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                case 68:
                    if (zzR(obj, i6, i5)) {
                        zzpyVar.zzq(i6, unsafe.getObject(obj, j), zzx(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
                default:
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i4 = i;
                    break;
            }
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzn.zzb(zzpyVar, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        ((zznd) obj).zzc.zzl(zzpyVar);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzF;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i) || Double.doubleToLongBits(zzps.zza(obj, j)) != Double.doubleToLongBits(zzps.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i) || Float.floatToIntBits(zzps.zzb(obj, j)) != Float.floatToIntBits(zzps.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i) || zzps.zzw(obj, j) != zzps.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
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
                    zZzF = zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j));
                    break;
                case 50:
                    zZzF = zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j));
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
                    long jZzr = zzr(i) & 1048575;
                    if (zzps.zzc(obj, jZzr) != zzps.zzc(obj2, jZzr) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzF) {
                return false;
            }
        }
        if (!((zznd) obj).zzc.equals(((zznd) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzna) obj).zzb.equals(((zzna) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0 A[LOOP:1: B:45:0x00af->B:50:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzow zzowVarZzx;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzu = zzu(i7);
            int i9 = this.zzc[i7 + 2];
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
            if ((268435456 & iZzu) != 0 && !zzO(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj, i7, i, i2, i11) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzps.zzf(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzowVarZzx = zzx(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzowVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj, i8, i7) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzps.zzf(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzowVarZzx = zzx(i7);
                    while (i3 < list.size()) {
                        if (!zzowVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzoc) zzps.zzf(obj, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzna) obj).zzb.zzk();
    }
}
