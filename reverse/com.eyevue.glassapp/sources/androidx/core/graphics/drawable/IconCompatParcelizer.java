package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class IconCompatParcelizer {
    public static IconCompat read(bdh bdhVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = bdhVar.readInt(iconCompat.a, 1);
        iconCompat.c = bdhVar.readByteArray(iconCompat.c, 2);
        iconCompat.d = bdhVar.readParcelable(iconCompat.d, 3);
        iconCompat.e = bdhVar.readInt(iconCompat.e, 4);
        iconCompat.f = bdhVar.readInt(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) bdhVar.readParcelable(iconCompat.g, 6);
        iconCompat.i = bdhVar.readString(iconCompat.i, 7);
        iconCompat.j = bdhVar.readString(iconCompat.j, 8);
        iconCompat.onPostParceling();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, bdh bdhVar) {
        bdhVar.setSerializationFlags(true, true);
        iconCompat.onPreParceling(bdhVar.isStream());
        int i = iconCompat.a;
        if (-1 != i) {
            bdhVar.writeInt(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            bdhVar.writeByteArray(bArr, 2);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            bdhVar.writeParcelable(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            bdhVar.writeInt(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            bdhVar.writeInt(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            bdhVar.writeParcelable(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            bdhVar.writeString(str, 7);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            bdhVar.writeString(str2, 8);
        }
    }
}
