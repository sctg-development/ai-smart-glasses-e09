package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vub extends vm8<rub> {

    @dza
    public final en6<bvb, Integer, jm2, Integer, u1h> b;

    @k1b
    public final gm6<Integer, Object> c;
    public final int d;

    @dza
    public final d08<rub> e;

    /* JADX WARN: Multi-variable type inference failed */
    public vub(@dza en6<? super bvb, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var, @k1b gm6<? super Integer, ? extends Object> gm6Var, int i) {
        this.b = en6Var;
        this.c = gm6Var;
        this.d = i;
        xoa xoaVar = new xoa();
        xoaVar.addInterval(i, new rub(gm6Var, en6Var));
        this.e = xoaVar;
    }

    @Override // defpackage.vm8
    @dza
    public d08<rub> getIntervals() {
        return this.e;
    }

    @k1b
    public final gm6<Integer, Object> getKey() {
        return this.c;
    }

    @dza
    public final en6<bvb, Integer, jm2, Integer, u1h> getPageContent() {
        return this.b;
    }

    public final int getPageCount() {
        return this.d;
    }
}
