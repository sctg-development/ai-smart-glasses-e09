package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface wta extends yta {
    boolean dispatchNestedPreScroll(int i, int i2, @l1b int[] iArr, @l1b int[] iArr2, int i3);

    boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @l1b int[] iArr, int i5);

    boolean hasNestedScrollingParent(int i);

    boolean startNestedScroll(int i, int i2);

    void stopNestedScroll(int i);
}
