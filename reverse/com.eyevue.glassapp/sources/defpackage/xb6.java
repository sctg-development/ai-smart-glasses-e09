package defpackage;

import androidx.compose.ui.focus.FocusTargetNode;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFocusTransactionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTransactionManager.kt\nandroidx/compose/ui/focus/FocusTransactionManager\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,102:1\n1208#2:103\n1187#2,2:104\n1#3:106\n728#4,2:107\n728#4,2:109\n460#4,11:145\n66#5,9:111\n405#6,3:120\n363#6,6:123\n373#6,3:130\n376#6,2:134\n409#6,2:136\n379#6,6:138\n411#6:144\n1810#7:129\n1672#7:133\n*S KotlinDebug\n*F\n+ 1 FocusTransactionManager.kt\nandroidx/compose/ui/focus/FocusTransactionManager\n*L\n31#1:103\n31#1:104,2\n46#1:107,2\n63#1:109,2\n98#1:145,11\n79#1:111,9\n87#1:120,3\n87#1:123,6\n87#1:130,3\n87#1:134,2\n87#1:136,2\n87#1:138,6\n87#1:144\n87#1:129\n87#1:133\n*E\n"})
public final class xb6 {
    public static final int d = 8;

    @dza
    public final cqa<FocusTargetNode, rb6> a = n5e.mutableScatterMapOf();

    @dza
    public final pqa<dm6<u1h>> b = new pqa<>(new dm6[16], 0);
    public boolean c;

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginTransaction() {
        this.c = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTransaction() {
        this.a.clear();
        int i = 0;
        this.c = false;
        pqa<dm6<u1h>> pqaVar = this.b;
        int size = pqaVar.getSize();
        if (size > 0) {
            dm6<u1h>[] content = pqaVar.getContent();
            do {
                content[i].invoke();
                i++;
            } while (i < size);
        }
        this.b.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    public final void commitTransaction() {
        cqa<FocusTargetNode, rb6> cqaVar = this.a;
        Object[] objArr = cqaVar.b;
        long[] jArr = cqaVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ((FocusTargetNode) objArr[(i << 3) + i3]).commitFocusState$ui_release();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.a.clear();
        this.c = false;
        this.b.clear();
    }

    public static /* synthetic */ Object withExistingTransaction$default(xb6 xb6Var, dm6 dm6Var, dm6 dm6Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = null;
        }
        if (dm6Var != null) {
            xb6Var.b.add(dm6Var);
        }
        if (xb6Var.c) {
            return dm6Var2.invoke();
        }
        try {
            xb6Var.beginTransaction();
            return dm6Var2.invoke();
        } finally {
            wp7.finallyStart(1);
            xb6Var.commitTransaction();
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object withNewTransaction$default(xb6 xb6Var, dm6 dm6Var, dm6 dm6Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = null;
        }
        try {
            if (xb6Var.c) {
                xb6Var.cancelTransaction();
            }
            xb6Var.beginTransaction();
            if (dm6Var != null) {
                xb6Var.b.add(dm6Var);
            }
            return dm6Var2.invoke();
        } finally {
            wp7.finallyStart(1);
            xb6Var.commitTransaction();
            wp7.finallyEnd(1);
        }
    }

    @k1b
    public final rb6 getUncommittedFocusState(@dza FocusTargetNode focusTargetNode) {
        return this.a.get(focusTargetNode);
    }

    public final void setUncommittedFocusState(@dza FocusTargetNode focusTargetNode, @k1b rb6 rb6Var) {
        cqa<FocusTargetNode, rb6> cqaVar = this.a;
        if (rb6Var != null) {
            cqaVar.set(focusTargetNode, rb6Var);
        } else {
            op7.throwIllegalStateExceptionForNullCheck("requires a non-null focus state");
            throw new bg8();
        }
    }

    public final <T> T withExistingTransaction(@k1b dm6<u1h> dm6Var, @dza dm6<? extends T> dm6Var2) {
        if (dm6Var != null) {
            this.b.add(dm6Var);
        }
        if (this.c) {
            return dm6Var2.invoke();
        }
        try {
            beginTransaction();
            return dm6Var2.invoke();
        } finally {
            wp7.finallyStart(1);
            commitTransaction();
            wp7.finallyEnd(1);
        }
    }

    public final <T> T withNewTransaction(@k1b dm6<u1h> dm6Var, @dza dm6<? extends T> dm6Var2) {
        try {
            if (this.c) {
                cancelTransaction();
            }
            beginTransaction();
            if (dm6Var != null) {
                this.b.add(dm6Var);
            }
            return dm6Var2.invoke();
        } finally {
            wp7.finallyStart(1);
            commitTransaction();
            wp7.finallyEnd(1);
        }
    }
}
