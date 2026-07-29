package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ai implements p85 {
    public static final u85 p = new u85() { // from class: zh
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return ai.lambda$static$0();
        }
    };
    public static final int q = 1;
    public static final int r = 2;
    public static final int s = 2048;
    public static final int t = 8192;
    public static final int u = 1000;
    public final int d;
    public final bi e;
    public final o0c f;
    public final o0c g;
    public final n0c h;
    public r85 i;
    public long j;
    public long k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public ai() {
        this(0);
    }

    private void calculateAverageFrameSize(q85 q85Var) throws IOException {
        if (this.m) {
            return;
        }
        this.l = -1;
        q85Var.resetPeekPosition();
        long j = 0;
        if (q85Var.getPosition() == 0) {
            peekId3Header(q85Var);
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (q85Var.peekFully(this.g.getData(), 0, 2, true)) {
                    this.g.setPosition(0);
                    if (!bi.isAdtsSyncWord(this.g.readUnsignedShort())) {
                        break;
                    }
                    if (q85Var.peekFully(this.g.getData(), 0, 4, true)) {
                        this.h.setPosition(14);
                        int bits = this.h.readBits(13);
                        if (bits <= 6) {
                            this.m = true;
                            throw b1c.createForMalformedContainer("Malformed ADTS stream", null);
                        }
                        j += (long) bits;
                        i2++;
                        if (i2 != 1000 && q85Var.advancePeekPosition(bits - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i = i2;
            break;
        }
        q85Var.resetPeekPosition();
        if (i > 0) {
            this.l = (int) (j / ((long) i));
        } else {
            this.l = -1;
        }
        this.m = true;
    }

    private static int getBitrateFromFrameSize(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    private lbe getConstantBitrateSeekMap(long j, boolean z) {
        return new tt2(j, this.k, getBitrateFromFrameSize(this.l, this.e.getSampleDurationUs()), this.l, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$0() {
        return new p85[]{new ai()};
    }

    @wmd({"extractorOutput"})
    private void maybeOutputSeekMap(long j, boolean z) {
        if (this.o) {
            return;
        }
        boolean z2 = (this.d & 1) != 0 && this.l > 0;
        if (z2 && this.e.getSampleDurationUs() == ij1.b && !z) {
            return;
        }
        if (!z2 || this.e.getSampleDurationUs() == ij1.b) {
            this.i.seekMap(new lbe.b(ij1.b));
        } else {
            this.i.seekMap(getConstantBitrateSeekMap(j, (this.d & 2) != 0));
        }
        this.o = true;
    }

    private int peekId3Header(q85 q85Var) throws IOException {
        int i = 0;
        while (true) {
            q85Var.peekFully(this.g.getData(), 0, 10);
            this.g.setPosition(0);
            if (this.g.readUnsignedInt24() != 4801587) {
                break;
            }
            this.g.skipBytes(3);
            int synchSafeInt = this.g.readSynchSafeInt();
            i += synchSafeInt + 10;
            q85Var.advancePeekPosition(synchSafeInt);
        }
        q85Var.resetPeekPosition();
        q85Var.advancePeekPosition(i);
        if (this.k == -1) {
            this.k = i;
        }
        return i;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.i = r85Var;
        this.e.createTracks(r85Var, new gtg.e(0, 1));
        r85Var.endTracks();
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        r80.checkStateNotNull(this.i);
        long length = q85Var.getLength();
        int i = this.d;
        if ((i & 2) != 0 || ((i & 1) != 0 && length != -1)) {
            calculateAverageFrameSize(q85Var);
        }
        int i2 = q85Var.read(this.f.getData(), 0, 2048);
        boolean z = i2 == -1;
        maybeOutputSeekMap(length, z);
        if (z) {
            return -1;
        }
        this.f.setPosition(0);
        this.f.setLimit(i2);
        if (!this.n) {
            this.e.packetStarted(this.j, 4);
            this.n = true;
        }
        this.e.consume(this.f);
        return 0;
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.n = false;
        this.e.seek();
        this.j = j2;
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        int iPeekId3Header = peekId3Header(q85Var);
        int i = iPeekId3Header;
        int i2 = 0;
        int i3 = 0;
        do {
            q85Var.peekFully(this.g.getData(), 0, 2);
            this.g.setPosition(0);
            if (bi.isAdtsSyncWord(this.g.readUnsignedShort())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                q85Var.peekFully(this.g.getData(), 0, 4);
                this.h.setPosition(14);
                int bits = this.h.readBits(13);
                if (bits <= 6) {
                    i++;
                    q85Var.resetPeekPosition();
                    q85Var.advancePeekPosition(i);
                } else {
                    q85Var.advancePeekPosition(bits - 6);
                    i3 += bits;
                }
            } else {
                i++;
                q85Var.resetPeekPosition();
                q85Var.advancePeekPosition(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iPeekId3Header < 8192);
        return false;
    }

    public ai(int i) {
        this.d = (i & 2) != 0 ? i | 1 : i;
        this.e = new bi(true, hfa.H);
        this.f = new o0c(2048);
        this.l = -1;
        this.k = -1L;
        o0c o0cVar = new o0c(10);
        this.g = o0cVar;
        this.h = new n0c(o0cVar.getData());
    }
}
