package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class gv7 implements g50<int[]> {
    public static final String a = "IntegerArrayPool";

    @Override // defpackage.g50
    public int getElementSizeInBytes() {
        return 4;
    }

    @Override // defpackage.g50
    public String getTag() {
        return a;
    }

    @Override // defpackage.g50
    public int getArrayLength(int[] iArr) {
        return iArr.length;
    }

    @Override // defpackage.g50
    public int[] newArray(int i) {
        return new int[i];
    }
}
