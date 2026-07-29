package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class pef implements r85 {
    public final long a;
    public final r85 b;

    public class a extends hh6 {
        public final /* synthetic */ lbe e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(lbe lbeVar, lbe lbeVar2) {
            super(lbeVar);
            this.e = lbeVar2;
        }

        @Override // defpackage.hh6, defpackage.lbe
        public lbe.a getSeekPoints(long j) {
            lbe.a seekPoints = this.e.getSeekPoints(j);
            nbe nbeVar = seekPoints.a;
            nbe nbeVar2 = new nbe(nbeVar.a, nbeVar.b + pef.this.a);
            nbe nbeVar3 = seekPoints.b;
            return new lbe.a(nbeVar2, new nbe(nbeVar3.a, nbeVar3.b + pef.this.a));
        }
    }

    public pef(long j, r85 r85Var) {
        this.a = j;
        this.b = r85Var;
    }

    @Override // defpackage.r85
    public void endTracks() {
        this.b.endTracks();
    }

    @Override // defpackage.r85
    public void seekMap(lbe lbeVar) {
        this.b.seekMap(new a(lbeVar, lbeVar));
    }

    @Override // defpackage.r85
    public rgg track(int i, int i2) {
        return this.b.track(i, i2);
    }
}
