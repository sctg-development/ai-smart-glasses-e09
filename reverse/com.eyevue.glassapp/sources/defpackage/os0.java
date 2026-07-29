package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class os0 implements q4h {
    public cob a;
    public boolean b;
    public boolean c;
    public int d;
    public final nr0<?, ?> e;

    public os0(@dza nr0<?, ?> nr0Var) {
        t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
        this.e = nr0Var;
        this.d = 1;
    }

    public final void autoUpFetch$com_github_CymChad_brvah(int i) {
        cob cobVar;
        if (!this.b || this.c || i > this.d || (cobVar = this.a) == null) {
            return;
        }
        cobVar.onUpFetch();
    }

    public final int getStartUpFetchPosition() {
        return this.d;
    }

    public final boolean isUpFetchEnable() {
        return this.b;
    }

    public final boolean isUpFetching() {
        return this.c;
    }

    @Override // defpackage.q4h
    public void setOnUpFetchListener(@k1b cob cobVar) {
        this.a = cobVar;
    }

    public final void setStartUpFetchPosition(int i) {
        this.d = i;
    }

    public final void setUpFetchEnable(boolean z) {
        this.b = z;
    }

    public final void setUpFetching(boolean z) {
        this.c = z;
    }
}
