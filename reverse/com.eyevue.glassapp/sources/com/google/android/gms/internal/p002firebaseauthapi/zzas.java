package com.google.android.gms.internal.p002firebaseauthapi;

import defpackage.czg;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzas<K, V> extends zzal<K, V> {
    private static final zzal<Object, Object> zza = new zzas(null, new Object[0], 0);
    private final transient Object zzb;
    private final transient Object[] zzc;
    private final transient int zzd;

    private zzas(Object obj, Object[] objArr, int i) {
        this.zzb = obj;
        this.zzc = objArr;
        this.zzd = i;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0009 A[EDGE_INSN: B:43:0x0009->B:4:0x0009 BREAK  A[LOOP:0: B:15:0x0037->B:21:0x004d], EDGE_INSN: B:45:0x0009->B:4:0x0009 BREAK  A[LOOP:1: B:25:0x0062->B:31:0x0079], EDGE_INSN: B:47:0x0009->B:4:0x0009 BREAK  A[LOOP:2: B:33:0x0088->B:42:0x00a0]] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal, java.util.Map
    public final V get(Object obj) {
        V v;
        Object obj2 = this.zzb;
        Object[] objArr = this.zzc;
        int i = this.zzd;
        if (obj == null) {
            v = null;
        } else if (i == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            if (obj3.equals(obj)) {
                v = (V) objArr[1];
                Objects.requireNonNull(v);
            } else {
                v = null;
            }
        } else if (obj2 == null) {
            v = null;
        } else if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iZza = zzad.zza(obj.hashCode());
            while (true) {
                int i2 = iZza & length;
                int i3 = bArr[i2] & 255;
                if (i3 == 255) {
                    break;
                }
                if (obj.equals(objArr[i3])) {
                    v = (V) objArr[i3 ^ 1];
                } else {
                    iZza = i2 + 1;
                }
            }
            v = null;
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iZza2 = zzad.zza(obj.hashCode());
            while (true) {
                int i4 = iZza2 & length2;
                int i5 = sArr[i4] & czg.d;
                if (i5 == 65535) {
                    break;
                }
                if (obj.equals(objArr[i5])) {
                    v = (V) objArr[i5 ^ 1];
                } else {
                    iZza2 = i4 + 1;
                }
            }
            v = null;
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iZza3 = zzad.zza(obj.hashCode());
            while (true) {
                int i6 = iZza3 & length3;
                int i7 = iArr[i6];
                if (i7 == -1) {
                    break;
                }
                if (obj.equals(objArr[i7])) {
                    v = (V) objArr[i7 ^ 1];
                } else {
                    iZza3 = i6 + 1;
                }
            }
            v = null;
        }
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final zzag<V> zza() {
        return new zzaw(this.zzc, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final zzaq<Map.Entry<K, V>> zzb() {
        return new zzar(this, this.zzc, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final zzaq<K> zzc() {
        return new zzat(this, new zzaw(this.zzc, 0, this.zzd));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final boolean zzd() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static <K, V> zzas<K, V> zza(int i, Object[] objArr, zzao<K, V> zzaoVar) {
        int iHighestOneBit;
        short[] sArr;
        char c;
        char c2;
        ?? r3;
        ?? r4;
        int i2 = i;
        Object[] objArrCopyOf = objArr;
        if (i2 == 0) {
            return (zzas) zza;
        }
        zzan zzanVar = null;
        ?? r5 = 0;
        zzan zzanVar2 = null;
        zzan zzanVar3 = null;
        int i3 = 1;
        if (i2 == 1) {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArrCopyOf[1];
            Objects.requireNonNull(obj2);
            zzae.zza(obj, obj2);
            return new zzas<>(null, objArrCopyOf, 1);
        }
        zzu.zzb(i2, objArrCopyOf.length >> 1);
        int iMax = Math.max(i2, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
            while (((double) iHighestOneBit) * 0.7d < iMax) {
                iHighestOneBit <<= 1;
            }
        } else {
            iHighestOneBit = 1073741824;
            zzu.zza(iMax < 1073741824, "collection too large");
        }
        if (i2 == 1) {
            Object obj3 = objArrCopyOf[0];
            Objects.requireNonNull(obj3);
            Object obj4 = objArrCopyOf[1];
            Objects.requireNonNull(obj4);
            zzae.zza(obj3, obj4);
            c = 1;
            c2 = 2;
        } else {
            int i4 = iHighestOneBit - 1;
            byte b = -1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i5 = 0;
                int i6 = 0;
                while (i5 < i2) {
                    int i7 = i5 * 2;
                    int i8 = i6 * 2;
                    Object obj5 = objArrCopyOf[i7];
                    Objects.requireNonNull(obj5);
                    Object obj6 = objArrCopyOf[i7 ^ i3];
                    Objects.requireNonNull(obj6);
                    zzae.zza(obj5, obj6);
                    int iZza = zzad.zza(obj5.hashCode());
                    while (true) {
                        int i9 = iZza & i4;
                        int i10 = bArr[i9] & 255;
                        if (i10 == 255) {
                            bArr[i9] = (byte) i8;
                            if (i6 < i5) {
                                objArrCopyOf[i8] = obj5;
                                objArrCopyOf[i8 ^ 1] = obj6;
                            }
                            i6++;
                            break;
                        }
                        if (obj5.equals(objArrCopyOf[i10 == true ? 1 : 0])) {
                            int i11 = ~i10;
                            Object obj7 = objArrCopyOf[i11 == true ? 1 : 0];
                            Objects.requireNonNull(obj7);
                            zzanVar2 = new zzan(obj5, obj6, obj7);
                            objArrCopyOf[i11 == true ? 1 : 0] = obj6;
                            break;
                        }
                        iZza = i9 + 1;
                    }
                    i5++;
                    i3 = 1;
                }
                if (i6 == i2) {
                    r3 = bArr;
                    c2 = 2;
                    r4 = r3;
                } else {
                    r4 = new Object[]{bArr, Integer.valueOf(i6), zzanVar2};
                    c2 = 2;
                }
                c = 1;
                r5 = r4;
            } else {
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i12 = 0;
                    for (int i13 = 0; i13 < i2; i13++) {
                        int i14 = i13 * 2;
                        int i15 = i12 * 2;
                        Object obj8 = objArrCopyOf[i14];
                        Objects.requireNonNull(obj8);
                        Object obj9 = objArrCopyOf[i14 ^ 1];
                        Objects.requireNonNull(obj9);
                        zzae.zza(obj8, obj9);
                        int iZza2 = zzad.zza(obj8.hashCode());
                        while (true) {
                            int i16 = iZza2 & i4;
                            int i17 = sArr[i16] & czg.d;
                            if (i17 == 65535) {
                                sArr[i16] = (short) i15;
                                if (i12 < i13) {
                                    objArrCopyOf[i15] = obj8;
                                    objArrCopyOf[i15 ^ 1] = obj9;
                                }
                                i12++;
                                break;
                            }
                            if (obj8.equals(objArrCopyOf[i17 == true ? 1 : 0])) {
                                int i18 = ~i17;
                                Object obj10 = objArrCopyOf[i18 == true ? 1 : 0];
                                Objects.requireNonNull(obj10);
                                zzanVar3 = new zzan(obj8, obj9, obj10);
                                objArrCopyOf[i18 == true ? 1 : 0] = obj9;
                                break;
                            }
                            iZza2 = i16 + 1;
                        }
                    }
                    if (i12 != i2) {
                        c2 = 2;
                        r4 = new Object[]{sArr, Integer.valueOf(i12), zzanVar3};
                    }
                    c = 1;
                    r5 = r4;
                } else {
                    sArr = new int[iHighestOneBit];
                    Arrays.fill((int[]) sArr, -1);
                    int i19 = 0;
                    int i20 = 0;
                    while (i19 < i2) {
                        int i21 = i19 * 2;
                        int i22 = i20 * 2;
                        Object obj11 = objArrCopyOf[i21];
                        Objects.requireNonNull(obj11);
                        Object obj12 = objArrCopyOf[i21 ^ 1];
                        Objects.requireNonNull(obj12);
                        zzae.zza(obj11, obj12);
                        int iZza3 = zzad.zza(obj11.hashCode());
                        while (true) {
                            int i23 = iZza3 & i4;
                            ?? r15 = sArr[i23];
                            if (r15 == b) {
                                sArr[i23] = i22;
                                if (i20 < i19) {
                                    objArrCopyOf[i22] = obj11;
                                    objArrCopyOf[i22 ^ 1] = obj12;
                                }
                                i20++;
                                break;
                            }
                            if (obj11.equals(objArrCopyOf[r15])) {
                                int i24 = r15 ^ 1;
                                Object obj13 = objArrCopyOf[i24 == true ? 1 : 0];
                                Objects.requireNonNull(obj13);
                                zzanVar = new zzan(obj11, obj12, obj13);
                                objArrCopyOf[i24 == true ? 1 : 0] = obj12;
                                break;
                            }
                            iZza3 = i23 + 1;
                            b = -1;
                        }
                        i19++;
                        b = -1;
                    }
                    if (i20 != i2) {
                        c = 1;
                        c2 = 2;
                        r5 = new Object[]{sArr, Integer.valueOf(i20), zzanVar};
                    }
                }
                r3 = sArr;
                c2 = 2;
                r4 = r3;
                c = 1;
                r5 = r4;
            }
        }
        boolean z = r5 instanceof Object[];
        ?? r6 = r5;
        if (z) {
            Object[] objArr2 = (Object[]) r5;
            zzan zzanVar4 = (zzan) objArr2[c2];
            if (zzaoVar == null) {
                throw zzanVar4.zza();
            }
            zzaoVar.zza = zzanVar4;
            Object obj14 = objArr2[0];
            int iIntValue = ((Integer) objArr2[c]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue << 1);
            r6 = obj14;
            i2 = iIntValue;
        }
        return new zzas<>(r6, objArrCopyOf, i2);
    }
}
