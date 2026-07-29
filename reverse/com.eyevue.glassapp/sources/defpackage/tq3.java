package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class tq3 implements ko8 {
    public final int a;
    public int b;

    @k1b
    public nn8.b c;
    public boolean d;

    public tq3() {
        this(0, 1, null);
    }

    @Override // defpackage.ko8
    public void onNestedPrefetch(@dza mta mtaVar, int i) {
        int i2 = this.a;
        for (int i3 = 0; i3 < i2; i3++) {
            mtaVar.schedulePrefetch(i + i3);
        }
    }

    @Override // defpackage.ko8
    public void onScroll(@dza jo8 jo8Var, float f, @dza do8 do8Var) {
        nn8.b bVar;
        nn8.b bVar2;
        nn8.b bVar3;
        if (do8Var.getVisibleItemsInfo().isEmpty()) {
            return;
        }
        boolean z = f < 0.0f;
        int index = z ? ((yn8) d92.last((List) do8Var.getVisibleItemsInfo())).getIndex() + 1 : ((yn8) d92.first((List) do8Var.getVisibleItemsInfo())).getIndex() - 1;
        if (index < 0 || index >= do8Var.getTotalItemsCount()) {
            return;
        }
        if (index != this.b) {
            if (this.d != z && (bVar3 = this.c) != null) {
                bVar3.cancel();
            }
            this.d = z;
            this.b = index;
            this.c = jo8Var.schedulePrefetch(index);
        }
        if (!z) {
            if (do8Var.getViewportStartOffset() - ((yn8) d92.first((List) do8Var.getVisibleItemsInfo())).getOffset() >= f || (bVar = this.c) == null) {
                return;
            }
            bVar.markAsUrgent();
            return;
        }
        yn8 yn8Var = (yn8) d92.last((List) do8Var.getVisibleItemsInfo());
        if (((yn8Var.getOffset() + yn8Var.getSize()) + do8Var.getMainAxisItemSpacing()) - do8Var.getViewportEndOffset() >= (-f) || (bVar2 = this.c) == null) {
            return;
        }
        bVar2.markAsUrgent();
    }

    @Override // defpackage.ko8
    public void onVisibleItemsUpdated(@dza jo8 jo8Var, @dza do8 do8Var) {
        if (this.b == -1 || do8Var.getVisibleItemsInfo().isEmpty()) {
            return;
        }
        if (this.b != (this.d ? ((yn8) d92.last((List) do8Var.getVisibleItemsInfo())).getIndex() + 1 : ((yn8) d92.first((List) do8Var.getVisibleItemsInfo())).getIndex() - 1)) {
            this.b = -1;
            nn8.b bVar = this.c;
            if (bVar != null) {
                bVar.cancel();
            }
            this.c = null;
        }
    }

    public tq3(int i) {
        this.a = i;
        this.b = -1;
    }

    public /* synthetic */ tq3(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 2 : i);
    }
}
