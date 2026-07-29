package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sa6 implements p85 {
    public static final int A = 8;
    public static final int B = 9;
    public static final int C = 18;
    public static final int D = 4607062;
    public static final u85 t = new u85() { // from class: ra6
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return sa6.lambda$static$0();
        }
    };
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 4;
    public static final int y = 9;
    public static final int z = 11;
    public r85 i;
    public boolean k;
    public long l;
    public int m;
    public int n;
    public int o;
    public long p;
    public boolean q;
    public qf0 r;
    public kfh s;
    public final o0c d = new o0c(4);
    public final o0c e = new o0c(9);
    public final o0c f = new o0c(11);
    public final o0c g = new o0c();
    public final o8e h = new o8e();
    public int j = 1;

    @wmd({"extractorOutput"})
    private void ensureReadyForMediaOutput() {
        if (this.q) {
            return;
        }
        this.i.seekMap(new lbe.b(ij1.b));
        this.q = true;
    }

    private long getCurrentTimestampUs() {
        if (this.k) {
            return this.l + this.p;
        }
        if (this.h.getDurationUs() == ij1.b) {
            return 0L;
        }
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new sa6()};
    }

    private o0c prepareTagData(q85 q85Var) throws IOException {
        if (this.o > this.g.capacity()) {
            o0c o0cVar = this.g;
            o0cVar.reset(new byte[Math.max(o0cVar.capacity() * 2, this.o)], 0);
        } else {
            this.g.setPosition(0);
        }
        this.g.setLimit(this.o);
        q85Var.readFully(this.g.getData(), 0, this.o);
        return this.g;
    }

    @wmd({"extractorOutput"})
    private boolean readFlvHeader(q85 q85Var) throws IOException {
        if (!q85Var.readFully(this.e.getData(), 0, 9, true)) {
            return false;
        }
        this.e.setPosition(0);
        this.e.skipBytes(4);
        int unsignedByte = this.e.readUnsignedByte();
        boolean z2 = (unsignedByte & 4) != 0;
        boolean z3 = (unsignedByte & 1) != 0;
        if (z2 && this.r == null) {
            this.r = new qf0(this.i.track(8, 1));
        }
        if (z3 && this.s == null) {
            this.s = new kfh(this.i.track(9, 2));
        }
        this.i.endTracks();
        this.m = this.e.readInt() - 5;
        this.j = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    @wmd({"extractorOutput"})
    private boolean readTagData(q85 q85Var) throws IOException {
        boolean zConsume;
        boolean z2;
        long j;
        long currentTimestampUs = getCurrentTimestampUs();
        int i = this.n;
        if (i == 8 && this.r != null) {
            ensureReadyForMediaOutput();
            zConsume = this.r.consume(prepareTagData(q85Var), currentTimestampUs);
        } else {
            if (i != 9 || this.s == null) {
                if (i != 18 || this.q) {
                    q85Var.skipFully(this.o);
                    zConsume = false;
                    z2 = false;
                } else {
                    zConsume = this.h.consume(prepareTagData(q85Var), currentTimestampUs);
                    long durationUs = this.h.getDurationUs();
                    if (durationUs != ij1.b) {
                        this.i.seekMap(new vn7(this.h.getKeyFrameTagPositions(), this.h.getKeyFrameTimesUs(), durationUs));
                        this.q = true;
                    }
                }
                if (!this.k && zConsume) {
                    this.k = true;
                    if (this.h.getDurationUs() == ij1.b) {
                        j = -this.p;
                    } else {
                        j = 0;
                    }
                    this.l = j;
                }
                this.m = 4;
                this.j = 2;
                return z2;
            }
            ensureReadyForMediaOutput();
            zConsume = this.s.consume(prepareTagData(q85Var), currentTimestampUs);
        }
        z2 = true;
        if (!this.k) {
            this.k = true;
            if (this.h.getDurationUs() == ij1.b) {
                j = -this.p;
            } else {
                j = 0;
            }
            this.l = j;
        }
        this.m = 4;
        this.j = 2;
        return z2;
    }

    private boolean readTagHeader(q85 q85Var) throws IOException {
        if (!q85Var.readFully(this.f.getData(), 0, 11, true)) {
            return false;
        }
        this.f.setPosition(0);
        this.n = this.f.readUnsignedByte();
        this.o = this.f.readUnsignedInt24();
        this.p = this.f.readUnsignedInt24();
        this.p = (((long) (this.f.readUnsignedByte() << 24)) | this.p) * 1000;
        this.f.skipBytes(3);
        this.j = 4;
        return true;
    }

    private void skipToTagHeader(q85 q85Var) throws IOException {
        q85Var.skipFully(this.m);
        this.m = 0;
        this.j = 3;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.i = r85Var;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        r80.checkStateNotNull(this.i);
        while (true) {
            int i = this.j;
            if (i != 1) {
                if (i == 2) {
                    skipToTagHeader(q85Var);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (readTagData(q85Var)) {
                        return 0;
                    }
                } else if (!readTagHeader(q85Var)) {
                    return -1;
                }
            } else if (!readFlvHeader(q85Var)) {
                return -1;
            }
        }
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        if (j == 0) {
            this.j = 1;
            this.k = false;
        } else {
            this.j = 3;
        }
        this.m = 0;
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        q85Var.peekFully(this.d.getData(), 0, 3);
        this.d.setPosition(0);
        if (this.d.readUnsignedInt24() != 4607062) {
            return false;
        }
        q85Var.peekFully(this.d.getData(), 0, 2);
        this.d.setPosition(0);
        if ((this.d.readUnsignedShort() & 250) != 0) {
            return false;
        }
        q85Var.peekFully(this.d.getData(), 0, 4);
        this.d.setPosition(0);
        int i = this.d.readInt();
        q85Var.resetPeekPosition();
        q85Var.advancePeekPosition(i);
        q85Var.peekFully(this.d.getData(), 0, 4);
        this.d.setPosition(0);
        return this.d.readInt() == 0;
    }
}
