package com.google.android.gms.common.internal.safeparcel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import defpackage.kya;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(@kya Parcel parcel) {
        return zzb(parcel, 20293);
    }

    public static void finishObjectHeader(@kya Parcel parcel, int i) {
        zzc(parcel, i);
    }

    public static void writeBigDecimal(@kya Parcel parcel, int i, @kya BigDecimal bigDecimal, boolean z) {
        if (bigDecimal == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            zzc(parcel, iZzb);
        }
    }

    public static void writeBigDecimalArray(@kya Parcel parcel, int i, @kya BigDecimal[] bigDecimalArr, boolean z) {
        if (bigDecimalArr == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int length = bigDecimalArr.length;
        parcel.writeInt(length);
        for (int i2 = 0; i2 < length; i2++) {
            parcel.writeByteArray(bigDecimalArr[i2].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i2].scale());
        }
        zzc(parcel, iZzb);
    }

    public static void writeBigInteger(@kya Parcel parcel, int i, @kya BigInteger bigInteger, boolean z) {
        if (bigInteger == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeByteArray(bigInteger.toByteArray());
            zzc(parcel, iZzb);
        }
    }

    public static void writeBigIntegerArray(@kya Parcel parcel, int i, @kya BigInteger[] bigIntegerArr, boolean z) {
        if (bigIntegerArr == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        parcel.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            parcel.writeByteArray(bigInteger.toByteArray());
        }
        zzc(parcel, iZzb);
    }

    public static void writeBoolean(@kya Parcel parcel, int i, boolean z) {
        zza(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static void writeBooleanArray(@kya Parcel parcel, int i, @kya boolean[] zArr, boolean z) {
        if (zArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeBooleanArray(zArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeBooleanList(@kya Parcel parcel, int i, @kya List<Boolean> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(list.get(i2).booleanValue() ? 1 : 0);
        }
        zzc(parcel, iZzb);
    }

    public static void writeBooleanObject(@kya Parcel parcel, int i, @kya Boolean bool, boolean z) {
        if (bool != null) {
            zza(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z) {
            zza(parcel, i, 0);
        }
    }

    public static void writeBundle(@kya Parcel parcel, int i, @kya Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeBundle(bundle);
            zzc(parcel, iZzb);
        }
    }

    public static void writeByte(@kya Parcel parcel, int i, byte b) {
        zza(parcel, i, 4);
        parcel.writeInt(b);
    }

    public static void writeByteArray(@kya Parcel parcel, int i, @kya byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeByteArray(bArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeByteArrayArray(@kya Parcel parcel, int i, @kya byte[][] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        zzc(parcel, iZzb);
    }

    public static void writeByteArraySparseArray(@kya Parcel parcel, int i, @kya SparseArray<byte[]> sparseArray, boolean z) {
        if (sparseArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            parcel.writeByteArray(sparseArray.valueAt(i2));
        }
        zzc(parcel, iZzb);
    }

    public static void writeChar(@kya Parcel parcel, int i, char c) {
        zza(parcel, i, 4);
        parcel.writeInt(c);
    }

    public static void writeCharArray(@kya Parcel parcel, int i, @kya char[] cArr, boolean z) {
        if (cArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeCharArray(cArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeDouble(@kya Parcel parcel, int i, double d) {
        zza(parcel, i, 8);
        parcel.writeDouble(d);
    }

    public static void writeDoubleArray(@kya Parcel parcel, int i, @kya double[] dArr, boolean z) {
        if (dArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeDoubleArray(dArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeDoubleList(@kya Parcel parcel, int i, @kya List<Double> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeDouble(list.get(i2).doubleValue());
        }
        zzc(parcel, iZzb);
    }

    public static void writeDoubleObject(@kya Parcel parcel, int i, @kya Double d, boolean z) {
        if (d != null) {
            zza(parcel, i, 8);
            parcel.writeDouble(d.doubleValue());
        } else if (z) {
            zza(parcel, i, 0);
        }
    }

    public static void writeDoubleSparseArray(@kya Parcel parcel, int i, @kya SparseArray<Double> sparseArray, boolean z) {
        if (sparseArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            parcel.writeDouble(sparseArray.valueAt(i2).doubleValue());
        }
        zzc(parcel, iZzb);
    }

    public static void writeFloat(@kya Parcel parcel, int i, float f) {
        zza(parcel, i, 4);
        parcel.writeFloat(f);
    }

    public static void writeFloatArray(@kya Parcel parcel, int i, @kya float[] fArr, boolean z) {
        if (fArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeFloatArray(fArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeFloatList(@kya Parcel parcel, int i, @kya List<Float> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeFloat(list.get(i2).floatValue());
        }
        zzc(parcel, iZzb);
    }

    public static void writeFloatObject(@kya Parcel parcel, int i, @kya Float f, boolean z) {
        if (f != null) {
            zza(parcel, i, 4);
            parcel.writeFloat(f.floatValue());
        } else if (z) {
            zza(parcel, i, 0);
        }
    }

    public static void writeFloatSparseArray(@kya Parcel parcel, int i, @kya SparseArray<Float> sparseArray, boolean z) {
        if (sparseArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            parcel.writeFloat(sparseArray.valueAt(i2).floatValue());
        }
        zzc(parcel, iZzb);
    }

    public static void writeIBinder(@kya Parcel parcel, int i, @kya IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeStrongBinder(iBinder);
            zzc(parcel, iZzb);
        }
    }

    public static void writeIBinderArray(@kya Parcel parcel, int i, @kya IBinder[] iBinderArr, boolean z) {
        if (iBinderArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeBinderArray(iBinderArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeIBinderList(@kya Parcel parcel, int i, @kya List<IBinder> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeBinderList(list);
            zzc(parcel, iZzb);
        }
    }

    public static void writeIBinderSparseArray(@kya Parcel parcel, int i, @kya SparseArray<IBinder> sparseArray, boolean z) {
        if (sparseArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            parcel.writeStrongBinder(sparseArray.valueAt(i2));
        }
        zzc(parcel, iZzb);
    }

    public static void writeInt(@kya Parcel parcel, int i, int i2) {
        zza(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void writeIntArray(@kya Parcel parcel, int i, @kya int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeIntArray(iArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeIntegerList(@kya Parcel parcel, int i, @kya List<Integer> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(list.get(i2).intValue());
        }
        zzc(parcel, iZzb);
    }

    public static void writeIntegerObject(@kya Parcel parcel, int i, @kya Integer num, boolean z) {
        if (num != null) {
            zza(parcel, i, 4);
            parcel.writeInt(num.intValue());
        } else if (z) {
            zza(parcel, i, 0);
        }
    }

    public static void writeList(@kya Parcel parcel, int i, @kya List list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeList(list);
            zzc(parcel, iZzb);
        }
    }

    public static void writeLong(@kya Parcel parcel, int i, long j) {
        zza(parcel, i, 8);
        parcel.writeLong(j);
    }

    public static void writeLongArray(@kya Parcel parcel, int i, @kya long[] jArr, boolean z) {
        if (jArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeLongArray(jArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeLongList(@kya Parcel parcel, int i, @kya List<Long> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeLong(list.get(i2).longValue());
        }
        zzc(parcel, iZzb);
    }

    public static void writeLongObject(@kya Parcel parcel, int i, @kya Long l, boolean z) {
        if (l != null) {
            zza(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            zza(parcel, i, 0);
        }
    }

    public static void writeParcel(@kya Parcel parcel, int i, @kya Parcel parcel2, boolean z) {
        if (parcel2 == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            zzc(parcel, iZzb);
        }
    }

    public static void writeParcelArray(@kya Parcel parcel, int i, @kya Parcel[] parcelArr, boolean z) {
        if (parcelArr == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        parcel.writeInt(parcelArr.length);
        for (Parcel parcel2 : parcelArr) {
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzc(parcel, iZzb);
    }

    public static void writeParcelList(@kya Parcel parcel, int i, @kya List<Parcel> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcel parcel2 = list.get(i2);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzc(parcel, iZzb);
    }

    public static void writeParcelSparseArray(@kya Parcel parcel, int i, @kya SparseArray<Parcel> sparseArray, boolean z) {
        if (sparseArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            Parcel parcelValueAt = sparseArray.valueAt(i2);
            if (parcelValueAt != null) {
                parcel.writeInt(parcelValueAt.dataSize());
                parcel.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzc(parcel, iZzb);
    }

    public static void writeParcelable(@kya Parcel parcel, int i, @kya Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            zzc(parcel, iZzb);
        }
    }

    public static void writePendingIntent(@kya Parcel parcel, int i, @kya PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            PendingIntent.writePendingIntentOrNullToParcel(pendingIntent, parcel);
            zzc(parcel, iZzb);
        }
    }

    public static void writeShort(@kya Parcel parcel, int i, short s) {
        zza(parcel, i, 4);
        parcel.writeInt(s);
    }

    public static void writeSparseBooleanArray(@kya Parcel parcel, int i, @kya SparseBooleanArray sparseBooleanArray, boolean z) {
        if (sparseBooleanArray == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            zzc(parcel, iZzb);
        }
    }

    public static void writeSparseIntArray(@kya Parcel parcel, int i, @kya SparseIntArray sparseIntArray, boolean z) {
        if (sparseIntArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseIntArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseIntArray.keyAt(i2));
            parcel.writeInt(sparseIntArray.valueAt(i2));
        }
        zzc(parcel, iZzb);
    }

    public static void writeSparseLongArray(@kya Parcel parcel, int i, @kya SparseLongArray sparseLongArray, boolean z) {
        if (sparseLongArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseLongArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseLongArray.keyAt(i2));
            parcel.writeLong(sparseLongArray.valueAt(i2));
        }
        zzc(parcel, iZzb);
    }

    public static void writeString(@kya Parcel parcel, int i, @kya String str, boolean z) {
        if (str == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeString(str);
            zzc(parcel, iZzb);
        }
    }

    public static void writeStringArray(@kya Parcel parcel, int i, @kya String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeStringArray(strArr);
            zzc(parcel, iZzb);
        }
    }

    public static void writeStringList(@kya Parcel parcel, int i, @kya List<String> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
            }
        } else {
            int iZzb = zzb(parcel, i);
            parcel.writeStringList(list);
            zzc(parcel, iZzb);
        }
    }

    public static void writeStringSparseArray(@kya Parcel parcel, int i, @kya SparseArray<String> sparseArray, boolean z) {
        if (sparseArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            parcel.writeString(sparseArray.valueAt(i2));
        }
        zzc(parcel, iZzb);
    }

    public static <T extends Parcelable> void writeTypedArray(@kya Parcel parcel, int i, @kya T[] tArr, int i2, boolean z) {
        if (tArr == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        parcel.writeInt(tArr.length);
        for (T t : tArr) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t, i2);
            }
        }
        zzc(parcel, iZzb);
    }

    public static <T extends Parcelable> void writeTypedList(@kya Parcel parcel, int i, @kya List<T> list, boolean z) {
        if (list == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            T t = list.get(i2);
            if (t == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t, 0);
            }
        }
        zzc(parcel, iZzb);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(@kya Parcel parcel, int i, @kya SparseArray<T> sparseArray, boolean z) {
        if (sparseArray == null) {
            if (z) {
                zza(parcel, i, 0);
                return;
            }
            return;
        }
        int iZzb = zzb(parcel, i);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            T tValueAt = sparseArray.valueAt(i2);
            if (tValueAt == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, tValueAt, 0);
            }
        }
        zzc(parcel, iZzb);
    }

    private static void zza(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    private static int zzb(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void zzc(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    private static void zzd(Parcel parcel, Parcelable parcelable, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
