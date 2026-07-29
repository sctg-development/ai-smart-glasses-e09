package defpackage;

import android.util.SparseIntArray;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class hq0<T> {
    public boolean a;
    public boolean b;
    public SparseIntArray c;

    /* JADX WARN: Multi-variable type inference failed */
    public hq0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void checkMode(boolean z) {
        if (z) {
            throw new IllegalArgumentException("Don't mess two register mode");
        }
    }

    private final void registerItemType(int i, @zj8 int i2) {
        this.c.put(i, i2);
    }

    @dza
    public final hq0<T> addItemType(int i, @zj8 int i2) {
        this.b = true;
        checkMode(this.a);
        registerItemType(i, i2);
        return this;
    }

    @dza
    public final hq0<T> addItemTypeAutoIncrease(@dza @zj8 int... iArr) {
        t08.checkParameterIsNotNull(iArr, "layoutResIds");
        this.a = true;
        checkMode(this.b);
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            registerItemType(i, iArr[i]);
        }
        return this;
    }

    public abstract int getItemType(@dza List<? extends T> list, int i);

    public final int getLayoutId(int i) {
        int i2 = this.c.get(i);
        if (i2 != 0) {
            return i2;
        }
        throw new IllegalArgumentException(("ViewType: " + i + " found layoutResId，please use registerItemType() first!").toString());
    }

    public hq0(@dza SparseIntArray sparseIntArray) {
        t08.checkParameterIsNotNull(sparseIntArray, "layouts");
        this.c = sparseIntArray;
    }

    public /* synthetic */ hq0(SparseIntArray sparseIntArray, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? new SparseIntArray() : sparseIntArray);
    }
}
