package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class lr5 implements p85 {
    public static final int A = -1;
    public static final u85 r = new u85() { // from class: kr5
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return lr5.lambda$static$0();
        }
    };
    public static final int s = 1;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 4;
    public static final int y = 5;
    public static final int z = 32768;
    public final byte[] d;
    public final o0c e;
    public final boolean f;
    public final mr5.a g;
    public r85 h;
    public rgg i;
    public int j;

    @l1b
    public ada k;
    public qr5 l;
    public int m;
    public int n;
    public ir5 o;
    public int p;
    public long q;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public lr5() {
        this(0);
    }

    private long findFrame(o0c o0cVar, boolean z2) {
        boolean zCheckAndReadFrameHeader;
        r80.checkNotNull(this.l);
        int position = o0cVar.getPosition();
        while (position <= o0cVar.limit() - 16) {
            o0cVar.setPosition(position);
            if (mr5.checkAndReadFrameHeader(o0cVar, this.l, this.n, this.g)) {
                o0cVar.setPosition(position);
                return this.g.a;
            }
            position++;
        }
        if (!z2) {
            o0cVar.setPosition(position);
            return -1L;
        }
        while (position <= o0cVar.limit() - this.m) {
            o0cVar.setPosition(position);
            try {
                zCheckAndReadFrameHeader = mr5.checkAndReadFrameHeader(o0cVar, this.l, this.n, this.g);
            } catch (IndexOutOfBoundsException unused) {
                zCheckAndReadFrameHeader = false;
            }
            if (o0cVar.getPosition() <= o0cVar.limit() ? zCheckAndReadFrameHeader : false) {
                o0cVar.setPosition(position);
                return this.g.a;
            }
            position++;
        }
        o0cVar.setPosition(o0cVar.limit());
        return -1L;
    }

    private void getFrameStartMarker(q85 q85Var) throws IOException {
        this.n = nr5.getFrameStartMarker(q85Var);
        ((r85) x8h.castNonNull(this.h)).seekMap(getSeekMap(q85Var.getPosition(), q85Var.getLength()));
        this.j = 5;
    }

    private lbe getSeekMap(long j, long j2) {
        r80.checkNotNull(this.l);
        qr5 qr5Var = this.l;
        qr5.a aVar = qr5Var.k;
        if (aVar != null && aVar.a.length > 0) {
            return new pr5(qr5Var, j);
        }
        if (j2 == -1 || qr5Var.j <= 0) {
            return new lbe.b(qr5Var.getDurationUs());
        }
        ir5 ir5Var = new ir5(qr5Var, this.n, j, j2);
        this.o = ir5Var;
        return ir5Var.getSeekMap();
    }

    private void getStreamMarkerAndInfoBlockBytes(q85 q85Var) throws IOException {
        byte[] bArr = this.d;
        q85Var.peekFully(bArr, 0, bArr.length);
        q85Var.resetPeekPosition();
        this.j = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new lr5()};
    }

    private void outputSampleMetadata() {
        ((rgg) x8h.castNonNull(this.i)).sampleMetadata((this.q * 1000000) / ((long) ((qr5) x8h.castNonNull(this.l)).e), 1, this.p, 0, null);
    }

    private int readFrames(q85 q85Var, jnc jncVar) throws IOException {
        boolean z2;
        r80.checkNotNull(this.i);
        r80.checkNotNull(this.l);
        ir5 ir5Var = this.o;
        if (ir5Var != null && ir5Var.isSeeking()) {
            return this.o.handlePendingSeek(q85Var, jncVar);
        }
        if (this.q == -1) {
            this.q = mr5.getFirstSampleNumber(q85Var, this.l);
            return 0;
        }
        int iLimit = this.e.limit();
        if (iLimit < 32768) {
            int i = q85Var.read(this.e.getData(), iLimit, 32768 - iLimit);
            z2 = i == -1;
            if (!z2) {
                this.e.setLimit(iLimit + i);
            } else if (this.e.bytesLeft() == 0) {
                outputSampleMetadata();
                return -1;
            }
        } else {
            z2 = false;
        }
        int position = this.e.getPosition();
        int i2 = this.p;
        int i3 = this.m;
        if (i2 < i3) {
            o0c o0cVar = this.e;
            o0cVar.skipBytes(Math.min(i3 - i2, o0cVar.bytesLeft()));
        }
        long jFindFrame = findFrame(this.e, z2);
        int position2 = this.e.getPosition() - position;
        this.e.setPosition(position);
        this.i.sampleData(this.e, position2);
        this.p += position2;
        if (jFindFrame != -1) {
            outputSampleMetadata();
            this.p = 0;
            this.q = jFindFrame;
        }
        int length = this.e.getData().length - this.e.limit();
        if (this.e.bytesLeft() < 16 && length < 16) {
            int iBytesLeft = this.e.bytesLeft();
            System.arraycopy(this.e.getData(), this.e.getPosition(), this.e.getData(), 0, iBytesLeft);
            this.e.setPosition(0);
            this.e.setLimit(iBytesLeft);
        }
        return 0;
    }

    private void readId3Metadata(q85 q85Var) throws IOException {
        this.k = nr5.readId3Metadata(q85Var, !this.f);
        this.j = 1;
    }

    private void readMetadataBlocks(q85 q85Var) throws IOException {
        nr5.a aVar = new nr5.a(this.l);
        boolean metadataBlock = false;
        while (!metadataBlock) {
            metadataBlock = nr5.readMetadataBlock(q85Var, aVar);
            this.l = (qr5) x8h.castNonNull(aVar.a);
        }
        r80.checkNotNull(this.l);
        this.m = Math.max(this.l.c, 6);
        ((rgg) x8h.castNonNull(this.i)).format(this.l.getFormat(this.d, this.k).buildUpon().setContainerMimeType(hfa.g0).build());
        ((rgg) x8h.castNonNull(this.i)).durationUs(this.l.getDurationUs());
        this.j = 4;
    }

    private void readStreamMarker(q85 q85Var) throws IOException {
        nr5.readStreamMarker(q85Var);
        this.j = 3;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.h = r85Var;
        this.i = r85Var.track(0, 1);
        r85Var.endTracks();
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        int i = this.j;
        if (i == 0) {
            readId3Metadata(q85Var);
            return 0;
        }
        if (i == 1) {
            getStreamMarkerAndInfoBlockBytes(q85Var);
            return 0;
        }
        if (i == 2) {
            readStreamMarker(q85Var);
            return 0;
        }
        if (i == 3) {
            readMetadataBlocks(q85Var);
            return 0;
        }
        if (i == 4) {
            getFrameStartMarker(q85Var);
            return 0;
        }
        if (i == 5) {
            return readFrames(q85Var, jncVar);
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        if (j == 0) {
            this.j = 0;
        } else {
            ir5 ir5Var = this.o;
            if (ir5Var != null) {
                ir5Var.setSeekTargetUs(j2);
            }
        }
        this.q = j2 != 0 ? -1L : 0L;
        this.p = 0;
        this.e.reset(0);
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        nr5.peekId3Metadata(q85Var, false);
        return nr5.checkAndPeekStreamMarker(q85Var);
    }

    public lr5(int i) {
        this.d = new byte[42];
        this.e = new o0c(new byte[32768], 0);
        this.f = (i & 1) != 0;
        this.g = new mr5.a();
        this.j = 0;
    }
}
