package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class z5 implements p85 {
    public static final u85 g = new u85() { // from class: y5
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return z5.lambda$static$0();
        }
    };
    public static final int h = 8192;
    public static final int i = 16384;
    public static final int j = 7;
    public final a6 d = new a6(hfa.V);
    public final o0c e = new o0c(16384);
    public boolean f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new z5()};
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.d.createTracks(r85Var, new gtg.e(0, 1));
        r85Var.endTracks();
        r85Var.seekMap(new lbe.b(ij1.b));
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        int i2 = q85Var.read(this.e.getData(), 0, 16384);
        if (i2 == -1) {
            return -1;
        }
        this.e.setPosition(0);
        this.e.setLimit(i2);
        if (!this.f) {
            this.d.packetStarted(0L, 4);
            this.f = true;
        }
        this.d.consume(this.e);
        return 0;
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j2, long j3) {
        this.f = false;
        this.d.seek();
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        o0c o0cVar = new o0c(10);
        int i2 = 0;
        while (true) {
            q85Var.peekFully(o0cVar.getData(), 0, 10);
            o0cVar.setPosition(0);
            if (o0cVar.readUnsignedInt24() != 4801587) {
                break;
            }
            o0cVar.skipBytes(3);
            int synchSafeInt = o0cVar.readSynchSafeInt();
            i2 += synchSafeInt + 10;
            q85Var.advancePeekPosition(synchSafeInt);
        }
        q85Var.resetPeekPosition();
        q85Var.advancePeekPosition(i2);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            q85Var.peekFully(o0cVar.getData(), 0, 7);
            o0cVar.setPosition(0);
            int unsignedShort = o0cVar.readUnsignedShort();
            if (unsignedShort == 44096 || unsignedShort == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int ac4SyncframeSize = b6.parseAc4SyncframeSize(o0cVar.getData(), unsignedShort);
                if (ac4SyncframeSize == -1) {
                    return false;
                }
                q85Var.advancePeekPosition(ac4SyncframeSize - 7);
            } else {
                q85Var.resetPeekPosition();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                q85Var.advancePeekPosition(i4);
                i3 = 0;
            }
        }
    }
}
