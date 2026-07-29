package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nNestedVectorStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedVectorStack.kt\nandroidx/compose/ui/node/NestedVectorStack\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,61:1\n523#2:62\n*S KotlinDebug\n*F\n+ 1 NestedVectorStack.kt\nandroidx/compose/ui/node/NestedVectorStack\n*L\n44#1:62\n*E\n"})
public final class eua<T> {
    public static final int d = 8;
    public int a;

    @dza
    public int[] b = new int[16];

    @dza
    public pqa<T>[] c = new pqa[16];

    public final boolean isNotEmpty() {
        int i = this.a;
        return i > 0 && this.b[i - 1] >= 0;
    }

    public final T pop() {
        int i = this.a;
        if (i <= 0) {
            throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
        }
        int i2 = i - 1;
        int i3 = this.b[i2];
        pqa<T> pqaVar = this.c[i2];
        t08.checkNotNull(pqaVar);
        if (i3 > 0) {
            int[] iArr = this.b;
            iArr[i2] = iArr[i2] - 1;
        } else if (i3 == 0) {
            this.c[i2] = null;
            this.a--;
        }
        return pqaVar.getContent()[i3];
    }

    public final void push(@dza pqa<T> pqaVar) {
        if (pqaVar.isEmpty()) {
            return;
        }
        int i = this.a;
        int[] iArr = this.b;
        if (i >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.b = iArrCopyOf;
            pqa<T>[] pqaVarArr = this.c;
            Object[] objArrCopyOf = Arrays.copyOf(pqaVarArr, pqaVarArr.length * 2);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.c = (pqa[]) objArrCopyOf;
        }
        this.b[i] = pqaVar.getSize() - 1;
        this.c[i] = pqaVar;
        this.a++;
    }
}
