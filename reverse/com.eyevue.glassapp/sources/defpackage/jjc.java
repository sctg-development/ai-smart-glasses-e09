package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class jjc {
    @uy7
    public static final void throwArrayMissingFieldException(@dza int[] iArr, @dza int[] iArr2, @dza hhe hheVar) {
        t08.checkNotNullParameter(iArr, "seenArray");
        t08.checkNotNullParameter(iArr2, "goldenMaskArray");
        t08.checkNotNullParameter(hheVar, "descriptor");
        ArrayList arrayList = new ArrayList();
        int length = iArr2.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr2[i] & (~iArr[i]);
            if (i2 != 0) {
                for (int i3 = 0; i3 < 32; i3++) {
                    if ((i2 & 1) != 0) {
                        arrayList.add(hheVar.getElementName((i * 32) + i3));
                    }
                    i2 >>>= 1;
                }
            }
        }
        throw new tfa(arrayList, hheVar.getSerialName());
    }

    @uy7
    public static final void throwMissingFieldException(int i, int i2, @dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(hheVar.getElementName(i4));
            }
            i3 >>>= 1;
        }
        throw new tfa(arrayList, hheVar.getSerialName());
    }
}
