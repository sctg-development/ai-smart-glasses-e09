package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class vib implements p85 {
    public static final u85 g = new u85() { // from class: uib
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return vib.lambda$static$0();
        }
    };
    public static final int h = 8;
    public r85 d;
    public uif e;
    public boolean f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new vib()};
    }

    private static o0c resetPosition(o0c o0cVar) {
        o0cVar.setPosition(0);
        return o0cVar;
    }

    @tu4(expression = {"streamReader"}, result = true)
    private boolean sniffInternal(q85 q85Var) throws IOException {
        yib yibVar = new yib();
        if (yibVar.populate(q85Var, true) && (yibVar.b & 2) == 2) {
            int iMin = Math.min(yibVar.i, 8);
            o0c o0cVar = new o0c(iMin);
            q85Var.peekFully(o0cVar.getData(), 0, iMin);
            if (or5.verifyBitstreamType(resetPosition(o0cVar))) {
                this.e = new or5();
            } else if (tnh.verifyBitstreamType(resetPosition(o0cVar))) {
                this.e = new tnh();
            } else if (pqb.verifyBitstreamType(resetPosition(o0cVar))) {
                this.e = new pqb();
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.d = r85Var;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        r80.checkStateNotNull(this.d);
        if (this.e == null) {
            if (!sniffInternal(q85Var)) {
                throw b1c.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            q85Var.resetPeekPosition();
        }
        if (!this.f) {
            rgg rggVarTrack = this.d.track(0, 1);
            this.d.endTracks();
            this.e.c(this.d, rggVarTrack);
            this.f = true;
        }
        return this.e.f(q85Var, jncVar);
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        uif uifVar = this.e;
        if (uifVar != null) {
            uifVar.i(j, j2);
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        try {
            return sniffInternal(q85Var);
        } catch (b1c unused) {
            return false;
        }
    }
}
