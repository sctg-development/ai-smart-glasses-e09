package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nOnPositionedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnPositionedDispatcher.kt\nandroidx/compose/ui/node/OnPositionedDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n1#1,98:1\n1208#2:99\n1187#2,2:100\n728#3,2:102\n728#3,2:104\n523#3:106\n460#3,11:108\n203#4:107\n*S KotlinDebug\n*F\n+ 1 OnPositionedDispatcher.kt\nandroidx/compose/ui/node/OnPositionedDispatcher\n*L\n26#1:99\n26#1:100,2\n32#1:102,2\n42#1:104,2\n61#1:106\n79#1:108,11\n79#1:107\n*E\n"})
public final class hnb {

    @dza
    public static final a c = new a(null);
    public static final int d = 8;
    public static final int e = 16;

    @dza
    public final pqa<qj8> a = new pqa<>(new qj8[16], 0);

    @k1b
    public qj8[] b;

    public static final class a {

        /* JADX INFO: renamed from: hnb$a$a, reason: collision with other inner class name */
        public static final class C0404a implements Comparator<qj8> {

            @dza
            public static final C0404a a = new C0404a();

            private C0404a() {
            }

            @Override // java.util.Comparator
            public int compare(@dza qj8 qj8Var, @dza qj8 qj8Var2) {
                int iCompare = t08.compare(qj8Var2.getDepth$ui_release(), qj8Var.getDepth$ui_release());
                return iCompare != 0 ? iCompare : t08.compare(qj8Var.hashCode(), qj8Var2.hashCode());
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    private final void dispatchHierarchy(qj8 qj8Var) {
        qj8Var.dispatchOnPositionedCallbacks$ui_release();
        int i = 0;
        qj8Var.setNeedsOnPositionedDispatch$ui_release(false);
        pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            do {
                dispatchHierarchy(content[i]);
                i++;
            } while (i < size);
        }
    }

    public final void dispatch() {
        this.a.sortWith(a.C0404a.a);
        int size = this.a.getSize();
        qj8[] qj8VarArr = this.b;
        if (qj8VarArr == null || qj8VarArr.length < size) {
            qj8VarArr = new qj8[Math.max(16, this.a.getSize())];
        }
        this.b = null;
        for (int i = 0; i < size; i++) {
            qj8VarArr[i] = this.a.getContent()[i];
        }
        this.a.clear();
        while (true) {
            size--;
            if (-1 >= size) {
                this.b = qj8VarArr;
                return;
            }
            qj8 qj8Var = qj8VarArr[size];
            t08.checkNotNull(qj8Var);
            if (qj8Var.getNeedsOnPositionedDispatch$ui_release()) {
                dispatchHierarchy(qj8Var);
            }
        }
    }

    public final boolean isNotEmpty() {
        return this.a.isNotEmpty();
    }

    public final void onNodePositioned(@dza qj8 qj8Var) {
        this.a.add(qj8Var);
        qj8Var.setNeedsOnPositionedDispatch$ui_release(true);
    }

    public final void onRootNodePositioned(@dza qj8 qj8Var) {
        this.a.clear();
        this.a.add(qj8Var);
        qj8Var.setNeedsOnPositionedDispatch$ui_release(true);
    }

    public final void remove(@dza qj8 qj8Var) {
        this.a.remove(qj8Var);
    }
}
