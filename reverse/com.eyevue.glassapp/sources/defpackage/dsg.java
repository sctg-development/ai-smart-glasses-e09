package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dsg {
    public static final int a = 32;
    public static final int b = 5;
    public static final int c = 31;
    public static final int d = 30;

    @p9f({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeKt$filterTo$1\n*L\n1#1,851:1\n*E\n"})
    public static final class a extends ah8 implements gm6<Object, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@k1b Object obj) {
            return Boolean.valueOf(obj != yrg.d.getEMPTY$runtime_release());
        }
    }

    public static /* synthetic */ int a(Object[] objArr, Object[] objArr2, int i, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            gm6Var = a.a;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < objArr.length) {
            ic2.m2282assert(i4 <= i3);
            if (((Boolean) gm6Var.invoke(objArr[i3])).booleanValue()) {
                objArr2[i + i4] = objArr[i3];
                i4++;
                ic2.m2282assert(i + i4 <= objArr2.length);
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> Object[] addElementAtIndex(Object[] objArr, int i, E e) {
        Object[] objArr2 = new Object[objArr.length + 1];
        q70.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
        q70.copyInto(objArr, objArr2, i + 1, i, objArr.length);
        objArr2[i] = e;
        return objArr2;
    }

    private static final int filterTo(Object[] objArr, Object[] objArr2, int i, gm6<Object, Boolean> gm6Var) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < objArr.length) {
            ic2.m2282assert(i3 <= i2);
            if (gm6Var.invoke(objArr[i2]).booleanValue()) {
                objArr2[i + i3] = objArr[i2];
                i3++;
                ic2.m2282assert(i + i3 <= objArr2.length);
            }
            i2++;
        }
        return i3;
    }

    public static final int indexSegment(int i, int i2) {
        return (i >> i2) & 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] removeCellAtIndex(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 1];
        q70.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
        q70.copyInto(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }
}
