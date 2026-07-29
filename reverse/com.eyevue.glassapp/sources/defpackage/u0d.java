package defpackage;

import android.util.SparseArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class u0d implements p85 {
    public static final int A = 240;
    public static final u85 o = new u85() { // from class: t0d
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return u0d.lambda$static$0();
        }
    };
    public static final int p = 442;
    public static final int q = 443;
    public static final int r = 1;
    public static final int s = 441;
    public static final int t = 256;
    public static final long u = 1048576;
    public static final long v = 8192;
    public static final int w = 189;
    public static final int x = 192;
    public static final int y = 224;
    public static final int z = 224;
    public final tcg d;
    public final SparseArray<a> e;
    public final o0c f;
    public final s0d g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;

    @l1b
    public r0d l;
    public r85 m;
    public boolean n;

    public static final class a {
        public static final int i = 64;
        public final wp4 a;
        public final tcg b;
        public final n0c c = new n0c(new byte[64]);
        public boolean d;
        public boolean e;
        public boolean f;
        public int g;
        public long h;

        public a(wp4 wp4Var, tcg tcgVar) {
            this.a = wp4Var;
            this.b = tcgVar;
        }

        private void parseHeader() {
            this.c.skipBits(8);
            this.d = this.c.readBit();
            this.e = this.c.readBit();
            this.c.skipBits(6);
            this.g = this.c.readBits(8);
        }

        private void parseHeaderExtension() {
            this.h = 0L;
            if (this.d) {
                this.c.skipBits(4);
                long bits = ((long) this.c.readBits(3)) << 30;
                this.c.skipBits(1);
                long bits2 = bits | ((long) (this.c.readBits(15) << 15));
                this.c.skipBits(1);
                long bits3 = bits2 | ((long) this.c.readBits(15));
                this.c.skipBits(1);
                if (!this.f && this.e) {
                    this.c.skipBits(4);
                    long bits4 = ((long) this.c.readBits(3)) << 30;
                    this.c.skipBits(1);
                    long bits5 = bits4 | ((long) (this.c.readBits(15) << 15));
                    this.c.skipBits(1);
                    long bits6 = bits5 | ((long) this.c.readBits(15));
                    this.c.skipBits(1);
                    this.b.adjustTsTimestamp(bits6);
                    this.f = true;
                }
                this.h = this.b.adjustTsTimestamp(bits3);
            }
        }

        public void consume(o0c o0cVar) throws b1c {
            o0cVar.readBytes(this.c.a, 0, 3);
            this.c.setPosition(0);
            parseHeader();
            o0cVar.readBytes(this.c.a, 0, this.g);
            this.c.setPosition(0);
            parseHeaderExtension();
            this.a.packetStarted(this.h, 4);
            this.a.consume(o0cVar);
            this.a.packetFinished(false);
        }

        public void seek() {
            this.f = false;
            this.a.seek();
        }
    }

    public u0d() {
        this(new tcg(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new u0d()};
    }

    @wmd({"output"})
    private void maybeOutputSeekMap(long j) {
        if (this.n) {
            return;
        }
        this.n = true;
        if (this.g.getDurationUs() == ij1.b) {
            this.m.seekMap(new lbe.b(this.g.getDurationUs()));
            return;
        }
        r0d r0dVar = new r0d(this.g.getScrTimestampAdjuster(), this.g.getDurationUs(), j);
        this.l = r0dVar;
        this.m.seekMap(r0dVar.getSeekMap());
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.m = r85Var;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        wp4 k17Var;
        r80.checkStateNotNull(this.m);
        long length = q85Var.getLength();
        if (length != -1 && !this.g.isDurationReadFinished()) {
            return this.g.readDuration(q85Var, jncVar);
        }
        maybeOutputSeekMap(length);
        r0d r0dVar = this.l;
        if (r0dVar != null && r0dVar.isSeeking()) {
            return this.l.handlePendingSeek(q85Var, jncVar);
        }
        q85Var.resetPeekPosition();
        long peekPosition = length != -1 ? length - q85Var.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !q85Var.peekFully(this.f.getData(), 0, 4, true)) {
            return -1;
        }
        this.f.setPosition(0);
        int i = this.f.readInt();
        if (i == 441) {
            return -1;
        }
        if (i == 442) {
            q85Var.peekFully(this.f.getData(), 0, 10);
            this.f.setPosition(9);
            q85Var.skipFully((this.f.readUnsignedByte() & 7) + 14);
            return 0;
        }
        if (i == 443) {
            q85Var.peekFully(this.f.getData(), 0, 2);
            this.f.setPosition(0);
            q85Var.skipFully(this.f.readUnsignedShort() + 6);
            return 0;
        }
        if (((i & (-256)) >> 8) != 1) {
            q85Var.skipFully(1);
            return 0;
        }
        int i2 = i & 255;
        a aVar = this.e.get(i2);
        if (!this.h) {
            if (aVar == null) {
                if (i2 == 189) {
                    k17Var = new w5(hfa.s);
                    this.i = true;
                    this.k = q85Var.getPosition();
                } else if ((i & 224) == 192) {
                    k17Var = new yka(hfa.s);
                    this.i = true;
                    this.k = q85Var.getPosition();
                } else if ((i & 240) == 224) {
                    k17Var = new k17(hfa.s);
                    this.j = true;
                    this.k = q85Var.getPosition();
                } else {
                    k17Var = null;
                }
                if (k17Var != null) {
                    k17Var.createTracks(this.m, new gtg.e(i2, 256));
                    aVar = new a(k17Var, this.d);
                    this.e.put(i2, aVar);
                }
            }
            if (q85Var.getPosition() > ((this.i && this.j) ? this.k + 8192 : 1048576L)) {
                this.h = true;
                this.m.endTracks();
            }
        }
        q85Var.peekFully(this.f.getData(), 0, 2);
        this.f.setPosition(0);
        int unsignedShort = this.f.readUnsignedShort() + 6;
        if (aVar == null) {
            q85Var.skipFully(unsignedShort);
        } else {
            this.f.reset(unsignedShort);
            q85Var.readFully(this.f.getData(), 0, unsignedShort);
            this.f.setPosition(6);
            aVar.consume(this.f);
            o0c o0cVar = this.f;
            o0cVar.setLimit(o0cVar.capacity());
        }
        return 0;
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        boolean z2 = this.d.getTimestampOffsetUs() == ij1.b;
        if (!z2) {
            long firstSampleTimestampUs = this.d.getFirstSampleTimestampUs();
            z2 = (firstSampleTimestampUs == ij1.b || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j2) ? false : true;
        }
        if (z2) {
            this.d.reset(j2);
        }
        r0d r0dVar = this.l;
        if (r0dVar != null) {
            r0dVar.setSeekTargetUs(j2);
        }
        for (int i = 0; i < this.e.size(); i++) {
            this.e.valueAt(i).seek();
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        byte[] bArr = new byte[14];
        q85Var.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        q85Var.advancePeekPosition(bArr[13] & 7);
        q85Var.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public u0d(tcg tcgVar) {
        this.d = tcgVar;
        this.f = new o0c(4096);
        this.e = new SparseArray<>();
        this.g = new s0d();
    }
}
