package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class yf6 implements r85 {
    public final r85 a;

    public yf6(r85 r85Var) {
        this.a = r85Var;
    }

    @Override // defpackage.r85
    public void endTracks() {
        this.a.endTracks();
    }

    @Override // defpackage.r85
    public void seekMap(lbe lbeVar) {
        this.a.seekMap(lbeVar);
    }

    @Override // defpackage.r85
    public rgg track(int i, int i2) {
        return this.a.track(i, i2);
    }
}
