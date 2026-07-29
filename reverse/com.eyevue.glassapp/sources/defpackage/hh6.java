package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class hh6 implements lbe {
    public final lbe d;

    public hh6(lbe lbeVar) {
        this.d = lbeVar;
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.d.getDurationUs();
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        return this.d.getSeekPoints(j);
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return this.d.isSeekable();
    }
}
