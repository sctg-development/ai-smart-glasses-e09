package com.google.android.gms.internal.p002firebaseauthapi;

import defpackage.nu2;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzamq<T> implements zzanb<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzanz.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzamm zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzamu zzn;
    private final zzalw zzo;
    private final zzanu<?, ?> zzp;
    private final zzakw<?> zzq;
    private final zzamf zzr;

    private zzamq(int[] iArr, Object[] objArr, int i, int i2, zzamm zzammVar, boolean z, int[] iArr2, int i3, int i4, zzamu zzamuVar, zzalw zzalwVar, zzanu<?, ?> zzanuVar, zzakw<?> zzakwVar, zzamf zzamfVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzammVar instanceof zzalf;
        this.zzh = zzakwVar != null && zzakwVar.zza(zzammVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzn = zzamuVar;
        this.zzo = zzalwVar;
        this.zzp = zzanuVar;
        this.zzq = zzakwVar;
        this.zzg = zzammVar;
        this.zzr = zzamfVar;
    }

    private static <T> double zza(T t, long j) {
        return ((Double) zzanz.zze(t, j)).doubleValue();
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzanz.zze(t, j)).floatValue();
    }

    private static <T> int zzc(T t, long j) {
        return ((Integer) zzanz.zze(t, j)).intValue();
    }

    private static <T> long zzd(T t, long j) {
        return ((Long) zzanz.zze(t, j)).longValue();
    }

    private final zzanb zze(int i) {
        int i2 = (i / 3) << 1;
        zzanb zzanbVar = (zzanb) this.zzd[i2];
        if (zzanbVar != null) {
            return zzanbVar;
        }
        zzanb<T> zzanbVarZza = zzamx.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzanbVarZza;
        return zzanbVarZza;
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static int zza(byte[] bArr, int i, int i2, zzaog zzaogVar, Class<?> cls, zzaju zzajuVar) throws IOException {
        switch (zzamp.zza[zzaogVar.ordinal()]) {
            case 1:
                int iZzd = zzajr.zzd(bArr, i, zzajuVar);
                zzajuVar.zzc = Boolean.valueOf(zzajuVar.zzb != 0);
                return iZzd;
            case 2:
                return zzajr.zza(bArr, i, zzajuVar);
            case 3:
                zzajuVar.zzc = Double.valueOf(zzajr.zza(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzajuVar.zzc = Integer.valueOf(zzajr.zzc(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzajuVar.zzc = Long.valueOf(zzajr.zzd(bArr, i));
                return i + 8;
            case 8:
                zzajuVar.zzc = Float.valueOf(zzajr.zzb(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zzajr.zzc(bArr, i, zzajuVar);
                zzajuVar.zzc = Integer.valueOf(zzajuVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zzajr.zzd(bArr, i, zzajuVar);
                zzajuVar.zzc = Long.valueOf(zzajuVar.zzb);
                return iZzd2;
            case 14:
                return zzajr.zza(zzamx.zza().zza((Class) cls), bArr, i, i2, zzajuVar);
            case 15:
                int iZzc2 = zzajr.zzc(bArr, i, zzajuVar);
                zzajuVar.zzc = Integer.valueOf(zzakh.zza(zzajuVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zzajr.zzd(bArr, i, zzajuVar);
                zzajuVar.zzc = Long.valueOf(zzakh.zza(zzajuVar.zzb));
                return iZzd3;
            case 17:
                return zzajr.zzb(bArr, i, zzajuVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i) {
        return this.zzc[i + 1];
    }

    private final zzalj zzd(int i) {
        return (zzalj) this.zzd[((i / 3) << 1) + 1];
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzalf) {
            return ((zzalf) obj).zzw();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zzb(T t) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzc = zzc(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzalh.zza(Double.doubleToLongBits(zzanz.zza(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzanz.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzalh.zza(zzanz.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzalh.zza(zzanz.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzanz.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzalh.zza(zzanz.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzanz.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzalh.zza(zzanz.zzh(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzanz.zze(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZze = zzanz.zze(t, j);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzanz.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzanz.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzanz.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzanz.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzalh.zza(zzanz.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzanz.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzalh.zza(zzanz.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZze2 = zzanz.zze(t, j);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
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
                    i = i2 * 53;
                    iZza = zzanz.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzanz.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzalh.zza(Double.doubleToLongBits(zza(t, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzb(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzalh.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzalh.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 56:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzalh.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 57:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 58:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzalh.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzanz.zze(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzanz.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzanz.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 62:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 63:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 64:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 65:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzalh.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 66:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 67:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzalh.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzanz.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzp.zzd(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(t).hashCode() : iHashCode2;
    }

    public static zzanx zzc(Object obj) {
        zzalf zzalfVar = (zzalf) obj;
        zzanx zzanxVar = zzalfVar.zzb;
        if (zzanxVar != zzanx.zzc()) {
            return zzanxVar;
        }
        zzanx zzanxVarZzd = zzanx.zzd();
        zzalfVar.zzb = zzanxVarZzd;
        return zzanxVarZzd;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zzd(T t) {
        if (zzg(t)) {
            if (t instanceof zzalf) {
                zzalf zzalfVar = (zzalf) t;
                zzalfVar.zzb(Integer.MAX_VALUE);
                zzalfVar.zza = 0;
                zzalfVar.zzu();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int iZzc = zzc(i);
                long j = 1048575 & iZzc;
                int i2 = (iZzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 == 60 || i2 == 68) {
                        if (zzc(t, this.zzc[i], i)) {
                            zze(i).zzd(zzb.getObject(t, j));
                        }
                    } else {
                        switch (i2) {
                            case 17:
                                if (zzc((Object) t, i)) {
                                    zze(i).zzd(zzb.getObject(t, j));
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
                                this.zzo.zzb(t, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j);
                                if (object != null) {
                                    unsafe.putObject(t, j, this.zzr.zzc(object));
                                }
                                break;
                        }
                    }
                } else if (zzc((Object) t, i)) {
                    zze(i).zzd(zzb.getObject(t, j));
                }
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7 A[LOOP:2: B:52:0x00e6->B:57:0x00f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.firebase-auth-api.zzanb] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.firebase-auth-api.zzanb] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zze(T t) {
        int i;
        int i2;
        List list;
        ?? Zze;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzl) {
            int i7 = this.zzk[i6];
            int i8 = this.zzc[i7];
            int iZzc = zzc(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(t, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iZzc) != 0 && !zza(t, i7, i, i2, i11)) {
                return false;
            }
            int i12 = (267386880 & iZzc) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zza(t, i7, i, i2, i11) && !zza((Object) t, iZzc, zze(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzanz.zze(t, iZzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zze = zze(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zze.zze(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzc(t, i8, i7) && !zza((Object) t, iZzc, zze(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzanz.zze(t, iZzc & 1048575);
                if (list.isEmpty()) {
                    Zze = zze(i7);
                    while (i3 < list.size()) {
                        if (!Zze.zze(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzd = this.zzr.zzd(zzanz.zze(t, iZzc & 1048575));
                if (mapZzd.isEmpty()) {
                    continue;
                } else if (this.zzr.zza(zzf(i7)).zzc.zzb() == zzaoj.MESSAGE) {
                    ?? Zza = 0;
                    for (Object obj : mapZzd.values()) {
                        if (Zza == 0) {
                            Zza = Zza;
                            Zza = zzamx.zza().zza((Class) obj.getClass());
                        }
                        Zza = Zza;
                        if (!Zza.zze(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        return !this.zzh || this.zzq.zza(t).zzg();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((Object) t, i) == zzc((Object) t2, i);
    }

    private final boolean zzc(T t, int i) {
        int iZzb = zzb(i);
        long j = iZzb & 1048575;
        if (j != 1048575) {
            return (zzanz.zzc(t, j) & (1 << (iZzb >>> 20))) != 0;
        }
        int iZzc = zzc(i);
        long j2 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzanz.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzanz.zzb(t, j2)) != 0;
            case 2:
                return zzanz.zzd(t, j2) != 0;
            case 3:
                return zzanz.zzd(t, j2) != 0;
            case 4:
                return zzanz.zzc(t, j2) != 0;
            case 5:
                return zzanz.zzd(t, j2) != 0;
            case 6:
                return zzanz.zzc(t, j2) != 0;
            case 7:
                return zzanz.zzh(t, j2);
            case 8:
                Object objZze = zzanz.zze(t, j2);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zzajv) {
                    return !zzajv.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzanz.zze(t, j2) != null;
            case 10:
                return !zzajv.zza.equals(zzanz.zze(t, j2));
            case 11:
                return zzanz.zzc(t, j2) != 0;
            case 12:
                return zzanz.zzc(t, j2) != 0;
            case 13:
                return zzanz.zzc(t, j2) != 0;
            case 14:
                return zzanz.zzd(t, j2) != 0;
            case 15:
                return zzanz.zzc(t, j2) != 0;
            case 16:
                return zzanz.zzd(t, j2) != 0;
            case 17:
                return zzanz.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0071 A[PHI: r12
      0x0071: PHI (r12v4 int) = 
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v8 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v9 int)
      (r12v1 int)
     binds: [B:18:0x0058, B:180:0x04cf, B:177:0x04bb, B:171:0x0495, B:168:0x0478, B:165:0x045d, B:162:0x0444, B:159:0x042b, B:156:0x0415, B:153:0x0401, B:150:0x03e9, B:147:0x03d0, B:144:0x03b1, B:123:0x02bd, B:120:0x02a7, B:117:0x0291, B:114:0x027b, B:111:0x0265, B:108:0x024f, B:105:0x0239, B:102:0x0223, B:99:0x020e, B:96:0x01f9, B:93:0x01e4, B:90:0x01cf, B:87:0x01ba, B:83:0x01a2, B:78:0x016e, B:75:0x0162, B:72:0x0152, B:69:0x0142, B:66:0x0132, B:63:0x0126, B:60:0x011a, B:57:0x010e, B:51:0x00f0, B:48:0x00dd, B:45:0x00cc, B:42:0x00bd, B:39:0x00ae, B:37:0x00a8, B:35:0x00a1, B:32:0x0096, B:29:0x0087, B:26:0x0078, B:23:0x0070, B:21:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zza(T t) {
        int i;
        int i2;
        int i3;
        int iZza;
        int iZza2;
        int iZzd;
        boolean z;
        int iZzc;
        int iZzd2;
        int iZzh;
        int iZzi;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < this.zzc.length) {
            int iZzc2 = zzc(i7);
            int i9 = (267386880 & iZzc2) >>> 20;
            int[] iArr = this.zzc;
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i5) {
                    i6 = i12 == i4 ? 0 : unsafe.getInt(t, i12);
                    i5 = i12;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            long j = iZzc2 & i4;
            if (i9 >= zzalc.zza.zza()) {
                zzalc.zzb.zza();
            }
            switch (i9) {
                case 0:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzakn.zza(i10, 0.0d);
                        i8 += iZza;
                    }
                    break;
                case 1:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzakn.zza(i10, 0.0f);
                        i8 += iZza;
                    }
                    break;
                case 2:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzakn.zzb(i10, unsafe.getLong(t, j));
                        i8 += iZza;
                    }
                    break;
                case 3:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzakn.zze(i10, unsafe.getLong(t, j));
                        i8 += iZza;
                    }
                    break;
                case 4:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzakn.zzc(i10, unsafe.getInt(t, j));
                        i8 += iZza;
                    }
                    break;
                case 5:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzakn.zza(i10, 0L);
                        i8 += iZza;
                    }
                    break;
                case 6:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzakn.zzb(i10, 0);
                        i8 += iZza;
                    }
                    break;
                case 7:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzakn.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 8:
                    if (zza(t, i7, i, i2, i3)) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzajv) {
                            iZza2 = zzakn.zza(i10, (zzajv) object);
                        } else {
                            iZza2 = zzakn.zza(i10, (String) object);
                        }
                        i8 += iZza2;
                    }
                    break;
                case 9:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzand.zza(i10, unsafe.getObject(t, j), (zzanb<?>) zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 10:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzakn.zza(i10, (zzajv) unsafe.getObject(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 11:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzakn.zzf(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 12:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzakn.zza(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 13:
                    if (zza(t, i7, i, i2, i3)) {
                        iZzd = zzakn.zzd(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 14:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzakn.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 15:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzakn.zze(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 16:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzakn.zzd(i10, unsafe.getLong(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 17:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzand.zza(i10, (zzamm) unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 18:
                    iZza2 = zzand.zzd(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZza2;
                    break;
                case 19:
                    z = false;
                    iZzc = zzand.zzc(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 20:
                    z = false;
                    iZzc = zzand.zzf(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 21:
                    z = false;
                    iZzc = zzand.zzj(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 22:
                    z = false;
                    iZzc = zzand.zze(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 23:
                    z = false;
                    iZzc = zzand.zzd(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 24:
                    z = false;
                    iZzc = zzand.zzc(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 25:
                    z = false;
                    iZzc = zzand.zza(i10, (List<?>) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 26:
                    iZza2 = zzand.zzb(i10, (List) unsafe.getObject(t, j));
                    i8 += iZza2;
                    break;
                case 27:
                    iZza2 = zzand.zzb(i10, (List<?>) unsafe.getObject(t, j), (zzanb<?>) zze(i7));
                    i8 += iZza2;
                    break;
                case 28:
                    iZza2 = zzand.zza(i10, (List<zzajv>) unsafe.getObject(t, j));
                    i8 += iZza2;
                    break;
                case 29:
                    iZza2 = zzand.zzi(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZza2;
                    break;
                case 30:
                    z = false;
                    iZzc = zzand.zzb(i10, (List<Integer>) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 31:
                    z = false;
                    iZzc = zzand.zzc(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 32:
                    z = false;
                    iZzc = zzand.zzd(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 33:
                    z = false;
                    iZzc = zzand.zzg(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 34:
                    z = false;
                    iZzc = zzand.zzh(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 35:
                    iZzd2 = zzand.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 36:
                    iZzd2 = zzand.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 37:
                    iZzd2 = zzand.zzf((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 38:
                    iZzd2 = zzand.zzj((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 39:
                    iZzd2 = zzand.zze((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 40:
                    iZzd2 = zzand.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 41:
                    iZzd2 = zzand.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 42:
                    iZzd2 = zzand.zza((List<?>) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 43:
                    iZzd2 = zzand.zzi((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 44:
                    iZzd2 = zzand.zzb((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 45:
                    iZzd2 = zzand.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 46:
                    iZzd2 = zzand.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 47:
                    iZzd2 = zzand.zzg((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 48:
                    iZzd2 = zzand.zzh((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzh = zzakn.zzh(i10);
                        iZzi = zzakn.zzi(iZzd2);
                        iZzd = iZzh + iZzi + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 49:
                    iZza2 = zzand.zza(i10, (List<zzamm>) unsafe.getObject(t, j), (zzanb<?>) zze(i7));
                    i8 += iZza2;
                    break;
                case 50:
                    iZza2 = this.zzr.zza(i10, unsafe.getObject(t, j), zzf(i7));
                    i8 += iZza2;
                    break;
                case 51:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zza(i10, 0.0d);
                        i8 += iZza2;
                    }
                    break;
                case 52:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zza(i10, 0.0f);
                        i8 += iZza2;
                    }
                    break;
                case 53:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zzb(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 54:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zze(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 55:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zzc(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 56:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zza(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 57:
                    if (zzc(t, i10, i7)) {
                        iZzd = zzakn.zzb(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 58:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 59:
                    if (zzc(t, i10, i7)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzajv) {
                            iZza2 = zzakn.zza(i10, (zzajv) object2);
                        } else {
                            iZza2 = zzakn.zza(i10, (String) object2);
                        }
                        i8 += iZza2;
                    }
                    break;
                case 60:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzand.zza(i10, unsafe.getObject(t, j), (zzanb<?>) zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 61:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zza(i10, (zzajv) unsafe.getObject(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 62:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zzf(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 63:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zza(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 64:
                    if (zzc(t, i10, i7)) {
                        iZzd = zzakn.zzd(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 65:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 66:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zze(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 67:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzakn.zzd(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 68:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzand.zza(i10, (zzamm) unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                default:
                    break;
            }
            i7 += 3;
            i5 = i;
            i6 = i2;
            i4 = 1048575;
        }
        int iZza3 = 0;
        zzanu<?, ?> zzanuVar = this.zzp;
        int iZza4 = i8 + zzanuVar.zza(zzanuVar.zzd(t));
        if (!this.zzh) {
            return iZza4;
        }
        zzakx<T> zzakxVarZza = this.zzq.zza(t);
        int iZzb = zzakxVarZza.zza.zzb();
        for (int i13 = 0; i13 < iZzb; i13++) {
            Map.Entry entryZza = zzakxVarZza.zza.zza(i13);
            iZza3 += zzakx.zza((zzakz<?>) entryZza.getKey(), entryZza.getValue());
        }
        for (Map.Entry entry : zzakxVarZza.zza.zzc()) {
            iZza3 += zzakx.zza((zzakz<?>) entry.getKey(), entry.getValue());
        }
        return iZza4 + iZza3;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzanz.zze(t, j)).booleanValue();
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzanz.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private final int zzb(int i) {
        return this.zzc[i + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i) {
        int i2 = this.zzc[i];
        if (zzc(t2, i2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zzanb zzanbVarZze = zze(i);
                if (!zzc(t, i2, i)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzanbVarZze.zza();
                        zzanbVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb(t, i2, i);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzanbVarZze.zza();
                    zzanbVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzanbVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
        }
    }

    private final void zzb(T t, int i) {
        int iZzb = zzb(i);
        long j = 1048575 & iZzb;
        if (j == 1048575) {
            return;
        }
        zzanz.zza((Object) t, j, (1 << (iZzb >>> 20)) | zzanz.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzanz.zza((Object) t, zzb(i2) & 1048575, i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean zZza = true;
            if (i < length) {
                int iZzc = zzc(i);
                long j = iZzc & 1048575;
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzanz.zza(t, j)) != Double.doubleToLongBits(zzanz.zza(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzanz.zzb(t, j)) != Float.floatToIntBits(zzanz.zzb(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzanz.zzd(t, j) != zzanz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzanz.zzd(t, j) != zzanz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzanz.zzc(t, j) != zzanz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzanz.zzd(t, j) != zzanz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzanz.zzc(t, j) != zzanz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzanz.zzh(t, j) != zzanz.zzh(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzand.zza(zzanz.zze(t, j), zzanz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzand.zza(zzanz.zze(t, j), zzanz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzand.zza(zzanz.zze(t, j), zzanz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzanz.zzc(t, j) != zzanz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzanz.zzc(t, j) != zzanz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzanz.zzc(t, j) != zzanz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzanz.zzd(t, j) != zzanz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzanz.zzc(t, j) != zzanz.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzanz.zzd(t, j) != zzanz.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzand.zza(zzanz.zze(t, j), zzanz.zze(t2, j))) {
                            zZza = false;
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
                        zZza = zzand.zza(zzanz.zze(t, j), zzanz.zze(t2, j));
                        break;
                    case 50:
                        zZza = zzand.zza(zzanz.zze(t, j), zzanz.zze(t2, j));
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
                        long jZzb = zzb(i) & 1048575;
                        if (zzanz.zzc(t, jZzb) != zzanz.zzc(t2, jZzb) || !zzand.zza(zzanz.zze(t, j), zzanz.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzp.zzd(t).equals(this.zzp.zzd(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t).equals(this.zzq.zza(t2));
                }
                return true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:390:0x093a A[PHI: r7 r8 r9 r10 r12 r13 r15
      0x093a: PHI (r7v132 int) = (r7v69 int), (r7v70 int), (r7v71 int), (r7v86 int), (r7v101 int), (r7v120 int), (r7v133 int) binds: [B:384:0x0919, B:364:0x08b8, B:344:0x0858, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x093a: PHI (r8v139 int) = 
      (r8v95 int)
      (r8v96 int)
      (r8v97 int)
      (r8v107 int)
      (r8v119 int)
      (r8v130 int)
      (r37v0 int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
     binds: [B:384:0x0919, B:364:0x08b8, B:344:0x0858, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x093a: PHI (r9v106 int) = (r9v76 int), (r9v77 int), (r9v78 int), (r9v85 int), (r9v93 int), (r9v102 int), (r9v107 int) binds: [B:384:0x0919, B:364:0x08b8, B:344:0x0858, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x093a: PHI (r10v79 sun.misc.Unsafe) = 
      (r10v39 sun.misc.Unsafe)
      (r10v40 sun.misc.Unsafe)
      (r10v41 sun.misc.Unsafe)
      (r10v52 sun.misc.Unsafe)
      (r10v66 sun.misc.Unsafe)
      (r10v74 sun.misc.Unsafe)
      (r10v80 sun.misc.Unsafe)
     binds: [B:384:0x0919, B:364:0x08b8, B:344:0x0858, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x093a: PHI (r12v96 int) = (r12v64 int), (r12v65 int), (r12v66 int), (r12v73 int), (r12v81 int), (r12v91 int), (r12v97 int) binds: [B:384:0x0919, B:364:0x08b8, B:344:0x0858, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x093a: PHI (r13v84 int) = (r13v52 int), (r13v53 int), (r13v54 int), (r13v61 int), (r13v69 int), (r13v77 int), (r13v85 int) binds: [B:384:0x0919, B:364:0x08b8, B:344:0x0858, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x093a: PHI (r15v38 com.google.android.gms.internal.firebase-auth-api.zzaju) = 
      (r15v13 com.google.android.gms.internal.firebase-auth-api.zzaju)
      (r15v14 com.google.android.gms.internal.firebase-auth-api.zzaju)
      (r15v15 com.google.android.gms.internal.firebase-auth-api.zzaju)
      (r15v22 com.google.android.gms.internal.firebase-auth-api.zzaju)
      (r15v27 com.google.android.gms.internal.firebase-auth-api.zzaju)
      (r15v33 com.google.android.gms.internal.firebase-auth-api.zzaju)
      (r15v39 com.google.android.gms.internal.firebase-auth-api.zzaju)
     binds: [B:384:0x0919, B:364:0x08b8, B:344:0x0858, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:516:0x0cd3 A[PHI: r4 r5 r8 r11 r19
      0x0cd3: PHI (r4v80 int) = 
      (r4v51 int)
      (r4v52 int)
      (r4v53 int)
      (r4v54 int)
      (r4v55 int)
      (r4v57 int)
      (r4v59 int)
      (r4v60 int)
      (r4v70 int)
      (r4v81 int)
     binds: [B:514:0x0cbf, B:511:0x0ca1, B:508:0x0c83, B:505:0x0c66, B:502:0x0c49, B:498:0x0c29, B:490:0x0c00, B:476:0x0bc4, B:453:0x0b0d, B:442:0x0a9f] A[DONT_GENERATE, DONT_INLINE]
      0x0cd3: PHI (r5v83 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>) = 
      (r5v57 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v58 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v59 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v60 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v61 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v63 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v65 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v66 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v75 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
      (r5v84 'this' com.google.android.gms.internal.firebase-auth-api.zzamq<T>)
     binds: [B:514:0x0cbf, B:511:0x0ca1, B:508:0x0c83, B:505:0x0c66, B:502:0x0c49, B:498:0x0c29, B:490:0x0c00, B:476:0x0bc4, B:453:0x0b0d, B:442:0x0a9f] A[DONT_GENERATE, DONT_INLINE]
      0x0cd3: PHI (r8v90 int) = 
      (r8v62 int)
      (r8v63 int)
      (r8v64 int)
      (r8v65 int)
      (r8v66 int)
      (r8v68 int)
      (r8v70 int)
      (r8v71 int)
      (r8v79 int)
      (r8v91 int)
     binds: [B:514:0x0cbf, B:511:0x0ca1, B:508:0x0c83, B:505:0x0c66, B:502:0x0c49, B:498:0x0c29, B:490:0x0c00, B:476:0x0bc4, B:453:0x0b0d, B:442:0x0a9f] A[DONT_GENERATE, DONT_INLINE]
      0x0cd3: PHI (r11v40 int) = 
      (r11v15 int)
      (r11v16 int)
      (r11v17 int)
      (r11v18 int)
      (r11v19 int)
      (r11v21 int)
      (r11v23 int)
      (r11v24 int)
      (r11v32 int)
      (r11v41 int)
     binds: [B:514:0x0cbf, B:511:0x0ca1, B:508:0x0c83, B:505:0x0c66, B:502:0x0c49, B:498:0x0c29, B:490:0x0c00, B:476:0x0bc4, B:453:0x0b0d, B:442:0x0a9f] A[DONT_GENERATE, DONT_INLINE]
      0x0cd3: PHI (r19v52 int) = 
      (r19v31 int)
      (r19v32 int)
      (r19v33 int)
      (r19v34 int)
      (r19v35 int)
      (r19v37 int)
      (r19v39 int)
      (r19v40 int)
      (r19v44 int)
      (r19v53 int)
     binds: [B:514:0x0cbf, B:511:0x0ca1, B:508:0x0c83, B:505:0x0c66, B:502:0x0c49, B:498:0x0c29, B:490:0x0c00, B:476:0x0bc4, B:453:0x0b0d, B:442:0x0a9f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:592:0x094c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0d53 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x0cd6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x093d A[SYNTHETIC] */
    public final int zza(T t, byte[] bArr, int i, int i2, int i3, zzaju zzajuVar) throws IOException {
        Unsafe unsafe;
        int i4;
        zzamq<T> zzamqVar;
        int i5;
        int i6;
        int iZza;
        int i7;
        int i8;
        zzaju zzajuVar2;
        int i9;
        int i10;
        int i11;
        int iZzc;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        zzaju zzajuVar3;
        int i17;
        int i18;
        int i19;
        int iZzd;
        int i20;
        int i21;
        int i22;
        int iZza2;
        int i23;
        int i24;
        int iZzc2;
        Object obj;
        int i25;
        int i26;
        Unsafe unsafe2;
        Object obj2;
        zzalm zzalmVarZza;
        zzaju zzajuVar4;
        int i27;
        int i28;
        Unsafe unsafe3;
        int i29;
        int iZzc3;
        int iZza3;
        int i30;
        Unsafe unsafe4;
        int i31;
        int i32;
        int i33;
        zzaju zzajuVar5;
        int i34;
        int i35;
        zzalm zzalmVar;
        zzaju zzajuVar6;
        int i36;
        int iZza4;
        zzamq<T> zzamqVar2 = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i37 = i2;
        i3 = i3;
        zzaju zzajuVar7 = zzajuVar;
        zzf(t);
        Unsafe unsafe5 = zzb;
        int iZza5 = i;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        int i41 = -1;
        int i42 = 1048575;
        while (true) {
            if (iZza5 < i37) {
                int i43 = iZza5 + 1;
                int i44 = bArr2[iZza5];
                if (i44 < 0) {
                    int iZza6 = zzajr.zza(i44, bArr2, i43, zzajuVar7);
                    i6 = zzajuVar7.zza;
                    i43 = iZza6;
                } else {
                    i6 = i44;
                }
                int i45 = (i6 == true ? 1 : 0) >>> 3;
                int i46 = (i6 == true ? 1 : 0) & 7;
                if (i45 > i41) {
                    iZza = (i45 < zzamqVar2.zze || i45 > zzamqVar2.zzf) ? -1 : zzamqVar2.zza(i45, i38 / 3);
                } else {
                    iZza = zzamqVar2.zza(i45);
                }
                int i47 = iZza;
                if (i47 != -1) {
                    int[] iArr = zzamqVar2.zzc;
                    int i48 = iArr[i47 + 1];
                    int i49 = (i48 & 267386880) >>> 20;
                    int i50 = i43;
                    boolean z = i6 == true ? 1 : 0;
                    long j = i48 & 1048575;
                    if (i49 <= 17) {
                        int i51 = iArr[i47 + 2];
                        int i52 = 1 << (i51 >>> 20);
                        int i53 = 1048575;
                        int i54 = i51 & 1048575;
                        i38 = i47;
                        if (i54 != i42) {
                            if (i42 != 1048575) {
                                unsafe5.putInt(t2, i42, i40);
                                i53 = 1048575;
                            }
                            i42 = i54;
                            i7 = i54 == i53 ? 0 : unsafe5.getInt(t2, i54);
                        } else {
                            i7 = i40;
                            i42 = i42;
                        }
                        switch (i49) {
                            case 0:
                                i3 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 1) {
                                    zzanz.zza(t2, j, zzajr.zza(bArr2, i50));
                                    iZzc = i50 + 8;
                                    i14 = i7 | i52;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 1:
                                i3 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 5) {
                                    zzanz.zza((Object) t2, j, zzajr.zzb(bArr2, i50));
                                    iZzc = i50 + 4;
                                    i14 = i7 | i52;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 2:
                            case 3:
                                i12 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 0) {
                                    int iZzd2 = zzajr.zzd(bArr2, i50, zzajuVar7);
                                    unsafe5.putLong(t, j, zzajuVar7.zzb);
                                    i13 = i7 | i52;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    iZza5 = iZzd2;
                                    i3 = i12;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11 == true ? 1 : 0;
                                    i40 = i13;
                                } else {
                                    i3 = i12;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 4:
                            case 11:
                                i12 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 0) {
                                    iZzc = zzajr.zzc(bArr2, i50, zzajuVar7);
                                    unsafe5.putInt(t2, j, zzajuVar7.zza);
                                    i14 = i7 | i52;
                                    i3 = i12;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i12;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 5:
                            case 14:
                                i12 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 1) {
                                    unsafe5.putLong(t, j, zzajr.zzd(bArr2, i50));
                                    iZzc = i50 + 8;
                                    i14 = i7 | i52;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i3 = i12;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i12;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 6:
                            case 13:
                                i12 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 5) {
                                    unsafe5.putInt(t2, j, zzajr.zzc(bArr2, i50));
                                    iZzc = i50 + 4;
                                    i14 = i7 | i52;
                                    i3 = i12;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i12;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 7:
                                i12 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 0) {
                                    iZzc = zzajr.zzd(bArr2, i50, zzajuVar7);
                                    zzanz.zzc(t2, j, zzajuVar7.zzb != 0);
                                    i14 = i7 | i52;
                                    i3 = i12;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i12;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 8:
                                i12 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 2) {
                                    if (zzg(i48)) {
                                        iZzc = zzajr.zzb(bArr2, i50, zzajuVar7);
                                    } else {
                                        iZzc = zzajr.zzc(bArr2, i50, zzajuVar7);
                                        int i55 = zzajuVar7.zza;
                                        if (i55 < 0) {
                                            throw zzall.zzf();
                                        }
                                        if (i55 == 0) {
                                            zzajuVar7.zzc = "";
                                        } else {
                                            zzajuVar7.zzc = new String(bArr2, iZzc, i55, zzalh.zza);
                                            iZzc += i55;
                                        }
                                    }
                                    unsafe5.putObject(t2, j, zzajuVar7.zzc);
                                    i14 = i7 | i52;
                                    i3 = i12;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i12;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 9:
                                i3 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i15 = z ? 1 : 0;
                                i50 = i50;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 2) {
                                    Object objZza = zzamqVar2.zza((Object) t2, i38);
                                    zzanb zzanbVarZze = zzamqVar2.zze(i38);
                                    i11 = i15 == true ? 1 : 0;
                                    iZzc = zzajr.zza(objZza, zzanbVarZze, bArr, i50, i2, zzajuVar);
                                    zzamqVar2.zza(t2, i38, objZza);
                                    i14 = i7 | i52;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i3 = i3;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i11 = i15;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 10:
                                i3 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i15 = z ? 1 : 0;
                                i50 = i50;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 2) {
                                    iZzc = zzajr.zza(bArr2, i50, zzajuVar7);
                                    unsafe5.putObject(t2, j, zzajuVar7.zzc);
                                    i14 = i7 | i52;
                                    i39 = i15 == true ? 1 : 0;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i11 = i15;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 12:
                                i37 = i2;
                                i3 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 0) {
                                    int iZzc4 = zzajr.zzc(bArr2, i50, zzajuVar7);
                                    int i56 = zzajuVar7.zza;
                                    zzalj zzaljVarZzd = zzamqVar2.zzd(i38);
                                    if ((i48 & Integer.MIN_VALUE) != 0 && zzaljVarZzd != null && !zzaljVarZzd.zza(i56)) {
                                        zzc(t).zza(i11 == true ? 1 : 0, Long.valueOf(i56));
                                        i39 = i11 == true ? 1 : 0;
                                        i40 = i7;
                                    } else {
                                        unsafe5.putInt(t2, j, i56);
                                        i39 = i11 == true ? 1 : 0;
                                        i40 = i7 | i52;
                                    }
                                    iZza5 = iZzc4;
                                } else {
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 15:
                                i3 = i3;
                                zzajuVar7 = zzajuVar7;
                                i38 = i38;
                                i50 = i50;
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                if (i46 == 0) {
                                    iZzc = zzajr.zzc(bArr2, i50, zzajuVar7);
                                    unsafe5.putInt(t2, j, zzakh.zza(zzajuVar7.zza));
                                    i14 = i7 | i52;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i41;
                                    i39 = i11;
                                    i42 = i42;
                                    iZza5 = iZzc;
                                    i40 = i14;
                                } else {
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 16:
                                if (i46 == 0) {
                                    int iZzd3 = zzajr.zzd(bArr2, i50, zzajuVar7);
                                    unsafe5.putLong(t, j, zzakh.zza(zzajuVar7.zzb));
                                    i13 = i7 | i52;
                                    unsafe5 = unsafe5;
                                    i37 = i2;
                                    i3 = i3;
                                    i38 = i38;
                                    zzajuVar7 = zzajuVar7;
                                    i41 = i45;
                                    i39 = z ? 1 : 0;
                                    iZza5 = iZzd3;
                                    i40 = i13;
                                } else {
                                    zzajuVar7 = zzajuVar7;
                                    unsafe5 = unsafe5;
                                    i38 = i38;
                                    i41 = i45;
                                    i50 = i50;
                                    i3 = i3;
                                    i11 = z ? 1 : 0;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            case 17:
                                if (i46 == 3) {
                                    Object objZza2 = zzamqVar2.zza((Object) t2, i38);
                                    iZza5 = zzajr.zza(objZza2, zzamqVar2.zze(i38), bArr, i50, i2, (i45 << 3) | 4, zzajuVar);
                                    zzamqVar2.zza(t2, i38, objZza2);
                                    i40 = i7 | i52;
                                    i39 = z ? 1 : 0;
                                    i38 = i38;
                                    i41 = i45;
                                    i42 = i42;
                                    i37 = i2;
                                    i3 = i3;
                                } else {
                                    i11 = z ? 1 : 0;
                                    i41 = i45;
                                    unsafe5 = unsafe5;
                                    i3 = i3;
                                    this = zzamqVar2;
                                    unsafe = unsafe5;
                                    i10 = i50;
                                    zzajuVar2 = zzajuVar7;
                                    i9 = i41;
                                    i6 = i11;
                                    i8 = i38;
                                }
                                break;
                            default:
                                i11 = z ? 1 : 0;
                                i41 = i45;
                                unsafe5 = unsafe5;
                                i3 = i3;
                                this = zzamqVar2;
                                unsafe = unsafe5;
                                i10 = i50;
                                zzajuVar2 = zzajuVar7;
                                i9 = i41;
                                i6 = i11;
                                i8 = i38;
                                break;
                        }
                    } else {
                        i7 = i40;
                        i42 = i42;
                        zzaju zzajuVar8 = zzajuVar7;
                        int i57 = z ? 1 : 0;
                        i9 = i45;
                        Unsafe unsafe6 = unsafe5;
                        int i58 = i2;
                        if (i49 != 27) {
                            Unsafe unsafe7 = unsafe6;
                            if (i49 <= 49) {
                                long j2 = i48;
                                Unsafe unsafe8 = zzb;
                                zzalm zzalmVar2 = (zzalm) unsafe8.getObject(t2, j);
                                if (zzalmVar2.zzc()) {
                                    zzalmVarZza = zzalmVar2;
                                } else {
                                    zzalmVarZza = zzalmVar2.zza(zzalmVar2.size() << 1);
                                    unsafe8.putObject(t2, j, zzalmVarZza);
                                }
                                switch (i49) {
                                    case 18:
                                    case 35:
                                        i3 = i3;
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i27 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i29 = i58;
                                        if (i46 != 2) {
                                            if (i46 == 1) {
                                                zzaks zzaksVar = (zzaks) zzalmVarZza;
                                                zzaksVar.zza(zzajr.zza(bArr2, i27));
                                                iZzc3 = i27 + 8;
                                                while (iZzc3 < i29) {
                                                    int iZzc5 = zzajr.zzc(bArr2, iZzc3, zzajuVar4);
                                                    if (i28 == zzajuVar4.zza) {
                                                        zzaksVar.zza(zzajr.zza(bArr2, iZzc5));
                                                        iZzc3 = iZzc5 + 8;
                                                    }
                                                }
                                            } else {
                                                iZza3 = i27;
                                            }
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                            break;
                                        } else {
                                            zzaks zzaksVar2 = (zzaks) zzalmVarZza;
                                            iZzc3 = zzajr.zzc(bArr2, i27, zzajuVar4);
                                            int i59 = zzajuVar4.zza;
                                            int i60 = iZzc3 + i59;
                                            if (i60 <= bArr2.length) {
                                                zzaksVar2.zzc(zzaksVar2.size() + (i59 / 8));
                                                while (iZzc3 < i60) {
                                                    zzaksVar2.zza(zzajr.zza(bArr2, iZzc3));
                                                    iZzc3 += 8;
                                                }
                                                if (iZzc3 != i60) {
                                                    throw zzall.zzj();
                                                }
                                            } else {
                                                throw zzall.zzj();
                                            }
                                        }
                                        iZza3 = iZzc3;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i3 = i3;
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i27 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i29 = i58;
                                        if (i46 != 2) {
                                            if (i46 == 5) {
                                                zzald zzaldVar = (zzald) zzalmVarZza;
                                                zzaldVar.zza(zzajr.zzb(bArr2, i27));
                                                iZzc3 = i27 + 4;
                                                while (iZzc3 < i29) {
                                                    int iZzc6 = zzajr.zzc(bArr2, iZzc3, zzajuVar4);
                                                    if (i28 == zzajuVar4.zza) {
                                                        zzaldVar.zza(zzajr.zzb(bArr2, iZzc6));
                                                        iZzc3 = iZzc6 + 4;
                                                    }
                                                }
                                            } else {
                                                iZza3 = i27;
                                            }
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                            break;
                                        } else {
                                            zzald zzaldVar2 = (zzald) zzalmVarZza;
                                            iZzc3 = zzajr.zzc(bArr2, i27, zzajuVar4);
                                            int i61 = zzajuVar4.zza;
                                            int i62 = iZzc3 + i61;
                                            if (i62 <= bArr2.length) {
                                                zzaldVar2.zzc(zzaldVar2.size() + (i61 / 4));
                                                while (iZzc3 < i62) {
                                                    zzaldVar2.zza(zzajr.zzb(bArr2, iZzc3));
                                                    iZzc3 += 4;
                                                }
                                                if (iZzc3 != i62) {
                                                    throw zzall.zzj();
                                                }
                                            } else {
                                                throw zzall.zzj();
                                            }
                                        }
                                        iZza3 = iZzc3;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i3 = i3;
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i27 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i29 = i58;
                                        if (i46 != 2) {
                                            if (i46 == 0) {
                                                zzalx zzalxVar = (zzalx) zzalmVarZza;
                                                iZzc3 = zzajr.zzd(bArr2, i27, zzajuVar4);
                                                zzalxVar.zza(zzajuVar4.zzb);
                                                while (iZzc3 < i29) {
                                                    int iZzc7 = zzajr.zzc(bArr2, iZzc3, zzajuVar4);
                                                    if (i28 == zzajuVar4.zza) {
                                                        iZzc3 = zzajr.zzd(bArr2, iZzc7, zzajuVar4);
                                                        zzalxVar.zza(zzajuVar4.zzb);
                                                    }
                                                }
                                            } else {
                                                iZza3 = i27;
                                            }
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else {
                                            zzalx zzalxVar2 = (zzalx) zzalmVarZza;
                                            iZzc3 = zzajr.zzc(bArr2, i27, zzajuVar4);
                                            int i63 = zzajuVar4.zza + iZzc3;
                                            while (iZzc3 < i63) {
                                                iZzc3 = zzajr.zzd(bArr2, iZzc3, zzajuVar4);
                                                zzalxVar2.zza(zzajuVar4.zzb);
                                            }
                                            if (iZzc3 != i63) {
                                                throw zzall.zzj();
                                            }
                                        }
                                        iZza3 = iZzc3;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i30 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i29 = i58;
                                        i31 = i3;
                                        if (i46 != 2) {
                                            if (i46 == 0) {
                                                i27 = i30;
                                                i3 = i31;
                                                unsafe3 = unsafe4;
                                                iZzc3 = zzajr.zza(i28 == true ? 1 : 0, bArr, i27, i2, (zzalm<?>) zzalmVarZza, zzajuVar);
                                                iZza3 = iZzc3;
                                                if (iZza3 == i27) {
                                                    i3 = i3;
                                                    i10 = iZza3;
                                                    this = zzamqVar2;
                                                    i3 = i3;
                                                    unsafe = unsafe3;
                                                    i6 = i28;
                                                    zzajuVar2 = zzajuVar4;
                                                    t2 = t;
                                                    i8 = i38;
                                                } else {
                                                    i3 = i3;
                                                    iZza5 = iZza3;
                                                    i3 = i3;
                                                    unsafe5 = unsafe3;
                                                    i39 = i28;
                                                    i37 = i29;
                                                    zzajuVar7 = zzajuVar4;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    t2 = t;
                                                }
                                            }
                                            i27 = i30;
                                            i3 = i31;
                                            unsafe3 = unsafe4;
                                            iZza3 = i27;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                            break;
                                        } else {
                                            iZza3 = zzajr.zza(bArr2, i30, (zzalm<?>) zzalmVarZza, zzajuVar4);
                                            i27 = i30;
                                            i3 = i31;
                                            unsafe3 = unsafe4;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i30 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i29 = i58;
                                        i31 = i3;
                                        if (i46 != 2) {
                                            if (i46 == 1) {
                                                zzalx zzalxVar3 = (zzalx) zzalmVarZza;
                                                zzalxVar3.zza(zzajr.zzd(bArr2, i30));
                                                i32 = i30 + 8;
                                                while (i32 < i29) {
                                                    int iZzc8 = zzajr.zzc(bArr2, i32, zzajuVar4);
                                                    if (i28 != zzajuVar4.zza) {
                                                        i27 = i30;
                                                        i3 = i31;
                                                        iZza3 = i32;
                                                        unsafe3 = unsafe4;
                                                        if (iZza3 == i27) {
                                                            i3 = i3;
                                                            i10 = iZza3;
                                                            this = zzamqVar2;
                                                            i3 = i3;
                                                            unsafe = unsafe3;
                                                            i6 = i28;
                                                            zzajuVar2 = zzajuVar4;
                                                            t2 = t;
                                                            i8 = i38;
                                                        } else {
                                                            i3 = i3;
                                                            iZza5 = iZza3;
                                                            i3 = i3;
                                                            unsafe5 = unsafe3;
                                                            i39 = i28;
                                                            i37 = i29;
                                                            zzajuVar7 = zzajuVar4;
                                                            i41 = i9;
                                                            i40 = i7;
                                                            i42 = i42;
                                                            t2 = t;
                                                        }
                                                    } else {
                                                        zzalxVar3.zza(zzajr.zzd(bArr2, iZzc8));
                                                        i32 = iZzc8 + 8;
                                                    }
                                                    break;
                                                }
                                                i27 = i30;
                                                i3 = i31;
                                                iZza3 = i32;
                                                unsafe3 = unsafe4;
                                                if (iZza3 == i27) {
                                                    i3 = i3;
                                                    i10 = iZza3;
                                                    this = zzamqVar2;
                                                    i3 = i3;
                                                    unsafe = unsafe3;
                                                    i6 = i28;
                                                    zzajuVar2 = zzajuVar4;
                                                    t2 = t;
                                                    i8 = i38;
                                                } else {
                                                    i3 = i3;
                                                    iZza5 = iZza3;
                                                    i3 = i3;
                                                    unsafe5 = unsafe3;
                                                    i39 = i28;
                                                    i37 = i29;
                                                    zzajuVar7 = zzajuVar4;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    t2 = t;
                                                }
                                            }
                                            i27 = i30;
                                            i3 = i31;
                                            unsafe3 = unsafe4;
                                            iZza3 = i27;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else {
                                            zzalx zzalxVar4 = (zzalx) zzalmVarZza;
                                            iZza3 = zzajr.zzc(bArr2, i30, zzajuVar4);
                                            int i64 = zzajuVar4.zza;
                                            int i65 = iZza3 + i64;
                                            if (i65 <= bArr2.length) {
                                                zzalxVar4.zzc(zzalxVar4.size() + (i64 / 8));
                                                while (iZza3 < i65) {
                                                    zzalxVar4.zza(zzajr.zzd(bArr2, iZza3));
                                                    iZza3 += 8;
                                                }
                                                if (iZza3 != i65) {
                                                    throw zzall.zzj();
                                                }
                                                i27 = i30;
                                                i3 = i31;
                                                unsafe3 = unsafe4;
                                                if (iZza3 == i27) {
                                                    i3 = i3;
                                                    i10 = iZza3;
                                                    this = zzamqVar2;
                                                    i3 = i3;
                                                    unsafe = unsafe3;
                                                    i6 = i28;
                                                    zzajuVar2 = zzajuVar4;
                                                    t2 = t;
                                                    i8 = i38;
                                                } else {
                                                    i3 = i3;
                                                    iZza5 = iZza3;
                                                    i3 = i3;
                                                    unsafe5 = unsafe3;
                                                    i39 = i28;
                                                    i37 = i29;
                                                    zzajuVar7 = zzajuVar4;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    t2 = t;
                                                }
                                            } else {
                                                throw zzall.zzj();
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i30 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i29 = i58;
                                        i31 = i3;
                                        if (i46 != 2) {
                                            if (i46 == 5) {
                                                zzali zzaliVar = (zzali) zzalmVarZza;
                                                zzaliVar.zzc(zzajr.zzc(bArr2, i30));
                                                i32 = i30 + 4;
                                                while (i32 < i29) {
                                                    int iZzc9 = zzajr.zzc(bArr2, i32, zzajuVar4);
                                                    if (i28 != zzajuVar4.zza) {
                                                        i27 = i30;
                                                        i3 = i31;
                                                        iZza3 = i32;
                                                        unsafe3 = unsafe4;
                                                        if (iZza3 == i27) {
                                                            i3 = i3;
                                                            i10 = iZza3;
                                                            this = zzamqVar2;
                                                            i3 = i3;
                                                            unsafe = unsafe3;
                                                            i6 = i28;
                                                            zzajuVar2 = zzajuVar4;
                                                            t2 = t;
                                                            i8 = i38;
                                                        } else {
                                                            i3 = i3;
                                                            iZza5 = iZza3;
                                                            i3 = i3;
                                                            unsafe5 = unsafe3;
                                                            i39 = i28;
                                                            i37 = i29;
                                                            zzajuVar7 = zzajuVar4;
                                                            i41 = i9;
                                                            i40 = i7;
                                                            i42 = i42;
                                                            t2 = t;
                                                        }
                                                    } else {
                                                        zzaliVar.zzc(zzajr.zzc(bArr2, iZzc9));
                                                        i32 = iZzc9 + 4;
                                                    }
                                                    break;
                                                }
                                                i27 = i30;
                                                i3 = i31;
                                                iZza3 = i32;
                                                unsafe3 = unsafe4;
                                                if (iZza3 == i27) {
                                                    i3 = i3;
                                                    i10 = iZza3;
                                                    this = zzamqVar2;
                                                    i3 = i3;
                                                    unsafe = unsafe3;
                                                    i6 = i28;
                                                    zzajuVar2 = zzajuVar4;
                                                    t2 = t;
                                                    i8 = i38;
                                                } else {
                                                    i3 = i3;
                                                    iZza5 = iZza3;
                                                    i3 = i3;
                                                    unsafe5 = unsafe3;
                                                    i39 = i28;
                                                    i37 = i29;
                                                    zzajuVar7 = zzajuVar4;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    t2 = t;
                                                }
                                            }
                                            i27 = i30;
                                            i3 = i31;
                                            unsafe3 = unsafe4;
                                            iZza3 = i27;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else {
                                            zzali zzaliVar2 = (zzali) zzalmVarZza;
                                            iZza3 = zzajr.zzc(bArr2, i30, zzajuVar4);
                                            int i66 = zzajuVar4.zza;
                                            int i67 = iZza3 + i66;
                                            if (i67 <= bArr2.length) {
                                                zzaliVar2.zzd(zzaliVar2.size() + (i66 / 4));
                                                while (iZza3 < i67) {
                                                    zzaliVar2.zzc(zzajr.zzc(bArr2, iZza3));
                                                    iZza3 += 4;
                                                }
                                                if (iZza3 != i67) {
                                                    throw zzall.zzj();
                                                }
                                                i27 = i30;
                                                i3 = i31;
                                                unsafe3 = unsafe4;
                                                if (iZza3 == i27) {
                                                    i3 = i3;
                                                    i10 = iZza3;
                                                    this = zzamqVar2;
                                                    i3 = i3;
                                                    unsafe = unsafe3;
                                                    i6 = i28;
                                                    zzajuVar2 = zzajuVar4;
                                                    t2 = t;
                                                    i8 = i38;
                                                } else {
                                                    i3 = i3;
                                                    iZza5 = iZza3;
                                                    i3 = i3;
                                                    unsafe5 = unsafe3;
                                                    i39 = i28;
                                                    i37 = i29;
                                                    zzajuVar7 = zzajuVar4;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    t2 = t;
                                                }
                                            } else {
                                                throw zzall.zzj();
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i30 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i29 = i58;
                                        i31 = i3;
                                        if (i46 != 2) {
                                            if (i46 == 0) {
                                                zzajt zzajtVar = (zzajt) zzalmVarZza;
                                                iZza3 = zzajr.zzd(bArr2, i30, zzajuVar4);
                                                zzajtVar.zza(zzajuVar4.zzb != 0);
                                                while (iZza3 < i29) {
                                                    int iZzc10 = zzajr.zzc(bArr2, iZza3, zzajuVar4);
                                                    if (i28 == zzajuVar4.zza) {
                                                        iZza3 = zzajr.zzd(bArr2, iZzc10, zzajuVar4);
                                                        zzajtVar.zza(zzajuVar4.zzb != 0);
                                                    }
                                                }
                                            }
                                            i27 = i30;
                                            i3 = i31;
                                            unsafe3 = unsafe4;
                                            iZza3 = i27;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else {
                                            zzajt zzajtVar2 = (zzajt) zzalmVarZza;
                                            iZza3 = zzajr.zzc(bArr2, i30, zzajuVar4);
                                            int i68 = zzajuVar4.zza + iZza3;
                                            while (iZza3 < i68) {
                                                iZza3 = zzajr.zzd(bArr2, iZza3, zzajuVar4);
                                                zzajtVar2.zza(zzajuVar4.zzb != 0);
                                            }
                                            if (iZza3 != i68) {
                                                throw zzall.zzj();
                                            }
                                        }
                                        i27 = i30;
                                        i3 = i31;
                                        unsafe3 = unsafe4;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 26:
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i30 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i29 = i58;
                                        i31 = i3;
                                        if (i46 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                iZza3 = zzajr.zzc(bArr2, i30, zzajuVar4);
                                                int i69 = zzajuVar4.zza;
                                                if (i69 < 0) {
                                                    throw zzall.zzf();
                                                }
                                                if (i69 == 0) {
                                                    zzalmVarZza.add("");
                                                } else {
                                                    zzalmVarZza.add(new String(bArr2, iZza3, i69, zzalh.zza));
                                                    iZza3 += i69;
                                                }
                                                while (iZza3 < i29) {
                                                    int iZzc11 = zzajr.zzc(bArr2, iZza3, zzajuVar4);
                                                    if (i28 == zzajuVar4.zza) {
                                                        iZza3 = zzajr.zzc(bArr2, iZzc11, zzajuVar4);
                                                        int i70 = zzajuVar4.zza;
                                                        if (i70 < 0) {
                                                            throw zzall.zzf();
                                                        }
                                                        if (i70 == 0) {
                                                            zzalmVarZza.add("");
                                                        } else {
                                                            zzalmVarZza.add(new String(bArr2, iZza3, i70, zzalh.zza));
                                                            iZza3 += i70;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZza3 = zzajr.zzc(bArr2, i30, zzajuVar4);
                                                int i71 = zzajuVar4.zza;
                                                if (i71 < 0) {
                                                    throw zzall.zzf();
                                                }
                                                if (i71 == 0) {
                                                    zzalmVarZza.add("");
                                                } else {
                                                    int i72 = iZza3 + i71;
                                                    if (zzaoa.zzc(bArr2, iZza3, i72)) {
                                                        zzalmVarZza.add(new String(bArr2, iZza3, i71, zzalh.zza));
                                                        iZza3 = i72;
                                                    } else {
                                                        throw zzall.zzd();
                                                    }
                                                }
                                                while (iZza3 < i29) {
                                                    int iZzc12 = zzajr.zzc(bArr2, iZza3, zzajuVar4);
                                                    if (i28 == zzajuVar4.zza) {
                                                        iZza3 = zzajr.zzc(bArr2, iZzc12, zzajuVar4);
                                                        int i73 = zzajuVar4.zza;
                                                        if (i73 < 0) {
                                                            throw zzall.zzf();
                                                        }
                                                        if (i73 == 0) {
                                                            zzalmVarZza.add("");
                                                        } else {
                                                            int i74 = iZza3 + i73;
                                                            if (zzaoa.zzc(bArr2, iZza3, i74)) {
                                                                zzalmVarZza.add(new String(bArr2, iZza3, i73, zzalh.zza));
                                                                iZza3 = i74;
                                                            } else {
                                                                throw zzall.zzd();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i27 = i30;
                                            i3 = i31;
                                            unsafe3 = unsafe4;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        }
                                        i27 = i30;
                                        i3 = i31;
                                        unsafe3 = unsafe4;
                                        iZza3 = i27;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 27:
                                        i3 = i3;
                                        i58 = i58;
                                        i33 = i47;
                                        zzajuVar5 = zzajuVar8;
                                        i34 = i50;
                                        i35 = i57 == true ? 1 : 0;
                                        unsafe7 = unsafe7;
                                        if (i46 == 2) {
                                            zzajuVar4 = zzajuVar5;
                                            int iZzb = zzajr.zzb(zzamqVar2.zze(i33), i35 == true ? 1 : 0, bArr, i34, i2, zzalmVarZza, zzajuVar);
                                            i29 = i58;
                                            i38 = i33;
                                            unsafe3 = unsafe7;
                                            i28 = i35 == true ? 1 : 0;
                                            iZza3 = iZzb;
                                            i27 = i34;
                                        } else {
                                            zzajuVar4 = zzajuVar5;
                                            i28 = i35;
                                            i29 = i58;
                                            unsafe3 = unsafe7;
                                            i27 = i34;
                                            i38 = i33;
                                            iZza3 = i27;
                                        }
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 28:
                                        i3 = i3;
                                        i58 = i58;
                                        zzalm zzalmVar3 = zzalmVarZza;
                                        i33 = i47;
                                        zzajuVar5 = zzajuVar8;
                                        i34 = i50;
                                        i35 = i57 == true ? 1 : 0;
                                        unsafe7 = unsafe7;
                                        if (i46 == 2) {
                                            int iZzc13 = zzajr.zzc(bArr2, i34, zzajuVar5);
                                            int i75 = zzajuVar5.zza;
                                            if (i75 >= 0) {
                                                if (i75 > bArr2.length - iZzc13) {
                                                    throw zzall.zzj();
                                                }
                                                if (i75 == 0) {
                                                    zzalmVar = zzalmVar3;
                                                    zzalmVar.add(zzajv.zza);
                                                } else {
                                                    zzalmVar = zzalmVar3;
                                                    zzalmVar.add(zzajv.zza(bArr2, iZzc13, i75));
                                                    iZzc13 += i75;
                                                }
                                                while (iZzc13 < i58) {
                                                    int iZzc14 = zzajr.zzc(bArr2, iZzc13, zzajuVar5);
                                                    if (i35 != zzajuVar5.zza) {
                                                        iZza3 = iZzc13;
                                                        zzajuVar4 = zzajuVar5;
                                                        i28 = i35 == true ? 1 : 0;
                                                        i29 = i58;
                                                        unsafe3 = unsafe7;
                                                        i27 = i34;
                                                        i38 = i33;
                                                        if (iZza3 == i27) {
                                                            i3 = i3;
                                                            i10 = iZza3;
                                                            this = zzamqVar2;
                                                            i3 = i3;
                                                            unsafe = unsafe3;
                                                            i6 = i28;
                                                            zzajuVar2 = zzajuVar4;
                                                            t2 = t;
                                                            i8 = i38;
                                                        } else {
                                                            i3 = i3;
                                                            iZza5 = iZza3;
                                                            i3 = i3;
                                                            unsafe5 = unsafe3;
                                                            i39 = i28;
                                                            i37 = i29;
                                                            zzajuVar7 = zzajuVar4;
                                                            i41 = i9;
                                                            i40 = i7;
                                                            i42 = i42;
                                                            t2 = t;
                                                        }
                                                        break;
                                                    } else {
                                                        iZzc13 = zzajr.zzc(bArr2, iZzc14, zzajuVar5);
                                                        int i76 = zzajuVar5.zza;
                                                        if (i76 >= 0) {
                                                            if (i76 > bArr2.length - iZzc13) {
                                                                throw zzall.zzj();
                                                            }
                                                            if (i76 == 0) {
                                                                zzalmVar.add(zzajv.zza);
                                                            } else {
                                                                zzalmVar.add(zzajv.zza(bArr2, iZzc13, i76));
                                                                iZzc13 += i76;
                                                            }
                                                        } else {
                                                            throw zzall.zzf();
                                                        }
                                                    }
                                                }
                                                iZza3 = iZzc13;
                                                zzajuVar4 = zzajuVar5;
                                                i28 = i35 == true ? 1 : 0;
                                                i29 = i58;
                                                unsafe3 = unsafe7;
                                                i27 = i34;
                                                i38 = i33;
                                                if (iZza3 == i27) {
                                                    i3 = i3;
                                                    i10 = iZza3;
                                                    this = zzamqVar2;
                                                    i3 = i3;
                                                    unsafe = unsafe3;
                                                    i6 = i28;
                                                    zzajuVar2 = zzajuVar4;
                                                    t2 = t;
                                                    i8 = i38;
                                                } else {
                                                    i3 = i3;
                                                    iZza5 = iZza3;
                                                    i3 = i3;
                                                    unsafe5 = unsafe3;
                                                    i39 = i28;
                                                    i37 = i29;
                                                    zzajuVar7 = zzajuVar4;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    t2 = t;
                                                }
                                            } else {
                                                throw zzall.zzf();
                                            }
                                        }
                                        zzajuVar4 = zzajuVar5;
                                        i28 = i35;
                                        i29 = i58;
                                        unsafe3 = unsafe7;
                                        i27 = i34;
                                        i38 = i33;
                                        iZza3 = i27;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i33 = i47;
                                        zzajuVar6 = zzajuVar8;
                                        i34 = i50;
                                        i36 = i57 == true ? 1 : 0;
                                        if (i46 != 2) {
                                            if (i46 == 0) {
                                                iZza4 = zzajr.zza(i36 == true ? 1 : 0, bArr, i34, i2, (zzalm<?>) zzalmVarZza, zzajuVar);
                                            }
                                            zzajuVar4 = zzajuVar6;
                                            i38 = i33;
                                            i27 = i34;
                                            i28 = i36;
                                            unsafe3 = unsafe7;
                                            i29 = i58;
                                            iZza3 = i27;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else {
                                            iZza4 = zzajr.zza(bArr2, i34, (zzalm<?>) zzalmVarZza, zzajuVar6);
                                        }
                                        zzand.zza(t, i9, zzalmVarZza, zzamqVar2.zzd(i33), null, zzamqVar2.zzp);
                                        zzajuVar4 = zzajuVar6;
                                        i28 = i36 == true ? 1 : 0;
                                        iZza3 = iZza4;
                                        i29 = i58;
                                        unsafe3 = unsafe7;
                                        i27 = i34;
                                        i38 = i33;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i33 = i47;
                                        zzajuVar6 = zzajuVar8;
                                        i34 = i50;
                                        i36 = i57 == true ? 1 : 0;
                                        if (i46 != 2) {
                                            if (i46 == 0) {
                                                zzali zzaliVar3 = (zzali) zzalmVarZza;
                                                iZza3 = zzajr.zzc(bArr2, i34, zzajuVar6);
                                                zzaliVar3.zzc(zzakh.zza(zzajuVar6.zza));
                                                while (iZza3 < i58) {
                                                    int iZzc15 = zzajr.zzc(bArr2, iZza3, zzajuVar6);
                                                    if (i36 == zzajuVar6.zza) {
                                                        iZza3 = zzajr.zzc(bArr2, iZzc15, zzajuVar6);
                                                        zzaliVar3.zzc(zzakh.zza(zzajuVar6.zza));
                                                    }
                                                }
                                            }
                                            zzajuVar4 = zzajuVar6;
                                            i38 = i33;
                                            i27 = i34;
                                            i28 = i36;
                                            unsafe3 = unsafe7;
                                            i29 = i58;
                                            iZza3 = i27;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else {
                                            zzali zzaliVar4 = (zzali) zzalmVarZza;
                                            iZza3 = zzajr.zzc(bArr2, i34, zzajuVar6);
                                            int i77 = zzajuVar6.zza + iZza3;
                                            while (iZza3 < i77) {
                                                iZza3 = zzajr.zzc(bArr2, iZza3, zzajuVar6);
                                                zzaliVar4.zzc(zzakh.zza(zzajuVar6.zza));
                                            }
                                            if (iZza3 != i77) {
                                                throw zzall.zzj();
                                            }
                                        }
                                        i3 = i3;
                                        zzajuVar4 = zzajuVar6;
                                        i38 = i33;
                                        i27 = i34;
                                        i28 = i36;
                                        unsafe3 = unsafe7;
                                        i29 = i58;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i33 = i47;
                                        zzajuVar6 = zzajuVar8;
                                        i34 = i50;
                                        if (i46 == 2) {
                                            zzalx zzalxVar5 = (zzalx) zzalmVarZza;
                                            iZza3 = zzajr.zzc(bArr2, i34, zzajuVar6);
                                            int i78 = zzajuVar6.zza + iZza3;
                                            while (iZza3 < i78) {
                                                iZza3 = zzajr.zzd(bArr2, iZza3, zzajuVar6);
                                                zzalxVar5.zza(zzakh.zza(zzajuVar6.zzb));
                                            }
                                            if (iZza3 != i78) {
                                                throw zzall.zzj();
                                            }
                                            i3 = i3;
                                            zzajuVar4 = zzajuVar6;
                                            i38 = i33;
                                            i29 = i58;
                                            i27 = i34;
                                            i28 = i57 == true ? 1 : 0;
                                            unsafe3 = unsafe7;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else if (i46 == 0) {
                                            zzalx zzalxVar6 = (zzalx) zzalmVarZza;
                                            iZza3 = zzajr.zzd(bArr2, i34, zzajuVar6);
                                            zzalxVar6.zza(zzakh.zza(zzajuVar6.zzb));
                                            while (true) {
                                                if (iZza3 < i58) {
                                                    int iZzc16 = zzajr.zzc(bArr2, iZza3, zzajuVar6);
                                                    i36 = i57;
                                                    if (i36 == zzajuVar6.zza) {
                                                        iZza3 = zzajr.zzd(bArr2, iZzc16, zzajuVar6);
                                                        zzalxVar6.zza(zzakh.zza(zzajuVar6.zzb));
                                                        i57 = i36 == true ? 1 : 0;
                                                    }
                                                } else {
                                                    i36 = i57;
                                                }
                                            }
                                            i3 = i3;
                                            zzajuVar4 = zzajuVar6;
                                            i38 = i33;
                                            i27 = i34;
                                            i28 = i36;
                                            unsafe3 = unsafe7;
                                            i29 = i58;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        } else {
                                            i3 = i3;
                                            zzajuVar4 = zzajuVar6;
                                            i38 = i33;
                                            i29 = i58;
                                            i27 = i34;
                                            i28 = i57 == true ? 1 : 0;
                                            unsafe3 = unsafe7;
                                            iZza3 = i27;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                        }
                                        break;
                                    case 49:
                                        if (i46 == 3) {
                                            i34 = i50;
                                            i33 = i47;
                                            zzajuVar6 = zzajuVar8;
                                            iZza3 = zzajr.zza((zzanb<?>) zzamqVar2.zze(i47), i57 == true ? 1 : 0, bArr, i34, i2, (zzalm<Object>) zzalmVarZza, zzajuVar);
                                            i3 = i3;
                                            zzajuVar4 = zzajuVar6;
                                            i38 = i33;
                                            i29 = i58;
                                            i27 = i34;
                                            i28 = i57 == true ? 1 : 0;
                                            unsafe3 = unsafe7;
                                            if (iZza3 == i27) {
                                                i3 = i3;
                                                i10 = iZza3;
                                                this = zzamqVar2;
                                                i3 = i3;
                                                unsafe = unsafe3;
                                                i6 = i28;
                                                zzajuVar2 = zzajuVar4;
                                                t2 = t;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = iZza3;
                                                i3 = i3;
                                                unsafe5 = unsafe3;
                                                i39 = i28;
                                                i37 = i29;
                                                zzajuVar7 = zzajuVar4;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                t2 = t;
                                            }
                                            break;
                                        }
                                    default:
                                        i38 = i47;
                                        zzajuVar4 = zzajuVar8;
                                        i27 = i50;
                                        i28 = i57 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i29 = i58;
                                        iZza3 = i27;
                                        if (iZza3 == i27) {
                                            i3 = i3;
                                            i10 = iZza3;
                                            this = zzamqVar2;
                                            i3 = i3;
                                            unsafe = unsafe3;
                                            i6 = i28;
                                            zzajuVar2 = zzajuVar4;
                                            t2 = t;
                                            i8 = i38;
                                        } else {
                                            i3 = i3;
                                            iZza5 = iZza3;
                                            i3 = i3;
                                            unsafe5 = unsafe3;
                                            i39 = i28;
                                            i37 = i29;
                                            zzajuVar7 = zzajuVar4;
                                            i41 = i9;
                                            i40 = i7;
                                            i42 = i42;
                                            t2 = t;
                                        }
                                        break;
                                }
                            } else {
                                Unsafe unsafe9 = unsafe7;
                                i38 = i47;
                                i16 = i50;
                                int i79 = i57 == true ? 1 : 0;
                                if (i49 != 50) {
                                    zzajuVar2 = zzajuVar8;
                                    unsafe = unsafe9;
                                    t2 = t;
                                    Unsafe unsafe10 = zzb;
                                    long j3 = iArr[i38 + 2] & 1048575;
                                    switch (i49) {
                                        case 51:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 1) {
                                                unsafe10.putObject(t2, j, Double.valueOf(zzajr.zza(bArr2, i18)));
                                                i19 = i18 + 8;
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = i19;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 52:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 5) {
                                                unsafe10.putObject(t2, j, Float.valueOf(zzajr.zzb(bArr2, i18)));
                                                i19 = i18 + 4;
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = i19;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 0) {
                                                iZzd = zzajr.zzd(bArr2, i18, zzajuVar2);
                                                unsafe10.putObject(t2, j, Long.valueOf(zzajuVar2.zzb));
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = iZzd;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 0) {
                                                iZzd = zzajr.zzc(bArr2, i18, zzajuVar2);
                                                unsafe10.putObject(t2, j, Integer.valueOf(zzajuVar2.zza));
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = iZzd;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 1) {
                                                unsafe10.putObject(t2, j, Long.valueOf(zzajr.zzd(bArr2, i18)));
                                                i19 = i18 + 8;
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = i19;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 5) {
                                                unsafe10.putObject(t2, j, Integer.valueOf(zzajr.zzc(bArr2, i18)));
                                                i19 = i18 + 4;
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = i19;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 58:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 0) {
                                                iZzd = zzajr.zzd(bArr2, i18, zzajuVar2);
                                                unsafe10.putObject(t2, j, Boolean.valueOf(zzajuVar2.zzb != 0));
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = iZzd;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 59:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i8 = i38;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 2) {
                                                int iZzc17 = zzajr.zzc(bArr2, i18, zzajuVar2);
                                                int i80 = zzajuVar2.zza;
                                                if (i80 == 0) {
                                                    unsafe10.putObject(t2, j, "");
                                                } else {
                                                    if ((i48 & 536870912) != 0 && !zzaoa.zzc(bArr2, iZzc17, iZzc17 + i80)) {
                                                        throw zzall.zzd();
                                                    }
                                                    unsafe10.putObject(t2, j, new String(bArr2, iZzc17, i80, zzalh.zza));
                                                    iZzc17 += i80;
                                                }
                                                unsafe10.putInt(t2, j3, i9);
                                                iZza5 = iZzc17;
                                            } else {
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 60:
                                            this = this;
                                            i20 = i16;
                                            i21 = i38;
                                            i22 = i9;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 2) {
                                                Object objZza3 = this.zza(t2, i22, i21);
                                                int iZza7 = zzajr.zza(objZza3, this.zze(i21), bArr, i20, i2, zzajuVar);
                                                this.zza(t2, i22, i21, objZza3);
                                                iZza5 = iZza7;
                                                i8 = i21;
                                                i18 = i20;
                                                i9 = i22;
                                            } else {
                                                i8 = i21;
                                                i9 = i22;
                                                i18 = i20;
                                                iZza5 = i18;
                                            }
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 61:
                                            this = this;
                                            i20 = i16;
                                            i21 = i38;
                                            i22 = i9;
                                            i6 = i79 == true ? 1 : 0;
                                            if (i46 == 2) {
                                                iZza2 = zzajr.zza(bArr2, i20, zzajuVar2);
                                                unsafe10.putObject(t2, j, zzajuVar2.zzc);
                                                unsafe10.putInt(t2, j3, i22);
                                                iZza5 = iZza2;
                                                i8 = i21;
                                                i9 = i22;
                                                i18 = i20;
                                                if (iZza5 == i18) {
                                                    this = this;
                                                    i3 = i3;
                                                    i10 = iZza5;
                                                } else {
                                                    this = this;
                                                    bArr2 = bArr;
                                                    i37 = i2;
                                                    zzajuVar7 = zzajuVar2;
                                                    i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                    i38 = i8;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    unsafe5 = unsafe;
                                                    zzamqVar2 = this;
                                                    i3 = i3;
                                                }
                                            }
                                            i8 = i21;
                                            i9 = i22;
                                            i18 = i20;
                                            iZza5 = i18;
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 63:
                                            this = this;
                                            i20 = i16;
                                            i21 = i38;
                                            i22 = i9;
                                            if (i46 == 0) {
                                                iZza2 = zzajr.zzc(bArr2, i20, zzajuVar2);
                                                int i81 = zzajuVar2.zza;
                                                zzalj zzaljVarZzd2 = this.zzd(i21);
                                                if (zzaljVarZzd2 != null && !zzaljVarZzd2.zza(i81)) {
                                                    zzanx zzanxVarZzc = zzc(t);
                                                    Long lValueOf = Long.valueOf(i81);
                                                    i6 = i79 == true ? 1 : 0;
                                                    zzanxVarZzc.zza(i6 == true ? 1 : 0, lValueOf);
                                                } else {
                                                    i6 = i79 == true ? 1 : 0;
                                                    unsafe10.putObject(t2, j, Integer.valueOf(i81));
                                                    unsafe10.putInt(t2, j3, i22);
                                                }
                                                iZza5 = iZza2;
                                                i8 = i21;
                                                i9 = i22;
                                                i18 = i20;
                                                if (iZza5 == i18) {
                                                    this = this;
                                                    i3 = i3;
                                                    i10 = iZza5;
                                                } else {
                                                    this = this;
                                                    bArr2 = bArr;
                                                    i37 = i2;
                                                    zzajuVar7 = zzajuVar2;
                                                    i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                    i38 = i8;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    unsafe5 = unsafe;
                                                    zzamqVar2 = this;
                                                    i3 = i3;
                                                }
                                            } else {
                                                i6 = i79 == true ? 1 : 0;
                                                i8 = i21;
                                                i9 = i22;
                                                i18 = i20;
                                                iZza5 = i18;
                                                if (iZza5 == i18) {
                                                    this = this;
                                                    i3 = i3;
                                                    i10 = iZza5;
                                                } else {
                                                    this = this;
                                                    bArr2 = bArr;
                                                    i37 = i2;
                                                    zzajuVar7 = zzajuVar2;
                                                    i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                    i38 = i8;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    unsafe5 = unsafe;
                                                    zzamqVar2 = this;
                                                    i3 = i3;
                                                }
                                            }
                                            break;
                                        case 66:
                                            this = this;
                                            i20 = i16;
                                            i23 = i38;
                                            i22 = i9;
                                            i24 = i79 == true ? 1 : 0;
                                            if (i46 == 0) {
                                                iZzc2 = zzajr.zzc(bArr2, i20, zzajuVar2);
                                                unsafe10.putObject(t2, j, Integer.valueOf(zzakh.zza(zzajuVar2.zza)));
                                                unsafe10.putInt(t2, j3, i22);
                                                iZza5 = iZzc2;
                                                i8 = i23;
                                                i6 = i24;
                                                i9 = i22;
                                                i18 = i20;
                                                if (iZza5 == i18) {
                                                    this = this;
                                                    i3 = i3;
                                                    i10 = iZza5;
                                                } else {
                                                    this = this;
                                                    bArr2 = bArr;
                                                    i37 = i2;
                                                    zzajuVar7 = zzajuVar2;
                                                    i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                    i38 = i8;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    unsafe5 = unsafe;
                                                    zzamqVar2 = this;
                                                    i3 = i3;
                                                }
                                            }
                                            i8 = i23;
                                            i6 = i24;
                                            i9 = i22;
                                            i18 = i20;
                                            iZza5 = i18;
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 67:
                                            this = this;
                                            i20 = i16;
                                            i23 = i38;
                                            i22 = i9;
                                            i24 = i79 == true ? 1 : 0;
                                            if (i46 == 0) {
                                                iZzc2 = zzajr.zzd(bArr2, i20, zzajuVar2);
                                                unsafe10.putObject(t2, j, Long.valueOf(zzakh.zza(zzajuVar2.zzb)));
                                                unsafe10.putInt(t2, j3, i22);
                                                iZza5 = iZzc2;
                                                i8 = i23;
                                                i6 = i24;
                                                i9 = i22;
                                                i18 = i20;
                                                if (iZza5 == i18) {
                                                    this = this;
                                                    i3 = i3;
                                                    i10 = iZza5;
                                                } else {
                                                    this = this;
                                                    bArr2 = bArr;
                                                    i37 = i2;
                                                    zzajuVar7 = zzajuVar2;
                                                    i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                    i38 = i8;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    unsafe5 = unsafe;
                                                    zzamqVar2 = this;
                                                    i3 = i3;
                                                }
                                            }
                                            i8 = i23;
                                            i6 = i24;
                                            i9 = i22;
                                            i18 = i20;
                                            iZza5 = i18;
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                        case 68:
                                            if (i46 == 3) {
                                                this = this;
                                                Object objZza4 = this.zza(t2, i9, i38);
                                                i20 = i16;
                                                iZza5 = zzajr.zza(objZza4, this.zze(i38), bArr, i20, i2, ((i79 == true ? 1 : 0) & (-8)) | 4, zzajuVar);
                                                this.zza(t2, i9, i38, objZza4);
                                                i8 = i38;
                                                i9 = i9;
                                                i6 = i79 == true ? 1 : 0;
                                                i18 = i20;
                                                if (iZza5 == i18) {
                                                    this = this;
                                                    i3 = i3;
                                                    i10 = iZza5;
                                                } else {
                                                    this = this;
                                                    bArr2 = bArr;
                                                    i37 = i2;
                                                    zzajuVar7 = zzajuVar2;
                                                    i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                    i38 = i8;
                                                    i41 = i9;
                                                    i40 = i7;
                                                    i42 = i42;
                                                    unsafe5 = unsafe;
                                                    zzamqVar2 = this;
                                                    i3 = i3;
                                                }
                                                break;
                                            }
                                        default:
                                            this = this;
                                            i18 = i16;
                                            i9 = i9;
                                            i6 = i79 == true ? 1 : 0;
                                            i8 = i38;
                                            iZza5 = i18;
                                            if (iZza5 == i18) {
                                                this = this;
                                                i3 = i3;
                                                i10 = iZza5;
                                            } else {
                                                this = this;
                                                bArr2 = bArr;
                                                i37 = i2;
                                                zzajuVar7 = zzajuVar2;
                                                i39 = i6 == true ? 1 : 0 ? 1 : 0;
                                                i38 = i8;
                                                i41 = i9;
                                                i40 = i7;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                                i3 = i3;
                                            }
                                            break;
                                    }
                                } else if (i46 == 2) {
                                    Unsafe unsafe11 = zzb;
                                    Object objZzf = zzamqVar2.zzf(i38);
                                    zzajuVar3 = zzajuVar8;
                                    t2 = t;
                                    Object object = unsafe11.getObject(t2, j);
                                    if (zzamqVar2.zzr.zzf(object)) {
                                        Object objZzb = zzamqVar2.zzr.zzb(objZzf);
                                        zzamqVar2.zzr.zza(objZzb, object);
                                        unsafe11.putObject(t2, j, objZzb);
                                        object = objZzb;
                                    }
                                    zzamd<?, ?> zzamdVarZza = zzamqVar2.zzr.zza(objZzf);
                                    Map<?, ?> mapZze = zzamqVar2.zzr.zze(object);
                                    int iZzc18 = zzajr.zzc(bArr2, i16, zzajuVar3);
                                    int i82 = zzajuVar3.zza;
                                    if (i82 >= 0 && i82 <= i58 - iZzc18) {
                                        int i83 = iZzc18 + i82;
                                        Object obj3 = zzamdVarZza.zzb;
                                        Object obj4 = zzamdVarZza.zzd;
                                        Object obj5 = obj3;
                                        while (iZzc18 < i83) {
                                            int iZza8 = iZzc18 + 1;
                                            int i84 = bArr2[iZzc18];
                                            if (i84 < 0) {
                                                obj = obj4;
                                                iZza8 = zzajr.zza(i84, bArr2, iZza8, zzajuVar3);
                                                i84 = zzajuVar3.zza;
                                            }
                                            obj = obj4;
                                            Object obj6 = obj;
                                            int i85 = i84 >>> 3;
                                            Object obj7 = obj5;
                                            int i86 = i84 & 7;
                                            if (i85 != 1) {
                                                if (i85 == 2) {
                                                    if (i86 == zzamdVarZza.zzc.zza()) {
                                                        iZzc18 = zza(bArr, iZza8, i2, zzamdVarZza.zzc, zzamdVarZza.zzd.getClass(), zzajuVar);
                                                        obj2 = zzajuVar3.zzc;
                                                        i83 = i83;
                                                        obj5 = obj7;
                                                        i79 = i79 == true ? 1 : 0;
                                                    } else {
                                                        i25 = i83;
                                                        i26 = i79;
                                                        unsafe2 = unsafe9;
                                                    }
                                                } else {
                                                    i25 = i83;
                                                    i26 = i79;
                                                    obj7 = obj7;
                                                    unsafe2 = unsafe9;
                                                    iZzc18 = zzajr.zza(i84, bArr2, iZza8, i58, zzajuVar3);
                                                    i83 = i25;
                                                    obj5 = obj7;
                                                    obj2 = obj6;
                                                    i79 = i26;
                                                    unsafe9 = unsafe2;
                                                }
                                                obj = obj2;
                                            } else {
                                                i25 = i83;
                                                i26 = i79;
                                                unsafe2 = unsafe9;
                                                if (i86 == zzamdVarZza.zza.zza()) {
                                                    iZzc18 = zza(bArr, iZza8, i2, zzamdVarZza.zza, (Class<?>) null, zzajuVar);
                                                    obj5 = zzajuVar3.zzc;
                                                    i83 = i25;
                                                    obj2 = obj6;
                                                }
                                                i79 = i26;
                                                unsafe9 = unsafe2;
                                                obj = obj2;
                                            }
                                            iZzc18 = zzajr.zza(i84, bArr2, iZza8, i58, zzajuVar3);
                                            i83 = i25;
                                            obj5 = obj7;
                                            obj2 = obj6;
                                            i79 = i26;
                                            unsafe9 = unsafe2;
                                            obj = obj2;
                                        }
                                        obj = obj4;
                                        int i87 = i83;
                                        i17 = i79;
                                        unsafe = unsafe9;
                                        Object obj8 = obj5;
                                        if (iZzc18 == i87) {
                                            mapZze.put(obj8, obj);
                                            if (i87 == i16) {
                                                i10 = i87;
                                                zzajuVar2 = zzajuVar3;
                                                i6 = i17;
                                                i8 = i38;
                                            } else {
                                                i3 = i3;
                                                iZza5 = i87;
                                                zzajuVar7 = zzajuVar3;
                                                i37 = i58;
                                                i41 = i9;
                                                i40 = i7;
                                                i39 = i17 == true ? 1 : 0;
                                                i42 = i42;
                                                unsafe5 = unsafe;
                                                zzamqVar2 = this;
                                            }
                                        } else {
                                            throw zzall.zzg();
                                        }
                                    } else {
                                        throw zzall.zzj();
                                    }
                                } else {
                                    i17 = i79 == true ? 1 : 0;
                                    zzajuVar3 = zzajuVar8;
                                    unsafe = unsafe9;
                                    t2 = t;
                                    i10 = i16;
                                    zzajuVar2 = zzajuVar3;
                                    i6 = i17;
                                    i8 = i38;
                                }
                            }
                        } else if (i46 == 2) {
                            zzalm zzalmVarZza2 = (zzalm) unsafe6.getObject(t2, j);
                            if (!zzalmVarZza2.zzc()) {
                                int size = zzalmVarZza2.size();
                                zzalmVarZza2 = zzalmVarZza2.zza(size == 0 ? 10 : size << 1);
                                unsafe6.putObject(t2, j, zzalmVarZza2);
                            }
                            iZza5 = zzajr.zzb(zzamqVar2.zze(i47), i57 == true ? 1 : 0, bArr, i50, i2, zzalmVarZza2, zzajuVar);
                            zzajuVar7 = zzajuVar8;
                            i38 = i47;
                            i37 = i58;
                            unsafe5 = unsafe6;
                            i41 = i9;
                            i39 = i57 == true ? 1 : 0;
                            i40 = i7;
                            i42 = i42;
                            i3 = i3;
                        } else {
                            unsafe = unsafe6;
                            i16 = i50;
                            i38 = i47;
                            zzajuVar3 = zzajuVar8;
                            i17 = i57 == true ? 1 : 0;
                            i10 = i16;
                            zzajuVar2 = zzajuVar3;
                            i6 = i17;
                            i8 = i38;
                        }
                    }
                } else {
                    unsafe = unsafe5;
                    i3 = i3;
                    this = zzamqVar2;
                    i7 = i40;
                    i42 = i42;
                    i8 = 0;
                    zzajuVar2 = zzajuVar7;
                    i9 = i45;
                    i10 = i43;
                }
                if (i6 == i3 && i3 != 0) {
                    iZza5 = i10;
                    i4 = i3;
                    i39 = i6;
                    i40 = i7;
                    i42 = i42;
                    i5 = 1048575;
                    zzamqVar = this;
                } else if (this.zzh && zzajuVar2.zzd != zzaku.zza) {
                    iZza5 = zzajr.zza(i6 == true ? 1 : 0, bArr, i10, i2, t, this.zzg, this.zzp, zzajuVar);
                    bArr2 = bArr;
                    zzajuVar7 = zzajuVar2;
                    i39 = i6 == true ? 1 : 0;
                    i38 = i8;
                    i41 = i9;
                    i40 = i7;
                    i42 = i42;
                    unsafe5 = unsafe;
                    zzamqVar2 = this;
                    i3 = i3;
                    i37 = i2;
                } else {
                    int i88 = i6;
                    int i89 = i3;
                    zzamq<T> zzamqVar3 = this;
                    iZza5 = zzajr.zza(i88 == true ? 1 : 0, bArr, i10, i2, zzc(t), zzajuVar);
                    bArr2 = bArr;
                    i37 = i2;
                    zzajuVar7 = zzajuVar2;
                    i3 = i89;
                    zzamqVar2 = zzamqVar3;
                    i39 = i88 == true ? 1 : 0;
                    i38 = i8;
                    i41 = i9;
                    i40 = i7;
                    i42 = i42;
                    unsafe5 = unsafe;
                }
            } else {
                unsafe = unsafe5;
                i4 = i3;
                zzamqVar = zzamqVar2;
                i5 = 1048575;
            }
        }
        if (i42 != i5) {
            unsafe.putInt(t2, i42, i40);
        }
        zzanx zzanxVar = null;
        for (int i90 = zzamqVar.zzl; i90 < zzamqVar.zzm; i90++) {
            zzanxVar = (zzanx) zza(t, zzamqVar.zzk[i90], zzanxVar, (zzanu<UT, zzanx>) zzamqVar.zzp, t);
        }
        if (zzanxVar != null) {
            zzamqVar.zzp.zzb(t2, zzanxVar);
        }
        if (i4 == 0) {
            if (iZza5 != i2) {
                throw zzall.zzg();
            }
        } else if (iZza5 > i2 || i39 != i4) {
            throw zzall.zzg();
        }
        return iZza5;
    }

    private final int zza(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zza(i, 0);
    }

    private final int zza(int i, int i2) {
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

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:168:0x033f  */
    /* JADX WARN: Code duplicated, block: B:183:0x038c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0399  */
    public static <T> zzamq<T> zza(Class<T> cls, zzamk zzamkVar, zzamu zzamuVar, zzalw zzalwVar, zzanu<?, ?> zzanuVar, zzakw<?> zzakwVar, zzamf zzamfVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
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
        zzamz zzamzVar;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        Field fieldZza;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldZza2;
        int i27;
        Object obj2;
        Field fieldZza3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        if (zzamkVar instanceof zzamz) {
            zzamz zzamzVar2 = (zzamz) zzamkVar;
            String strZzd = zzamzVar2.zzd();
            int length = strZzd.length();
            char c = 55296;
            if (strZzd.charAt(0) >= 55296) {
                int i32 = 1;
                while (true) {
                    i = i32 + 1;
                    if (strZzd.charAt(i32) < 55296) {
                        break;
                    }
                    i32 = i;
                }
            } else {
                i = 1;
            }
            int i33 = i + 1;
            int iCharAt3 = strZzd.charAt(i);
            if (iCharAt3 >= 55296) {
                int i34 = iCharAt3 & nu2.r;
                int i35 = 13;
                while (true) {
                    i31 = i33 + 1;
                    cCharAt13 = strZzd.charAt(i33);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt13 & 8191) << i35;
                    i35 += 13;
                    i33 = i31;
                }
                iCharAt3 = i34 | (cCharAt13 << i35);
                i33 = i31;
            }
            if (iCharAt3 == 0) {
                i6 = 0;
                iCharAt = 0;
                iCharAt2 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
                iArr = zza;
                i2 = 0;
            } else {
                int i36 = i33 + 1;
                int iCharAt4 = strZzd.charAt(i33);
                if (iCharAt4 >= 55296) {
                    int i37 = iCharAt4 & nu2.r;
                    int i38 = 13;
                    while (true) {
                        i14 = i36 + 1;
                        cCharAt8 = strZzd.charAt(i36);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i37 |= (cCharAt8 & 8191) << i38;
                        i38 += 13;
                        i36 = i14;
                    }
                    iCharAt4 = i37 | (cCharAt8 << i38);
                    i36 = i14;
                }
                int i39 = i36 + 1;
                int iCharAt5 = strZzd.charAt(i36);
                if (iCharAt5 >= 55296) {
                    int i40 = iCharAt5 & nu2.r;
                    int i41 = 13;
                    while (true) {
                        i13 = i39 + 1;
                        cCharAt7 = strZzd.charAt(i39);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i40 |= (cCharAt7 & 8191) << i41;
                        i41 += 13;
                        i39 = i13;
                    }
                    iCharAt5 = i40 | (cCharAt7 << i41);
                    i39 = i13;
                }
                int i42 = i39 + 1;
                int iCharAt6 = strZzd.charAt(i39);
                if (iCharAt6 >= 55296) {
                    int i43 = iCharAt6 & nu2.r;
                    int i44 = 13;
                    while (true) {
                        i12 = i42 + 1;
                        cCharAt6 = strZzd.charAt(i42);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i43 |= (cCharAt6 & 8191) << i44;
                        i44 += 13;
                        i42 = i12;
                    }
                    iCharAt6 = i43 | (cCharAt6 << i44);
                    i42 = i12;
                }
                int i45 = i42 + 1;
                int iCharAt7 = strZzd.charAt(i42);
                if (iCharAt7 >= 55296) {
                    int i46 = iCharAt7 & nu2.r;
                    int i47 = 13;
                    while (true) {
                        i11 = i45 + 1;
                        cCharAt5 = strZzd.charAt(i45);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i46 |= (cCharAt5 & 8191) << i47;
                        i47 += 13;
                        i45 = i11;
                    }
                    iCharAt7 = i46 | (cCharAt5 << i47);
                    i45 = i11;
                }
                int i48 = i45 + 1;
                iCharAt = strZzd.charAt(i45);
                if (iCharAt >= 55296) {
                    int i49 = iCharAt & nu2.r;
                    int i50 = 13;
                    while (true) {
                        i10 = i48 + 1;
                        cCharAt4 = strZzd.charAt(i48);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i49 |= (cCharAt4 & 8191) << i50;
                        i50 += 13;
                        i48 = i10;
                    }
                    iCharAt = i49 | (cCharAt4 << i50);
                    i48 = i10;
                }
                int i51 = i48 + 1;
                iCharAt2 = strZzd.charAt(i48);
                if (iCharAt2 >= 55296) {
                    int i52 = iCharAt2 & nu2.r;
                    int i53 = 13;
                    while (true) {
                        i9 = i51 + 1;
                        cCharAt3 = strZzd.charAt(i51);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i52 |= (cCharAt3 & 8191) << i53;
                        i53 += 13;
                        i51 = i9;
                    }
                    iCharAt2 = i52 | (cCharAt3 << i53);
                    i51 = i9;
                }
                int i54 = i51 + 1;
                int iCharAt8 = strZzd.charAt(i51);
                if (iCharAt8 >= 55296) {
                    int i55 = iCharAt8 & nu2.r;
                    int i56 = 13;
                    while (true) {
                        i8 = i54 + 1;
                        cCharAt2 = strZzd.charAt(i54);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i55 |= (cCharAt2 & 8191) << i56;
                        i56 += 13;
                        i54 = i8;
                    }
                    iCharAt8 = i55 | (cCharAt2 << i56);
                    i54 = i8;
                }
                int i57 = i54 + 1;
                int iCharAt9 = strZzd.charAt(i54);
                if (iCharAt9 >= 55296) {
                    int i58 = iCharAt9 & nu2.r;
                    int i59 = 13;
                    while (true) {
                        i7 = i57 + 1;
                        cCharAt = strZzd.charAt(i57);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i58 |= (cCharAt & 8191) << i59;
                        i59 += 13;
                        i57 = i7;
                    }
                    iCharAt9 = i58 | (cCharAt << i59);
                    i57 = i7;
                }
                int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
                int i60 = (iCharAt4 << 1) + iCharAt5;
                i2 = iCharAt4;
                i3 = iCharAt9;
                i33 = i57;
                i4 = iCharAt7;
                i5 = iCharAt6;
                i6 = i60;
                iArr = iArr2;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zzamzVar2.zze();
            Class<?> cls2 = zzamzVar2.zza().getClass();
            int[] iArr3 = new int[iCharAt * 3];
            Object[] objArr = new Object[iCharAt << 1];
            int i61 = i3 + iCharAt2;
            int i62 = i3;
            int i63 = i61;
            int i64 = 0;
            int i65 = 0;
            while (i33 < length) {
                int i66 = i33 + 1;
                int iCharAt10 = strZzd.charAt(i33);
                if (iCharAt10 >= c) {
                    int i67 = iCharAt10 & nu2.r;
                    int i68 = i66;
                    int i69 = 13;
                    while (true) {
                        i30 = i68 + 1;
                        cCharAt12 = strZzd.charAt(i68);
                        if (cCharAt12 < c) {
                            break;
                        }
                        i67 |= (cCharAt12 & 8191) << i69;
                        i69 += 13;
                        i68 = i30;
                    }
                    iCharAt10 = i67 | (cCharAt12 << i69);
                    i15 = i30;
                } else {
                    i15 = i66;
                }
                int i70 = i15 + 1;
                int iCharAt11 = strZzd.charAt(i15);
                if (iCharAt11 >= c) {
                    int i71 = iCharAt11 & nu2.r;
                    int i72 = i70;
                    int i73 = 13;
                    while (true) {
                        i29 = i72 + 1;
                        cCharAt11 = strZzd.charAt(i72);
                        i16 = length;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i71 |= (cCharAt11 & 8191) << i73;
                        i73 += 13;
                        i72 = i29;
                        length = i16;
                    }
                    iCharAt11 = i71 | (cCharAt11 << i73);
                    i17 = i29;
                } else {
                    i16 = length;
                    i17 = i70;
                }
                int i74 = iCharAt11 & 255;
                int i75 = i4;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i65] = i64;
                    i65++;
                }
                int i76 = i5;
                if (i74 >= 51) {
                    int i77 = i17 + 1;
                    int iCharAt12 = strZzd.charAt(i17);
                    char c2 = 55296;
                    if (iCharAt12 >= 55296) {
                        int i78 = iCharAt12 & nu2.r;
                        int i79 = 13;
                        while (true) {
                            i28 = i77 + 1;
                            cCharAt10 = strZzd.charAt(i77);
                            if (cCharAt10 < c2) {
                                break;
                            }
                            i78 |= (cCharAt10 & 8191) << i79;
                            i79 += 13;
                            i77 = i28;
                            c2 = 55296;
                        }
                        iCharAt12 = i78 | (cCharAt10 << i79);
                        i77 = i28;
                    }
                    int i80 = i74 - 51;
                    int i81 = i77;
                    if (i80 != 9 && i80 != 17) {
                        if (i80 != 12 || (!zzamzVar2.zzb().equals(zzamy.PROTO2) && (iCharAt11 & 2048) == 0)) {
                            i24 = 1;
                        } else {
                            i24 = 1;
                            i25 = i6 + 1;
                            objArr[((i64 / 3) << 1) + 1] = objArrZze[i6];
                        }
                        i26 = iCharAt12 << i24;
                        obj = objArrZze[i26];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZze[i26] = fieldZza2;
                        }
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i27 = i26 + 1;
                        obj2 = objArrZze[i27];
                        int i82 = i6;
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZze[i27] = fieldZza3;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                        strZzd = strZzd;
                        iObjectFieldOffset = iObjectFieldOffset3;
                        i19 = i82;
                        i21 = 0;
                        zzamzVar = zzamzVar2;
                        i18 = iCharAt10;
                        i20 = i81;
                    } else {
                        i24 = 1;
                        i25 = i6 + 1;
                        objArr[((i64 / 3) << 1) + 1] = objArrZze[i6];
                    }
                    i6 = i25;
                    i26 = iCharAt12 << i24;
                    obj = objArrZze[i26];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i26] = fieldZza2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i27 = i26 + 1;
                    obj2 = objArrZze[i27];
                    int i83 = i6;
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i27] = fieldZza3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    strZzd = strZzd;
                    iObjectFieldOffset = iObjectFieldOffset4;
                    i19 = i83;
                    i21 = 0;
                    zzamzVar = zzamzVar2;
                    i18 = iCharAt10;
                    i20 = i81;
                } else {
                    int i84 = i6 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i6]);
                    i18 = iCharAt10;
                    if (i74 == 9 || i74 == 17) {
                        zzamzVar = zzamzVar2;
                        objArr[((i64 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i74 == 27 || i74 == 49) {
                            zzamzVar = zzamzVar2;
                            i23 = i6 + 2;
                            objArr[((i64 / 3) << 1) + 1] = objArrZze[i84];
                        } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                            zzamzVar = zzamzVar2;
                            if (zzamzVar2.zzb() == zzamy.PROTO2 || (iCharAt11 & 2048) != 0) {
                                i23 = i6 + 2;
                                objArr[((i64 / 3) << 1) + 1] = objArrZze[i84];
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                            if ((iCharAt11 & 4096) != 0 || i74 > 17) {
                                iObjectFieldOffset2 = 1048575;
                                i20 = i17;
                                i21 = 0;
                            } else {
                                i20 = i17 + 1;
                                int iCharAt13 = strZzd.charAt(i17);
                                if (iCharAt13 >= 55296) {
                                    int i85 = iCharAt13 & nu2.r;
                                    int i86 = 13;
                                    while (true) {
                                        i22 = i20 + 1;
                                        cCharAt9 = strZzd.charAt(i20);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i85 |= (cCharAt9 & 8191) << i86;
                                        i86 += 13;
                                        i20 = i22;
                                    }
                                    iCharAt13 = i85 | (cCharAt9 << i86);
                                    i20 = i22;
                                }
                                int i87 = (i2 << 1) + (iCharAt13 / 32);
                                Object obj3 = objArrZze[i87];
                                if (obj3 instanceof Field) {
                                    fieldZza = (Field) obj3;
                                } else {
                                    fieldZza = zza(cls2, (String) obj3);
                                    objArrZze[i87] = fieldZza;
                                }
                                i21 = iCharAt13 % 32;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                            }
                            if (i74 >= 18 && i74 <= 49) {
                                iArr[i63] = iObjectFieldOffset;
                                i63++;
                            }
                        } else if (i74 == 50) {
                            int i88 = i62 + 1;
                            iArr[i62] = i64;
                            int i89 = (i64 / 3) << 1;
                            int i90 = i6 + 2;
                            objArr[i89] = objArrZze[i84];
                            if ((iCharAt11 & 2048) != 0) {
                                i84 = i6 + 3;
                                objArr[i89 + 1] = objArrZze[i90];
                                zzamzVar = zzamzVar2;
                                i62 = i88;
                            } else {
                                i62 = i88;
                                zzamzVar = zzamzVar2;
                                i19 = i90;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                            if ((iCharAt11 & 4096) != 0) {
                                iObjectFieldOffset2 = 1048575;
                                i20 = i17;
                                i21 = 0;
                            } else {
                                iObjectFieldOffset2 = 1048575;
                                i20 = i17;
                                i21 = 0;
                            }
                            if (i74 >= 18) {
                                iArr[i63] = iObjectFieldOffset;
                                i63++;
                            }
                        } else {
                            zzamzVar = zzamzVar2;
                        }
                        i19 = i23;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        }
                        if (i74 >= 18) {
                            iArr[i63] = iObjectFieldOffset;
                            i63++;
                        }
                    }
                    i19 = i84;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i17;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i17;
                        i21 = 0;
                    }
                    if (i74 >= 18) {
                        iArr[i63] = iObjectFieldOffset;
                        i63++;
                    }
                }
                int i91 = i64 + 1;
                iArr3[i64] = i18;
                int i92 = i64 + 2;
                Class<?> cls3 = cls2;
                int i93 = i20;
                iArr3[i91] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | iObjectFieldOffset;
                i64 += 3;
                iArr3[i92] = (i21 << 20) | iObjectFieldOffset2;
                strZzd = strZzd;
                i4 = i75;
                i6 = i19;
                zzamzVar2 = zzamzVar;
                length = i16;
                i5 = i76;
                cls2 = cls3;
                i33 = i93;
                c = 55296;
            }
            return new zzamq<>(iArr3, objArr, i5, i4, zzamzVar2.zza(), false, iArr, i3, i61, zzamuVar, zzalwVar, zzanuVar, zzakwVar, zzamfVar);
        }
        throw new NoSuchMethodError();
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzanu<UT, UB> zzanuVar, Object obj2) {
        zzalj zzaljVarZzd;
        int i2 = this.zzc[i];
        Object objZze = zzanz.zze(obj, zzc(i) & 1048575);
        return (objZze == null || (zzaljVarZzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzr.zze(objZze), zzaljVarZzd, ub, zzanuVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzalj zzaljVar, UB ub, zzanu<UT, UB> zzanuVar, Object obj) {
        zzamd<?, ?> zzamdVarZza = this.zzr.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzaljVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzanuVar.zzc(obj);
                }
                zzake zzakeVarZzc = zzajv.zzc(zzame.zza(zzamdVarZza, next.getKey(), next.getValue()));
                try {
                    zzame.zza(zzakeVarZzc.zzb(), zzamdVarZza, next.getKey(), next.getValue());
                    zzanuVar.zza(ub, i2, zzakeVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i) {
        zzanb zzanbVarZze = zze(i);
        long jZzc = zzc(i) & 1048575;
        if (!zzc((Object) t, i)) {
            return zzanbVarZze.zza();
        }
        Object object = zzb.getObject(t, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzanbVarZze.zza();
        if (object != null) {
            zzanbVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i, int i2) {
        zzanb zzanbVarZze = zze(i2);
        if (!zzc(t, i, i2)) {
            return zzanbVarZze.zza();
        }
        Object object = zzb.getObject(t, zzc(i2) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzanbVarZze.zza();
        if (object != null) {
            zzanbVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzc = zzc(i);
            long j = 1048575 & iZzc;
            int i2 = this.zzc[i];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza(t, j, zzanz.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zzc((Object) t2, i)) {
                        zzanz.zzc(t, j, zzanz.zzh(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza(t, j, zzanz.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza(t, j, zzanz.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zzc((Object) t2, i)) {
                        zzanz.zza((Object) t, j, zzanz.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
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
                    this.zzo.zza(t, t2, j);
                    break;
                case 50:
                    zzand.zza(this.zzr, t, t2, j);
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
                    if (zzc(t2, i2, i)) {
                        zzanz.zza(t, j, zzanz.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc(t2, i2, i)) {
                        zzanz.zza(t, j, zzanz.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzand.zza(this.zzp, t, t2);
        if (this.zzh) {
            zzand.zza(this.zzq, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0630 A[Catch: all -> 0x00cb, TryCatch #6 {all -> 0x00cb, blocks: (B:49:0x00c5, B:54:0x00d3, B:166:0x062b, B:168:0x0630, B:169:0x0635, B:65:0x00ff, B:67:0x0114, B:68:0x0125, B:69:0x0136, B:70:0x0147, B:71:0x0158, B:73:0x0162, B:76:0x0169, B:77:0x016e, B:78:0x017b, B:79:0x018c, B:80:0x019a, B:81:0x01ac, B:82:0x01b4, B:83:0x01c6, B:84:0x01d8, B:85:0x01ea, B:86:0x01fc, B:87:0x020e, B:88:0x0220, B:89:0x0232, B:90:0x0244, B:92:0x0254, B:96:0x0275, B:93:0x025e, B:95:0x0266, B:97:0x0286, B:98:0x0298, B:99:0x02a6, B:100:0x02b4, B:101:0x02c2), top: B:196:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0641 A[LOOP:2: B:172:0x063d->B:174:0x0641, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x0655  */
    /* JADX WARN: Code duplicated, block: B:183:0x0665 A[LOOP:3: B:181:0x0661->B:183:0x0665, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0679  */
    /* JADX WARN: Code duplicated, block: B:212:0x063b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, zzanc zzancVar, zzaku zzakuVar) throws Throwable {
        zzanu zzanuVar;
        T t2;
        int i;
        zzanu zzanuVar2;
        T t3;
        Object obj;
        zzakw<?> zzakwVar;
        zzaku zzakuVar2;
        Object obj2;
        int i2;
        T t4 = t;
        zzaku zzakuVar3 = zzakuVar;
        zzakuVar.getClass();
        zzf(t);
        zzanu zzanuVar3 = this.zzp;
        zzakw<?> zzakwVar2 = this.zzq;
        Object objZza = null;
        Object obj3 = null;
        while (true) {
            try {
                int iZzc = zzancVar.zzc();
                int iZza = zza(iZzc);
                if (iZza < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i3 = this.zzl; i3 < this.zzm; i3++) {
                            objZza = zza(t, this.zzk[i3], objZza, (zzanu<UT, Object>) zzanuVar3, t);
                        }
                        if (objZza != null) {
                            zzanuVar3.zzb(t4, objZza);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objZza2 = !this.zzh ? null : zzakwVar2.zza(zzakuVar3, this.zzg, iZzc);
                        if (objZza2 != null) {
                            Object objZzb = obj3 == null ? zzakwVar2.zzb(t4) : obj3;
                            zzanuVar2 = zzanuVar3;
                            t3 = t4;
                            try {
                                objZza = zzakwVar2.zza(t, zzancVar, objZza2, zzakuVar, objZzb, objZza, zzanuVar2);
                                obj3 = objZzb;
                            } catch (Throwable th) {
                                th = th;
                                t2 = t3;
                                zzanuVar = zzanuVar2;
                                while (i < this.zzm) {
                                    objZza = zza(t, this.zzk[i], objZza, (zzanu<UT, Object>) zzanuVar, t);
                                }
                                if (objZza != null) {
                                    zzanuVar.zzb(t2, objZza);
                                }
                                throw th;
                            }
                        } else {
                            zzanuVar2 = zzanuVar3;
                            t3 = t4;
                            zzanuVar2.zza(zzancVar);
                            if (objZza == null) {
                                objZza = zzanuVar2.zzc(t3);
                            }
                            if (!zzanuVar2.zza(objZza, zzancVar, 0)) {
                                int i4 = this.zzl;
                                while (i4 < this.zzm) {
                                    zzanu zzanuVar4 = zzanuVar2;
                                    objZza = zza(t, this.zzk[i4], objZza, (zzanu<UT, Object>) zzanuVar4, t);
                                    i4++;
                                    t3 = t3;
                                    zzanuVar2 = zzanuVar4;
                                }
                                T t5 = t3;
                                zzanu zzanuVar5 = zzanuVar2;
                                if (objZza != null) {
                                    zzanuVar5.zzb(t5, objZza);
                                    return;
                                }
                                return;
                            }
                        }
                        t4 = t3;
                        zzanuVar3 = zzanuVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        zzanuVar = zzanuVar3;
                        t2 = t4;
                    }
                } else {
                    zzanuVar = zzanuVar3;
                    t2 = t4;
                    try {
                        int iZzc2 = zzc(iZza);
                        switch ((267386880 & iZzc2) >>> 20) {
                            case 0:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza(t2, iZzc2 & 1048575, zzancVar.zza());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 1:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzb());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 2:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzl());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 3:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzo());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 4:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzg());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 5:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzk());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 6:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzf());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 7:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zzc(t2, iZzc2 & 1048575, zzancVar.zzs());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 8:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zza((Object) t2, iZzc2, zzancVar);
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 9:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzamm zzammVar = (zzamm) zza((Object) t2, iZza);
                                zzancVar.zzb(zzammVar, (zzanb<zzamm>) zze(iZza), zzakuVar2);
                                zza(t2, iZza, zzammVar);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 10:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza(t2, iZzc2 & 1048575, zzancVar.zzp());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 11:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzj());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 12:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                int iZze = zzancVar.zze();
                                zzalj zzaljVarZzd = zzd(iZza);
                                if (zzaljVarZzd != null && !zzaljVarZzd.zza(iZze)) {
                                    objZza = zzand.zza(t2, iZzc, iZze, obj, zzanuVar);
                                    zzanuVar3 = zzanuVar;
                                    zzakwVar2 = zzakwVar;
                                    zzakuVar3 = zzakuVar2;
                                    t4 = t2;
                                }
                                zzanz.zza((Object) t2, iZzc2 & 1048575, iZze);
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 13:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzh());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 14:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzm());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 15:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzi());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 16:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzanz.zza((Object) t2, iZzc2 & 1048575, zzancVar.zzn());
                                zzb((Object) t2, iZza);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 17:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzamm zzammVar2 = (zzamm) zza((Object) t2, iZza);
                                zzancVar.zza(zzammVar2, (zzanb<zzamm>) zze(iZza), zzakuVar2);
                                zza(t2, iZza, zzammVar2);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 18:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzc(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 19:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzg(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 20:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzi(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 21:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzq(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 22:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzh(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 23:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzf(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 24:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zze(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 25:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zza(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 26:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                if (zzg(iZzc2)) {
                                    zzancVar.zzo(this.zzo.zza(t2, iZzc2 & 1048575));
                                } else {
                                    zzancVar.zzn(this.zzo.zza(t2, iZzc2 & 1048575));
                                }
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 27:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzb((List) this.zzo.zza(t2, iZzc2 & 1048575), (zzanb) zze(iZza), zzakuVar2);
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 28:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzb(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 29:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzp(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 30:
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                List<Integer> listZza = this.zzo.zza(t2, iZzc2 & 1048575);
                                zzancVar.zzd(listZza);
                                objZza = zzand.zza(t, iZzc, listZza, zzd(iZza), objZza, zzanuVar);
                                zzanuVar3 = zzanuVar;
                                zzakwVar2 = zzakwVar;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                break;
                            case 31:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzj(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 32:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzk(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 33:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzl(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 34:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzm(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 35:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzc(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 36:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzg(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 37:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzi(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 38:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzq(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 39:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzh(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 40:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzf(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 41:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zze(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 42:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zza(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 43:
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzancVar.zzp(this.zzo.zza(t2, iZzc2 & 1048575));
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 44:
                                List<Integer> listZza2 = this.zzo.zza(t2, iZzc2 & 1048575);
                                zzancVar.zzd(listZza2);
                                obj2 = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                try {
                                    objZza = zzand.zza(t, iZzc, listZza2, zzd(iZza), obj2, zzanuVar);
                                } catch (zzalo unused) {
                                    objZza = obj2;
                                    zzanuVar.zza(zzancVar);
                                    if (objZza == null) {
                                        objZza = zzanuVar.zzc(t2);
                                    }
                                    if (!zzanuVar.zza(objZza, zzancVar, 0)) {
                                        for (i2 = this.zzl; i2 < this.zzm; i2++) {
                                            objZza = zza(t, this.zzk[i2], objZza, (zzanu<UT, Object>) zzanuVar, t);
                                        }
                                        if (objZza != null) {
                                            zzanuVar.zzb(t2, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    objZza = obj2;
                                    for (i = this.zzl; i < this.zzm; i++) {
                                        objZza = zza(t, this.zzk[i], objZza, (zzanu<UT, Object>) zzanuVar, t);
                                    }
                                    if (objZza != null) {
                                        zzanuVar.zzb(t2, objZza);
                                    }
                                    throw th;
                                }
                                zzanuVar3 = zzanuVar;
                                zzakwVar2 = zzakwVar;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                break;
                            case 45:
                                zzancVar.zzj(this.zzo.zza(t2, iZzc2 & 1048575));
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 46:
                                zzancVar.zzk(this.zzo.zza(t2, iZzc2 & 1048575));
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 47:
                                zzancVar.zzl(this.zzo.zza(t2, iZzc2 & 1048575));
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 48:
                                zzancVar.zzm(this.zzo.zza(t2, iZzc2 & 1048575));
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 49:
                                zzancVar.zza((List) this.zzo.zza(t2, iZzc2 & 1048575), (zzanb) zze(iZza), zzakuVar3);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 50:
                                Object objZzf = zzf(iZza);
                                long jZzc = zzc(iZza) & 1048575;
                                Object objZze = zzanz.zze(t2, jZzc);
                                if (objZze == null) {
                                    objZze = this.zzr.zzb(objZzf);
                                    zzanz.zza(t2, jZzc, objZze);
                                } else if (this.zzr.zzf(objZze)) {
                                    Object objZzb2 = this.zzr.zzb(objZzf);
                                    this.zzr.zza(objZzb2, objZze);
                                    zzanz.zza(t2, jZzc, objZzb2);
                                    objZze = objZzb2;
                                }
                                zzancVar.zza(this.zzr.zze(objZze), this.zzr.zza(objZzf), zzakuVar3);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 51:
                                zzanz.zza(t2, iZzc2 & 1048575, Double.valueOf(zzancVar.zza()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 52:
                                zzanz.zza(t2, iZzc2 & 1048575, Float.valueOf(zzancVar.zzb()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 53:
                                zzanz.zza(t2, iZzc2 & 1048575, Long.valueOf(zzancVar.zzl()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 54:
                                zzanz.zza(t2, iZzc2 & 1048575, Long.valueOf(zzancVar.zzo()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 55:
                                zzanz.zza(t2, iZzc2 & 1048575, Integer.valueOf(zzancVar.zzg()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 56:
                                zzanz.zza(t2, iZzc2 & 1048575, Long.valueOf(zzancVar.zzk()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 57:
                                zzanz.zza(t2, iZzc2 & 1048575, Integer.valueOf(zzancVar.zzf()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 58:
                                zzanz.zza(t2, iZzc2 & 1048575, Boolean.valueOf(zzancVar.zzs()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 59:
                                zza((Object) t2, iZzc2, zzancVar);
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 60:
                                zzamm zzammVar3 = (zzamm) zza(t2, iZzc, iZza);
                                zzancVar.zzb(zzammVar3, (zzanb<zzamm>) zze(iZza), zzakuVar3);
                                zza(t2, iZzc, iZza, zzammVar3);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 61:
                                zzanz.zza(t2, iZzc2 & 1048575, zzancVar.zzp());
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 62:
                                zzanz.zza(t2, iZzc2 & 1048575, Integer.valueOf(zzancVar.zzj()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 63:
                                int iZze2 = zzancVar.zze();
                                zzalj zzaljVarZzd2 = zzd(iZza);
                                if (zzaljVarZzd2 != null && !zzaljVarZzd2.zza(iZze2)) {
                                    objZza = zzand.zza(t2, iZzc, iZze2, objZza, zzanuVar);
                                } else {
                                    zzanz.zza(t2, iZzc2 & 1048575, Integer.valueOf(iZze2));
                                    zzb(t2, iZzc, iZza);
                                    obj = objZza;
                                    zzakwVar = zzakwVar2;
                                    zzakuVar2 = zzakuVar3;
                                    zzakwVar2 = zzakwVar;
                                    objZza = obj;
                                    zzakuVar3 = zzakuVar2;
                                }
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 64:
                                zzanz.zza(t2, iZzc2 & 1048575, Integer.valueOf(zzancVar.zzh()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 65:
                                zzanz.zza(t2, iZzc2 & 1048575, Long.valueOf(zzancVar.zzm()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 66:
                                zzanz.zza(t2, iZzc2 & 1048575, Integer.valueOf(zzancVar.zzi()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 67:
                                zzanz.zza(t2, iZzc2 & 1048575, Long.valueOf(zzancVar.zzn()));
                                zzb(t2, iZzc, iZza);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            case 68:
                                zzamm zzammVar4 = (zzamm) zza(t2, iZzc, iZza);
                                zzancVar.zza(zzammVar4, (zzanb<zzamm>) zze(iZza), zzakuVar3);
                                zza(t2, iZzc, iZza, zzammVar4);
                                obj = objZza;
                                zzakwVar = zzakwVar2;
                                zzakuVar2 = zzakuVar3;
                                zzakwVar2 = zzakwVar;
                                objZza = obj;
                                zzakuVar3 = zzakuVar2;
                                t4 = t2;
                                zzanuVar3 = zzanuVar;
                                break;
                            default:
                                if (objZza == null) {
                                    try {
                                        try {
                                            objZza = zzanuVar.zzc(t2);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            while (i < this.zzm) {
                                                objZza = zza(t, this.zzk[i], objZza, (zzanu<UT, Object>) zzanuVar, t);
                                            }
                                            if (objZza != null) {
                                                zzanuVar.zzb(t2, objZza);
                                            }
                                            throw th;
                                        }
                                    } catch (zzalo unused2) {
                                        obj2 = objZza;
                                        zzakwVar = zzakwVar2;
                                        zzakuVar2 = zzakuVar3;
                                        objZza = obj2;
                                        zzanuVar.zza(zzancVar);
                                        if (objZza == null) {
                                            objZza = zzanuVar.zzc(t2);
                                        }
                                        if (!zzanuVar.zza(objZza, zzancVar, 0)) {
                                            while (i2 < this.zzm) {
                                                objZza = zza(t, this.zzk[i2], objZza, (zzanu<UT, Object>) zzanuVar, t);
                                            }
                                            if (objZza != null) {
                                                zzanuVar.zzb(t2, objZza);
                                                return;
                                            }
                                            return;
                                        }
                                        zzanuVar3 = zzanuVar;
                                        zzakwVar2 = zzakwVar;
                                        zzakuVar3 = zzakuVar2;
                                        t4 = t2;
                                        break;
                                    }
                                }
                                try {
                                    if (!zzanuVar.zza(objZza, zzancVar, 0)) {
                                        for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                                            objZza = zza(t, this.zzk[i5], objZza, (zzanu<UT, Object>) zzanuVar, t);
                                        }
                                        if (objZza != null) {
                                            zzanuVar.zzb(t2, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                    t4 = t2;
                                    zzanuVar3 = zzanuVar;
                                } catch (zzalo unused3) {
                                    zzakwVar = zzakwVar2;
                                    zzakuVar2 = zzakuVar3;
                                    zzanuVar.zza(zzancVar);
                                    if (objZza == null) {
                                        objZza = zzanuVar.zzc(t2);
                                    }
                                    if (!zzanuVar.zza(objZza, zzancVar, 0)) {
                                        while (i2 < this.zzm) {
                                            objZza = zza(t, this.zzk[i2], objZza, (zzanu<UT, Object>) zzanuVar, t);
                                        }
                                        if (objZza != null) {
                                            zzanuVar.zzb(t2, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                    zzanuVar3 = zzanuVar;
                                    zzakwVar2 = zzakwVar;
                                    zzakuVar3 = zzakuVar2;
                                    t4 = t2;
                                }
                                break;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        while (i < this.zzm) {
                            objZza = zza(t, this.zzk[i], objZza, (zzanu<UT, Object>) zzanuVar, t);
                        }
                        if (objZza != null) {
                            zzanuVar.zzb(t2, objZza);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                zzanuVar = zzanuVar3;
                t2 = t4;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, byte[] bArr, int i, int i2, zzaju zzajuVar) throws IOException {
        zza(t, bArr, i, i2, 0, zzajuVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((Object) t2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zzanb zzanbVarZze = zze(i);
                if (!zzc((Object) t, i)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzanbVarZze.zza();
                        zzanbVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb((Object) t, i);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzanbVarZze.zza();
                    zzanbVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzanbVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
        }
    }

    private final void zza(Object obj, int i, zzanc zzancVar) throws IOException {
        if (zzg(i)) {
            zzanz.zza(obj, i & 1048575, zzancVar.zzr());
        } else if (this.zzi) {
            zzanz.zza(obj, i & 1048575, zzancVar.zzq());
        } else {
            zzanz.zza(obj, i & 1048575, zzancVar.zzp());
        }
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((Object) t, i);
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb(t, i, i2);
    }

    private final <K, V> void zza(zzaol zzaolVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzaolVar.zza(i, this.zzr.zza(zzf(i2)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zzaol zzaolVar) throws IOException {
        if (obj instanceof String) {
            zzaolVar.zza(i, (String) obj);
        } else {
            zzaolVar.zza(i, (zzajv) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, zzaol zzaolVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        boolean z;
        int i4;
        Unsafe unsafe;
        boolean z2;
        Iterator itZzc;
        Map.Entry<?, ?> entry2;
        zzaol zzaolVar2 = zzaolVar;
        int i5 = 267386880;
        int i6 = 1048575;
        if (zzaolVar.zza() == 2) {
            zza(this.zzp, t, zzaolVar2);
            if (this.zzh) {
                zzakx<T> zzakxVarZza = this.zzq.zza(t);
                if (zzakxVarZza.zza.isEmpty()) {
                    itZzc = null;
                    entry2 = null;
                } else {
                    itZzc = zzakxVarZza.zzc();
                    entry2 = (Map.Entry) itZzc.next();
                }
            } else {
                itZzc = null;
                entry2 = null;
            }
            for (int length = this.zzc.length - 3; length >= 0; length -= 3) {
                int iZzc = zzc(length);
                int i7 = this.zzc[length];
                while (entry2 != null && this.zzq.zza(entry2) > i7) {
                    this.zzq.zza(zzaolVar2, entry2);
                    entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
                }
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zza(i7, zzanz.zza(t, iZzc & 1048575));
                        }
                        break;
                    case 1:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zza(i7, zzanz.zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 2:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzb(i7, zzanz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 3:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zze(i7, zzanz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 4:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzc(i7, zzanz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 5:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zza(i7, zzanz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 6:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzb(i7, zzanz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 7:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zza(i7, zzanz.zzh(t, iZzc & 1048575));
                        }
                        break;
                    case 8:
                        if (zzc((Object) t, length)) {
                            zza(i7, zzanz.zze(t, iZzc & 1048575), zzaolVar2);
                        }
                        break;
                    case 9:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzb(i7, zzanz.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 10:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zza(i7, (zzajv) zzanz.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 11:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzf(i7, zzanz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 12:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zza(i7, zzanz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 13:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzd(i7, zzanz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 14:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzc(i7, zzanz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 15:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zze(i7, zzanz.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 16:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zzd(i7, zzanz.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 17:
                        if (zzc((Object) t, length)) {
                            zzaolVar2.zza(i7, zzanz.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 18:
                        zzand.zzb(this.zzc[length], (List<Double>) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 19:
                        zzand.zzf(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 20:
                        zzand.zzh(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 21:
                        zzand.zzn(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 22:
                        zzand.zzg(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 23:
                        zzand.zze(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 24:
                        zzand.zzd(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 25:
                        zzand.zza(this.zzc[length], (List<Boolean>) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 26:
                        zzand.zzb(this.zzc[length], (List<String>) zzanz.zze(t, iZzc & 1048575), zzaolVar2);
                        break;
                    case 27:
                        zzand.zzb(this.zzc[length], (List<?>) zzanz.zze(t, iZzc & 1048575), zzaolVar2, (zzanb<?>) zze(length));
                        break;
                    case 28:
                        zzand.zza(this.zzc[length], (List<zzajv>) zzanz.zze(t, iZzc & 1048575), zzaolVar2);
                        break;
                    case 29:
                        zzand.zzm(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 30:
                        zzand.zzc(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 31:
                        zzand.zzi(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 32:
                        zzand.zzj(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 33:
                        zzand.zzk(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 34:
                        zzand.zzl(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, false);
                        break;
                    case 35:
                        zzand.zzb(this.zzc[length], (List<Double>) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 36:
                        zzand.zzf(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 37:
                        zzand.zzh(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 38:
                        zzand.zzn(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 39:
                        zzand.zzg(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 40:
                        zzand.zze(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 41:
                        zzand.zzd(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 42:
                        zzand.zza(this.zzc[length], (List<Boolean>) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 43:
                        zzand.zzm(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 44:
                        zzand.zzc(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 45:
                        zzand.zzi(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 46:
                        zzand.zzj(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 47:
                        zzand.zzk(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 48:
                        zzand.zzl(this.zzc[length], (List) zzanz.zze(t, iZzc & 1048575), zzaolVar2, true);
                        break;
                    case 49:
                        zzand.zza(this.zzc[length], (List<?>) zzanz.zze(t, iZzc & 1048575), zzaolVar2, (zzanb<?>) zze(length));
                        break;
                    case 50:
                        zza(zzaolVar2, i7, zzanz.zze(t, iZzc & 1048575), length);
                        break;
                    case 51:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zza(i7, zza(t, iZzc & 1048575));
                        }
                        break;
                    case 52:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zza(i7, zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 53:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzb(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 54:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zze(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 55:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzc(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 56:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zza(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 57:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzb(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 58:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zza(i7, zze(t, iZzc & 1048575));
                        }
                        break;
                    case 59:
                        if (zzc(t, i7, length)) {
                            zza(i7, zzanz.zze(t, iZzc & 1048575), zzaolVar2);
                        }
                        break;
                    case 60:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzb(i7, zzanz.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 61:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zza(i7, (zzajv) zzanz.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 62:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzf(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 63:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zza(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 64:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzd(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 65:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzc(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 66:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zze(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 67:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zzd(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 68:
                        if (zzc(t, i7, length)) {
                            zzaolVar2.zza(i7, zzanz.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzq.zza(zzaolVar2, entry2);
                entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
            }
            return;
        }
        if (this.zzh) {
            zzakx<T> zzakxVarZza2 = this.zzq.zza(t);
            if (zzakxVarZza2.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzd = zzakxVarZza2.zzd();
                entry = (Map.Entry) itZzd.next();
                it = itZzd;
            }
        } else {
            entry = null;
            it = null;
        }
        int length2 = this.zzc.length;
        Unsafe unsafe2 = zzb;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i9 < length2) {
            int iZzc2 = zzc(i9);
            int[] iArr = this.zzc;
            int i11 = iArr[i9];
            int i12 = (iZzc2 & i5) >>> 20;
            if (i12 <= 17) {
                int i13 = iArr[i9 + 2];
                int i14 = i13 & i6;
                if (i14 != i10) {
                    i8 = i14 == i6 ? 0 : unsafe2.getInt(t, i14);
                    i10 = i14;
                } else {
                    it = it;
                }
                i2 = i8;
                i3 = 1 << (i13 >>> 20);
                i = i10;
            } else {
                it = it;
                i = i10;
                i2 = i8;
                i3 = 0;
            }
            while (entry != null && this.zzq.zza(entry) <= i11) {
                this.zzq.zza(zzaolVar2, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzc2 & 1048575;
            switch (i12) {
                case 0:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zza(i11, zzanz.zza(t, j));
                    }
                    break;
                case 1:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zza(i11, zzanz.zzb(t, j));
                    }
                    break;
                case 2:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzb(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 3:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zze(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 4:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzc(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 5:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zza(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 6:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzb(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 7:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zza(i11, zzanz.zzh(t, j));
                    }
                    break;
                case 8:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zza(i11, unsafe.getObject(t, j), zzaolVar2);
                    }
                    break;
                case 9:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzb(i11, unsafe.getObject(t, j), zze(i4));
                    }
                    break;
                case 10:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zza(i11, (zzajv) unsafe.getObject(t, j));
                    }
                    break;
                case 11:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzf(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 12:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zza(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 13:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzd(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 14:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzc(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 15:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zze(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 16:
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    i = i;
                    if (zza(t, i4, i, i2, i3)) {
                        zzaolVar2.zzd(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 17:
                    z = false;
                    entry = entry;
                    i4 = i9;
                    length2 = length2;
                    unsafe = unsafe2;
                    if (zza(t, i9, i, i2, i3)) {
                        zzaolVar2 = zzaolVar;
                        zzaolVar2.zza(i11, unsafe.getObject(t, j), zze(i4));
                    } else {
                        zzaolVar2 = zzaolVar;
                    }
                    i = i;
                    break;
                case 18:
                    z2 = false;
                    zzand.zzb(this.zzc[i9], (List<Double>) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 19:
                    z2 = false;
                    zzand.zzf(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 20:
                    z2 = false;
                    zzand.zzh(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 21:
                    z2 = false;
                    zzand.zzn(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 22:
                    z2 = false;
                    zzand.zzg(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 23:
                    z2 = false;
                    zzand.zze(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 24:
                    z2 = false;
                    zzand.zzd(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 25:
                    z2 = false;
                    zzand.zza(this.zzc[i9], (List<Boolean>) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 26:
                    zzand.zzb(this.zzc[i9], (List<String>) unsafe2.getObject(t, j), zzaolVar2);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 27:
                    zzand.zzb(this.zzc[i9], (List<?>) unsafe2.getObject(t, j), zzaolVar2, (zzanb<?>) zze(i9));
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 28:
                    zzand.zza(this.zzc[i9], (List<zzajv>) unsafe2.getObject(t, j), zzaolVar2);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 29:
                    z2 = false;
                    zzand.zzm(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 30:
                    z2 = false;
                    zzand.zzc(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 31:
                    z2 = false;
                    zzand.zzi(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 32:
                    z2 = false;
                    zzand.zzj(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 33:
                    z2 = false;
                    zzand.zzk(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 34:
                    z2 = false;
                    zzand.zzl(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 35:
                    zzand.zzb(this.zzc[i9], (List<Double>) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 36:
                    zzand.zzf(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 37:
                    zzand.zzh(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 38:
                    zzand.zzn(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 39:
                    zzand.zzg(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 40:
                    zzand.zze(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 41:
                    zzand.zzd(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 42:
                    zzand.zza(this.zzc[i9], (List<Boolean>) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 43:
                    zzand.zzm(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 44:
                    zzand.zzc(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 45:
                    zzand.zzi(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 46:
                    zzand.zzj(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 47:
                    zzand.zzk(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 48:
                    zzand.zzl(this.zzc[i9], (List) unsafe2.getObject(t, j), zzaolVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 49:
                    zzand.zza(this.zzc[i9], (List<?>) unsafe2.getObject(t, j), zzaolVar2, (zzanb<?>) zze(i9));
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 50:
                    zza(zzaolVar2, i11, unsafe2.getObject(t, j), i9);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 51:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zza(i11, zza(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 52:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zza(i11, zzb(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 53:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzb(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 54:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zze(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 55:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzc(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 56:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zza(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 57:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzb(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 58:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zza(i11, zze(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 59:
                    if (zzc(t, i11, i9)) {
                        zza(i11, unsafe2.getObject(t, j), zzaolVar2);
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 60:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzb(i11, unsafe2.getObject(t, j), zze(i9));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 61:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zza(i11, (zzajv) unsafe2.getObject(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 62:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzf(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 63:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zza(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 64:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzd(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 65:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzc(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 66:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zze(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 67:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zzd(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 68:
                    if (zzc(t, i11, i9)) {
                        zzaolVar2.zza(i11, unsafe2.getObject(t, j), zze(i9));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                default:
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
            }
            i9 = i4 + 3;
            i8 = i2;
            unsafe2 = unsafe;
            i6 = 1048575;
            it = it;
            entry = entry;
            length2 = length2;
            i10 = i;
            i5 = 267386880;
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzq.zza(zzaolVar2, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        zza(this.zzp, t, zzaolVar2);
    }

    private static <UT, UB> void zza(zzanu<UT, UB> zzanuVar, T t, zzaol zzaolVar) throws IOException {
        zzanuVar.zzb(zzanuVar.zzd(t), zzaolVar);
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc((Object) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzanb zzanbVar) {
        return zzanbVar.zze(zzanz.zze(obj, i & 1048575));
    }
}
