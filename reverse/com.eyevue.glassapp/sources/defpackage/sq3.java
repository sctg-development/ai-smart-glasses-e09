package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridPrefetchStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,225:1\n1208#2:226\n1187#2,2:227\n460#3,11:229\n138#3:240\n460#3,11:241\n460#3,11:252\n460#3,11:263\n*S KotlinDebug\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n*L\n139#1:226\n139#1:227,2\n170#1:229,11\n175#1:240\n185#1:241,11\n193#1:252,11\n213#1:263,11\n*E\n"})
@edf
public final class sq3 implements tl8 {
    public final int a;
    public int b;

    @dza
    public final pqa<nn8.b> c;
    public boolean d;

    public sq3() {
        this(0, 1, null);
    }

    @Override // defpackage.tl8
    public void onNestedPrefetch(@dza mta mtaVar, int i) {
        int i2 = this.a;
        for (int i3 = 0; i3 < i2; i3++) {
            mtaVar.schedulePrefetch(i + i3);
        }
    }

    @Override // defpackage.tl8
    public void onScroll(@dza sl8 sl8Var, float f, @dza kl8 kl8Var) {
        int row;
        int index;
        pqa<nn8.b> pqaVar;
        int size;
        pqa<nn8.b> pqaVar2;
        int size2;
        pqa<nn8.b> pqaVar3;
        int size3;
        if (kl8Var.getVisibleItemsInfo().isEmpty()) {
            return;
        }
        int i = 0;
        boolean z = f < 0.0f;
        if (z) {
            cl8 cl8Var = (cl8) d92.last((List) kl8Var.getVisibleItemsInfo());
            row = (kl8Var.getOrientation() == xqb.Vertical ? cl8Var.getRow() : cl8Var.getColumn()) + 1;
            index = ((cl8) d92.last((List) kl8Var.getVisibleItemsInfo())).getIndex() + 1;
        } else {
            cl8 cl8Var2 = (cl8) d92.first((List) kl8Var.getVisibleItemsInfo());
            row = (kl8Var.getOrientation() == xqb.Vertical ? cl8Var2.getRow() : cl8Var2.getColumn()) - 1;
            index = ((cl8) d92.first((List) kl8Var.getVisibleItemsInfo())).getIndex() - 1;
        }
        if (index < 0 || index >= kl8Var.getTotalItemsCount()) {
            return;
        }
        if (row != this.b) {
            if (this.d != z && (size3 = (pqaVar3 = this.c).getSize()) > 0) {
                nn8.b[] content = pqaVar3.getContent();
                int i2 = 0;
                do {
                    content[i2].cancel();
                    i2++;
                } while (i2 < size3);
            }
            this.d = z;
            this.b = row;
            this.c.clear();
            pqa<nn8.b> pqaVar4 = this.c;
            pqaVar4.addAll(pqaVar4.getSize(), (List<? extends nn8.b>) sl8Var.scheduleLinePrefetch(row));
        }
        if (!z) {
            if (kl8Var.getViewportStartOffset() - bm8.offsetOnMainAxis((cl8) d92.first((List) kl8Var.getVisibleItemsInfo()), kl8Var.getOrientation()) >= f || (size = (pqaVar = this.c).getSize()) <= 0) {
                return;
            }
            nn8.b[] content2 = pqaVar.getContent();
            do {
                content2[i].markAsUrgent();
                i++;
            } while (i < size);
            return;
        }
        cl8 cl8Var3 = (cl8) d92.last((List) kl8Var.getVisibleItemsInfo());
        if (((bm8.offsetOnMainAxis(cl8Var3, kl8Var.getOrientation()) + bm8.sizeOnMainAxis(cl8Var3, kl8Var.getOrientation())) + kl8Var.getMainAxisItemSpacing()) - kl8Var.getViewportEndOffset() >= (-f) || (size2 = (pqaVar2 = this.c).getSize()) <= 0) {
            return;
        }
        nn8.b[] content3 = pqaVar2.getContent();
        do {
            content3[i].markAsUrgent();
            i++;
        } while (i < size2);
    }

    @Override // defpackage.tl8
    public void onVisibleItemsUpdated(@dza sl8 sl8Var, @dza kl8 kl8Var) {
        int row;
        if (this.b == -1 || kl8Var.getVisibleItemsInfo().isEmpty()) {
            return;
        }
        if (this.d) {
            cl8 cl8Var = (cl8) d92.last((List) kl8Var.getVisibleItemsInfo());
            row = (kl8Var.getOrientation() == xqb.Vertical ? cl8Var.getRow() : cl8Var.getColumn()) + 1;
        } else {
            cl8 cl8Var2 = (cl8) d92.first((List) kl8Var.getVisibleItemsInfo());
            row = (kl8Var.getOrientation() == xqb.Vertical ? cl8Var2.getRow() : cl8Var2.getColumn()) - 1;
        }
        if (this.b != row) {
            this.b = -1;
            pqa<nn8.b> pqaVar = this.c;
            int size = pqaVar.getSize();
            if (size > 0) {
                nn8.b[] content = pqaVar.getContent();
                int i = 0;
                do {
                    content[i].cancel();
                    i++;
                } while (i < size);
            }
            this.c.clear();
        }
    }

    public sq3(int i) {
        this.a = i;
        this.b = -1;
        this.c = new pqa<>(new nn8.b[16], 0);
    }

    public /* synthetic */ sq3(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 2 : i);
    }
}
