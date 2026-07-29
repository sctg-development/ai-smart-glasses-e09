package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class spf implements p85 {
    public static final int o = 0;
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 2;
    public static final int s = 3;
    public static final int t = 4;
    public static final int u = 5;
    public static final int v = 1024;
    public final xpf d;

    @l1b
    public final androidx.media3.common.a f;
    public final List<b> g;
    public rgg j;
    public int k;
    public int l;
    public long[] m;
    public long n;
    public final g93 e = new g93();
    public byte[] i = x8h.f;
    public final o0c h = new o0c();

    public static class b implements Comparable<b> {
        public final long a;
        public final byte[] b;

        private b(long j, byte[] bArr) {
            this.a = j;
            this.b = bArr;
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            return Long.compare(this.a, bVar.a);
        }
    }

    public spf(xpf xpfVar, @l1b androidx.media3.common.a aVar) {
        this.d = xpfVar;
        this.f = aVar != null ? aVar.buildUpon().setSampleMimeType(hfa.T0).setCodecs(aVar.o).setCueReplacementBehavior(xpfVar.getCueReplacementBehavior()).build() : null;
        this.g = new ArrayList();
        this.l = 0;
        this.m = x8h.g;
        this.n = ij1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$parseAndWriteToOutput$0(m93 m93Var) {
        b bVar = new b(m93Var.b, this.e.encode(m93Var.a, m93Var.c));
        this.g.add(bVar);
        long j = this.n;
        if (j == ij1.b || m93Var.d >= j) {
            writeToOutput(bVar);
        }
    }

    private void parseAndWriteToOutput() throws IOException {
        try {
            long j = this.n;
            this.d.parse(this.i, 0, this.k, j != ij1.b ? xpf.b.cuesAfterThenRemainingCuesBefore(j) : xpf.b.allCues(), new qu2() { // from class: rpf
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$parseAndWriteToOutput$0((m93) obj);
                }
            });
            Collections.sort(this.g);
            this.m = new long[this.g.size()];
            for (int i = 0; i < this.g.size(); i++) {
                this.m[i] = this.g.get(i).a;
            }
            this.i = x8h.f;
        } catch (RuntimeException e) {
            throw b1c.createForMalformedContainer("SubtitleParser failed.", e);
        }
    }

    private boolean readFromInput(q85 q85Var) throws IOException {
        byte[] bArr = this.i;
        if (bArr.length == this.k) {
            this.i = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.i;
        int i = this.k;
        int i2 = q85Var.read(bArr2, i, bArr2.length - i);
        if (i2 != -1) {
            this.k += i2;
        }
        long length = q85Var.getLength();
        return (length != -1 && ((long) this.k) == length) || i2 == -1;
    }

    private boolean skipInput(q85 q85Var) throws IOException {
        return q85Var.skip((q85Var.getLength() > (-1L) ? 1 : (q85Var.getLength() == (-1L) ? 0 : -1)) != 0 ? y08.checkedCast(q85Var.getLength()) : 1024) == -1;
    }

    private void writeToOutput() {
        long j = this.n;
        for (int iBinarySearchFloor = j == ij1.b ? 0 : x8h.binarySearchFloor(this.m, j, true, true); iBinarySearchFloor < this.g.size(); iBinarySearchFloor++) {
            writeToOutput(this.g.get(iBinarySearchFloor));
        }
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        r80.checkState(this.l == 0);
        rgg rggVarTrack = r85Var.track(0, 3);
        this.j = rggVarTrack;
        androidx.media3.common.a aVar = this.f;
        if (aVar != null) {
            rggVarTrack.format(aVar);
            r85Var.endTracks();
            r85Var.seekMap(new vn7(new long[]{0}, new long[]{0}, ij1.b));
        }
        this.l = 1;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        int i = this.l;
        r80.checkState((i == 0 || i == 5) ? false : true);
        if (this.l == 1) {
            int iCheckedCast = q85Var.getLength() != -1 ? y08.checkedCast(q85Var.getLength()) : 1024;
            if (iCheckedCast > this.i.length) {
                this.i = new byte[iCheckedCast];
            }
            this.k = 0;
            this.l = 2;
        }
        if (this.l == 2 && readFromInput(q85Var)) {
            parseAndWriteToOutput();
            this.l = 4;
        }
        if (this.l == 3 && skipInput(q85Var)) {
            writeToOutput();
            this.l = 4;
        }
        return this.l == 4 ? -1 : 0;
    }

    @Override // defpackage.p85
    public void release() {
        if (this.l == 5) {
            return;
        }
        this.d.reset();
        this.l = 5;
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        int i = this.l;
        r80.checkState((i == 0 || i == 5) ? false : true);
        this.n = j2;
        if (this.l == 2) {
            this.l = 1;
        }
        if (this.l == 4) {
            this.l = 3;
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        return true;
    }

    private void writeToOutput(b bVar) {
        r80.checkStateNotNull(this.j);
        int length = bVar.b.length;
        this.h.reset(bVar.b);
        this.j.sampleData(this.h, length);
        this.j.sampleMetadata(bVar.a, 1, length, 0, null);
    }
}
