package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class o1c implements bbe {
    public a a;
    public tcg b;
    public rgg c;

    public o1c(String str, String str2) {
        this.a = new a.b().setContainerMimeType(str2).setSampleMimeType(str).build();
    }

    @su4({"timestampAdjuster", "output"})
    private void assertInitialized() {
        r80.checkStateNotNull(this.b);
        x8h.castNonNull(this.c);
    }

    @Override // defpackage.bbe
    public void consume(o0c o0cVar) {
        assertInitialized();
        long lastAdjustedTimestampUs = this.b.getLastAdjustedTimestampUs();
        long timestampOffsetUs = this.b.getTimestampOffsetUs();
        if (lastAdjustedTimestampUs == ij1.b || timestampOffsetUs == ij1.b) {
            return;
        }
        a aVar = this.a;
        if (timestampOffsetUs != aVar.t) {
            a aVarBuild = aVar.buildUpon().setSubsampleOffsetUs(timestampOffsetUs).build();
            this.a = aVarBuild;
            this.c.format(aVarBuild);
        }
        int iBytesLeft = o0cVar.bytesLeft();
        this.c.sampleData(o0cVar, iBytesLeft);
        this.c.sampleMetadata(lastAdjustedTimestampUs, 1, iBytesLeft, 0, null);
    }

    @Override // defpackage.bbe
    public void init(tcg tcgVar, r85 r85Var, gtg.e eVar) {
        this.b = tcgVar;
        eVar.generateNewId();
        rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 5);
        this.c = rggVarTrack;
        rggVarTrack.format(this.a);
    }
}
