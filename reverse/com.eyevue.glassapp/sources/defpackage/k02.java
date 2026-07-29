package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k02 {

    @dza
    public final bgh a;
    public int b;

    @k1b
    public okc c;

    public k02(@dza bgh bghVar) {
        this.a = bghVar;
    }

    public final int getClicks() {
        return this.b;
    }

    @k1b
    public final okc getPrevClick() {
        return this.c;
    }

    public final boolean positionIsTolerable(@dza okc okcVar, @dza okc okcVar2) {
        return qde.distanceIsTolerable(this.a, okcVar, okcVar2);
    }

    public final void setClicks(int i) {
        this.b = i;
    }

    public final void setPrevClick(@k1b okc okcVar) {
        this.c = okcVar;
    }

    public final boolean timeIsTolerable(@dza okc okcVar, @dza okc okcVar2) {
        return okcVar2.getUptimeMillis() - okcVar.getUptimeMillis() < this.a.getDoubleTapTimeoutMillis();
    }

    public final void update(@dza akc akcVar) {
        okc okcVar = this.c;
        okc okcVar2 = akcVar.getChanges().get(0);
        if (okcVar != null && timeIsTolerable(okcVar, okcVar2) && positionIsTolerable(okcVar, okcVar2)) {
            this.b++;
        } else {
            this.b = 1;
        }
        this.c = okcVar2;
    }
}
