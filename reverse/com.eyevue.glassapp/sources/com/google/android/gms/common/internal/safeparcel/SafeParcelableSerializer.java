package com.google.android.gms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.internal.common.zzah;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s0c;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class SafeParcelableSerializer {
    private SafeParcelableSerializer() {
    }

    @kya
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromBytes(@kya byte[] bArr, @kya Parcelable.Creator<T> creator) {
        Preconditions.checkNotNull(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        T tCreateFromParcel = creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return tCreateFromParcel;
    }

    @KeepForSdk
    @l1b
    public static <T extends SafeParcelable> T deserializeFromIntentExtra(@kya Intent intent, @kya String str, @kya Parcelable.Creator<T> creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        return (T) deserializeFromBytes(byteArrayExtra, creator);
    }

    @kya
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromString(@kya String str, @kya Parcelable.Creator<T> creator) {
        return (T) deserializeFromBytes(Base64Utils.decodeUrlSafe(str), creator);
    }

    @l1b
    @Deprecated
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundle(@kya Bundle bundle, @kya String str, @kya Parcelable.Creator<T> creator) {
        ArrayList arrayList = (ArrayList) bundle.getSerializable(str);
        if (arrayList == null) {
            return null;
        }
        s0c s0cVar = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            s0cVar.add(deserializeFromBytes((byte[]) arrayList.get(i), creator));
        }
        return s0cVar;
    }

    @KeepForSdk
    @l1b
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundleSafe(@kya Bundle bundle, @kya String str, @kya Parcelable.Creator<T> creator) {
        return deserializeIterableFromBytes(bundle.getByteArray(str), creator);
    }

    @KeepForSdk
    @l1b
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBytes(@l1b byte[] bArr, @kya Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        try {
            ArrayList<T> arrayList = new ArrayList<>();
            parcelObtain.readTypedList(arrayList, creator);
            return arrayList;
        } finally {
            parcelObtain.recycle();
        }
    }

    @KeepForSdk
    @l1b
    @Deprecated
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtra(@kya Intent intent, @kya String str, @kya Parcelable.Creator<T> creator) {
        ArrayList arrayList = (ArrayList) intent.getSerializableExtra(str);
        if (arrayList == null) {
            return null;
        }
        s0c s0cVar = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            s0cVar.add(deserializeFromBytes((byte[]) arrayList.get(i), creator));
        }
        return s0cVar;
    }

    @KeepForSdk
    @l1b
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtraSafe(@kya Intent intent, @kya String str, @kya Parcelable.Creator<T> creator) {
        return deserializeIterableFromBytes(intent.getByteArrayExtra(str), creator);
    }

    @Deprecated
    public static <T extends SafeParcelable> void serializeIterableToBundle(@kya Iterable<T> iterable, @kya Bundle bundle, @kya String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(serializeToBytes(it.next()));
        }
        bundle.putSerializable(str, arrayList);
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeIterableToBundleSafe(@kya Iterable<T> iterable, @kya Bundle bundle, @kya String str) {
        bundle.putByteArray(str, serializeIterableToBytes(iterable));
    }

    @kya
    @KeepForSdk
    public static <T extends SafeParcelable> byte[] serializeIterableToBytes(@kya Iterable<T> iterable) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeTypedList(zzah.zzo(iterable));
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @KeepForSdk
    @Deprecated
    public static <T extends SafeParcelable> void serializeIterableToIntentExtra(@kya Iterable<T> iterable, @kya Intent intent, @kya String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(serializeToBytes(it.next()));
        }
        intent.putExtra(str, arrayList);
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeIterableToIntentExtraSafe(@kya Iterable<T> iterable, @kya Intent intent, @kya String str) {
        intent.putExtra(str, serializeIterableToBytes(iterable));
    }

    @kya
    @KeepForSdk
    public static <T extends SafeParcelable> byte[] serializeToBytes(@kya T t) {
        Parcel parcelObtain = Parcel.obtain();
        t.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeToIntentExtra(@kya T t, @kya Intent intent, @kya String str) {
        intent.putExtra(str, serializeToBytes(t));
    }

    @kya
    @KeepForSdk
    public static <T extends SafeParcelable> String serializeToString(@kya T t) {
        return Base64Utils.encodeUrlSafe(serializeToBytes(t));
    }
}
