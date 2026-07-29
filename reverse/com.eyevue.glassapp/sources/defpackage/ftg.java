package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ftg implements p85 {
    public static final int A = 2;
    public static final int B = 1;

    @Deprecated
    public static final u85 C = new u85() { // from class: etg
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return ftg.lambda$static$1();
        }
    };
    public static final int D = 188;
    public static final int E = 112800;
    public static final int F = 3;
    public static final int G = 4;
    public static final int H = 15;
    public static final int I = 17;
    public static final int J = 129;
    public static final int K = 138;
    public static final int L = 130;
    public static final int M = 135;
    public static final int N = 172;
    public static final int O = 2;
    public static final int P = 16;
    public static final int Q = 27;
    public static final int R = 36;
    public static final int S = 45;
    public static final int T = 21;
    public static final int U = 134;
    public static final int V = 89;
    public static final int W = 136;
    public static final int X = 139;
    public static final int Y = 128;
    public static final int Z = 257;
    public static final int a0 = 71;
    public static final int b0 = 0;
    public static final int c0 = 8192;
    public static final long d0 = 1094921523;
    public static final long e0 = 1161904947;
    public static final long f0 = 1094921524;
    public static final long g0 = 1212503619;
    public static final int h0 = 9400;
    public static final int i0 = 5;
    public static final int y = 0;
    public static final int z = 1;
    public final int d;
    public final int e;
    public final int f;
    public final List<tcg> g;
    public final o0c h;
    public final SparseIntArray i;
    public final gtg.c j;
    public final xpf.a k;
    public final SparseArray<gtg> l;
    public final SparseBooleanArray m;
    public final SparseBooleanArray n;
    public final ctg o;
    public btg p;
    public r85 q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;

    @l1b
    public gtg v;
    public int w;
    public int x;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public class c implements bbe {
        public final n0c a = new n0c(new byte[4]);

        public c() {
        }

        @Override // defpackage.bbe
        public void consume(o0c o0cVar) {
            if (o0cVar.readUnsignedByte() == 0 && (o0cVar.readUnsignedByte() & 128) != 0) {
                o0cVar.skipBytes(6);
                int iBytesLeft = o0cVar.bytesLeft() / 4;
                for (int i = 0; i < iBytesLeft; i++) {
                    o0cVar.readBytes(this.a, 4);
                    int bits = this.a.readBits(16);
                    this.a.skipBits(3);
                    if (bits == 0) {
                        this.a.skipBits(13);
                    } else {
                        int bits2 = this.a.readBits(13);
                        if (ftg.this.l.get(bits2) == null) {
                            ftg.this.l.put(bits2, new cbe(ftg.this.new d(bits2)));
                            ftg.h(ftg.this);
                        }
                    }
                }
                if (ftg.this.d != 2) {
                    ftg.this.l.remove(0);
                }
            }
        }

        @Override // defpackage.bbe
        public void init(tcg tcgVar, r85 r85Var, gtg.e eVar) {
        }
    }

    public class d implements bbe {
        public static final int f = 5;
        public static final int g = 10;
        public static final int h = 106;
        public static final int i = 111;
        public static final int j = 122;
        public static final int k = 123;
        public static final int l = 127;
        public static final int m = 89;
        public static final int n = 21;
        public static final int o = 14;
        public static final int p = 33;
        public final n0c a = new n0c(new byte[5]);
        public final SparseArray<gtg> b = new SparseArray<>();
        public final SparseIntArray c = new SparseIntArray();
        public final int d;

        public d(int i2) {
            this.d = i2;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        private gtg.b readEsInfo(o0c o0cVar, int i2) {
            int i3;
            int position = o0cVar.getPosition();
            int i4 = position + i2;
            int i5 = -1;
            String str = null;
            ArrayList arrayList = null;
            int unsignedByte = 0;
            while (o0cVar.getPosition() < i4) {
                int unsignedByte2 = o0cVar.readUnsignedByte();
                int position2 = o0cVar.getPosition() + o0cVar.readUnsignedByte();
                if (position2 > i4) {
                    break;
                }
                if (unsignedByte2 == 5) {
                    long unsignedInt = o0cVar.readUnsignedInt();
                    if (unsignedInt == ftg.d0) {
                        i5 = 129;
                    } else if (unsignedInt == ftg.e0) {
                        i5 = 135;
                    } else if (unsignedInt == ftg.f0) {
                        i5 = 172;
                    } else if (unsignedInt == ftg.g0) {
                        i5 = 36;
                    }
                } else if (unsignedByte2 == 106) {
                    i5 = 129;
                } else if (unsignedByte2 == 122) {
                    i5 = 135;
                } else if (unsignedByte2 == 127) {
                    int unsignedByte3 = o0cVar.readUnsignedByte();
                    if (unsignedByte3 == 21) {
                        i5 = 172;
                    } else if (unsignedByte3 == 14) {
                        i5 = 136;
                    } else if (unsignedByte3 == 33) {
                        i5 = 139;
                    }
                } else {
                    if (unsignedByte2 == 123) {
                        i3 = 138;
                    } else if (unsignedByte2 == 10) {
                        String strTrim = o0cVar.readString(3).trim();
                        unsignedByte = o0cVar.readUnsignedByte();
                        str = strTrim;
                    } else if (unsignedByte2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (o0cVar.getPosition() < position2) {
                            String strTrim2 = o0cVar.readString(3).trim();
                            int unsignedByte4 = o0cVar.readUnsignedByte();
                            byte[] bArr = new byte[4];
                            o0cVar.readBytes(bArr, 0, 4);
                            arrayList2.add(new gtg.a(strTrim2, unsignedByte4, bArr));
                        }
                        arrayList = arrayList2;
                        i5 = 89;
                    } else if (unsignedByte2 == 111) {
                        i3 = 257;
                    }
                    i5 = i3;
                }
                o0cVar.skipBytes(position2 - o0cVar.getPosition());
            }
            o0cVar.setPosition(i4);
            return new gtg.b(i5, str, unsignedByte, arrayList, Arrays.copyOfRange(o0cVar.getData(), position, i4));
        }

        @Override // defpackage.bbe
        public void consume(o0c o0cVar) {
            tcg tcgVar;
            if (o0cVar.readUnsignedByte() != 2) {
                return;
            }
            if (ftg.this.d == 1 || ftg.this.d == 2 || ftg.this.r == 1) {
                tcgVar = (tcg) ftg.this.g.get(0);
            } else {
                tcgVar = new tcg(((tcg) ftg.this.g.get(0)).getFirstSampleTimestampUs());
                ftg.this.g.add(tcgVar);
            }
            if ((o0cVar.readUnsignedByte() & 128) == 0) {
                return;
            }
            o0cVar.skipBytes(1);
            int unsignedShort = o0cVar.readUnsignedShort();
            int i2 = 3;
            o0cVar.skipBytes(3);
            o0cVar.readBytes(this.a, 2);
            this.a.skipBits(3);
            int i3 = 13;
            ftg.this.x = this.a.readBits(13);
            o0cVar.readBytes(this.a, 2);
            int i4 = 4;
            this.a.skipBits(4);
            o0cVar.skipBytes(this.a.readBits(12));
            if (ftg.this.d == 2 && ftg.this.v == null) {
                gtg.b bVar = new gtg.b(21, null, 0, null, x8h.f);
                ftg ftgVar = ftg.this;
                ftgVar.v = ftgVar.j.createPayloadReader(21, bVar);
                if (ftg.this.v != null) {
                    ftg.this.v.init(tcgVar, ftg.this.q, new gtg.e(unsignedShort, 21, 8192));
                }
            }
            this.b.clear();
            this.c.clear();
            int iBytesLeft = o0cVar.bytesLeft();
            while (iBytesLeft > 0) {
                o0cVar.readBytes(this.a, 5);
                int bits = this.a.readBits(8);
                this.a.skipBits(i2);
                int bits2 = this.a.readBits(i3);
                this.a.skipBits(i4);
                int bits3 = this.a.readBits(12);
                gtg.b esInfo = readEsInfo(o0cVar, bits3);
                if (bits == 6 || bits == 5) {
                    bits = esInfo.a;
                }
                iBytesLeft -= bits3 + 5;
                int i5 = ftg.this.d == 2 ? bits : bits2;
                if (!ftg.this.m.get(i5)) {
                    gtg gtgVarCreatePayloadReader = (ftg.this.d == 2 && bits == 21) ? ftg.this.v : ftg.this.j.createPayloadReader(bits, esInfo);
                    if (ftg.this.d != 2 || bits2 < this.c.get(i5, 8192)) {
                        this.c.put(i5, bits2);
                        this.b.put(i5, gtgVarCreatePayloadReader);
                    }
                }
                i2 = 3;
                i4 = 4;
                i3 = 13;
            }
            int size = this.c.size();
            for (int i6 = 0; i6 < size; i6++) {
                int iKeyAt = this.c.keyAt(i6);
                int iValueAt = this.c.valueAt(i6);
                ftg.this.m.put(iKeyAt, true);
                ftg.this.n.put(iValueAt, true);
                gtg gtgVarValueAt = this.b.valueAt(i6);
                if (gtgVarValueAt != null) {
                    if (gtgVarValueAt != ftg.this.v) {
                        gtgVarValueAt.init(tcgVar, ftg.this.q, new gtg.e(unsignedShort, iKeyAt, 8192));
                    }
                    ftg.this.l.put(iValueAt, gtgVarValueAt);
                }
            }
            if (ftg.this.d == 2) {
                if (ftg.this.s) {
                    return;
                }
                ftg.this.q.endTracks();
                ftg.this.r = 0;
                ftg.this.s = true;
                return;
            }
            ftg.this.l.remove(this.d);
            ftg ftgVar2 = ftg.this;
            ftgVar2.r = ftgVar2.d == 1 ? 0 : ftg.this.r - 1;
            if (ftg.this.r == 0) {
                ftg.this.q.endTracks();
                ftg.this.s = true;
            }
        }

        @Override // defpackage.bbe
        public void init(tcg tcgVar, r85 r85Var, gtg.e eVar) {
        }
    }

    @Deprecated
    public ftg() {
        this(1, 1, xpf.a.a, new tcg(0L), new nv3(0), E);
    }

    private boolean fillBufferWithAtLeastOnePacket(q85 q85Var) throws IOException {
        byte[] data = this.h.getData();
        if (9400 - this.h.getPosition() < 188) {
            int iBytesLeft = this.h.bytesLeft();
            if (iBytesLeft > 0) {
                System.arraycopy(data, this.h.getPosition(), data, 0, iBytesLeft);
            }
            this.h.reset(data, iBytesLeft);
        }
        while (this.h.bytesLeft() < 188) {
            int iLimit = this.h.limit();
            int i = q85Var.read(data, iLimit, 9400 - iLimit);
            if (i == -1) {
                return false;
            }
            this.h.setLimit(iLimit + i);
        }
        return true;
    }

    private int findEndOfFirstTsPacketInBuffer() throws b1c {
        int position = this.h.getPosition();
        int iLimit = this.h.limit();
        int iFindSyncBytePosition = htg.findSyncBytePosition(this.h.getData(), position, iLimit);
        this.h.setPosition(iFindSyncBytePosition);
        int i = iFindSyncBytePosition + D;
        if (i > iLimit) {
            int i2 = this.w + (iFindSyncBytePosition - position);
            this.w = i2;
            if (this.d == 2 && i2 > 376) {
                throw b1c.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.w = 0;
        }
        return i;
    }

    public static /* synthetic */ int h(ftg ftgVar) {
        int i = ftgVar.r;
        ftgVar.r = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$newFactory$0(xpf.a aVar) {
        return new p85[]{new ftg(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$1() {
        return new p85[]{new ftg(1, xpf.a.a)};
    }

    private void maybeOutputSeekMap(long j) {
        if (this.t) {
            return;
        }
        this.t = true;
        if (this.o.getDurationUs() == ij1.b) {
            this.q.seekMap(new lbe.b(this.o.getDurationUs()));
            return;
        }
        btg btgVar = new btg(this.o.getPcrTimestampAdjuster(), this.o.getDurationUs(), j, this.x, this.f);
        this.p = btgVar;
        this.q.seekMap(btgVar.getSeekMap());
    }

    public static u85 newFactory(final xpf.a aVar) {
        return new u85() { // from class: dtg
            @Override // defpackage.u85
            public final p85[] createExtractors() {
                return ftg.lambda$newFactory$0(aVar);
            }
        };
    }

    private void resetPayloadReaders() {
        this.m.clear();
        this.l.clear();
        SparseArray<gtg> sparseArrayCreateInitialPayloadReaders = this.j.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i = 0; i < size; i++) {
            this.l.put(sparseArrayCreateInitialPayloadReaders.keyAt(i), sparseArrayCreateInitialPayloadReaders.valueAt(i));
        }
        this.l.put(0, new cbe(new c()));
        this.v = null;
    }

    private boolean shouldConsumePacketPayload(int i) {
        return this.d == 2 || this.s || !this.n.get(i, false);
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        if ((this.e & 1) == 0) {
            r85Var = new zpf(r85Var, this.k);
        }
        this.q = r85Var;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        long length = q85Var.getLength();
        boolean z2 = this.d == 2;
        if (this.s) {
            if (length != -1 && !z2 && !this.o.isDurationReadFinished()) {
                return this.o.readDuration(q85Var, jncVar, this.x);
            }
            maybeOutputSeekMap(length);
            if (this.u) {
                this.u = false;
                seek(0L, 0L);
                if (q85Var.getPosition() != 0) {
                    jncVar.a = 0L;
                    return 1;
                }
            }
            btg btgVar = this.p;
            if (btgVar != null && btgVar.isSeeking()) {
                return this.p.handlePendingSeek(q85Var, jncVar);
            }
        }
        if (!fillBufferWithAtLeastOnePacket(q85Var)) {
            for (int i = 0; i < this.l.size(); i++) {
                gtg gtgVarValueAt = this.l.valueAt(i);
                if (gtgVarValueAt instanceof rbc) {
                    rbc rbcVar = (rbc) gtgVarValueAt;
                    if (rbcVar.canConsumeSynthesizedEmptyPusi(z2)) {
                        rbcVar.consume(new o0c(), 1);
                    }
                }
            }
            return -1;
        }
        int iFindEndOfFirstTsPacketInBuffer = findEndOfFirstTsPacketInBuffer();
        int iLimit = this.h.limit();
        if (iFindEndOfFirstTsPacketInBuffer > iLimit) {
            return 0;
        }
        int i2 = this.h.readInt();
        if ((8388608 & i2) != 0) {
            this.h.setPosition(iFindEndOfFirstTsPacketInBuffer);
            return 0;
        }
        int i3 = (4194304 & i2) != 0 ? 1 : 0;
        int i4 = (2096896 & i2) >> 8;
        boolean z3 = (i2 & 32) != 0;
        gtg gtgVar = (i2 & 16) != 0 ? this.l.get(i4) : null;
        if (gtgVar == null) {
            this.h.setPosition(iFindEndOfFirstTsPacketInBuffer);
            return 0;
        }
        if (this.d != 2) {
            int i5 = i2 & 15;
            int i6 = this.i.get(i4, i5 - 1);
            this.i.put(i4, i5);
            if (i6 == i5) {
                this.h.setPosition(iFindEndOfFirstTsPacketInBuffer);
                return 0;
            }
            if (i5 != ((i6 + 1) & 15)) {
                gtgVar.seek();
            }
        }
        if (z3) {
            int unsignedByte = this.h.readUnsignedByte();
            i3 |= (this.h.readUnsignedByte() & 64) != 0 ? 2 : 0;
            this.h.skipBytes(unsignedByte - 1);
        }
        boolean z4 = this.s;
        if (shouldConsumePacketPayload(i4)) {
            this.h.setLimit(iFindEndOfFirstTsPacketInBuffer);
            gtgVar.consume(this.h, i3);
            this.h.setLimit(iLimit);
        }
        if (this.d != 2 && !z4 && this.s && length != -1) {
            this.u = true;
        }
        this.h.setPosition(iFindEndOfFirstTsPacketInBuffer);
        return 0;
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        btg btgVar;
        r80.checkState(this.d != 2);
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            tcg tcgVar = this.g.get(i);
            boolean z2 = tcgVar.getTimestampOffsetUs() == ij1.b;
            if (!z2) {
                long firstSampleTimestampUs = tcgVar.getFirstSampleTimestampUs();
                z2 = (firstSampleTimestampUs == ij1.b || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j2) ? false : true;
            }
            if (z2) {
                tcgVar.reset(j2);
            }
        }
        if (j2 != 0 && (btgVar = this.p) != null) {
            btgVar.setSeekTargetUs(j2);
        }
        this.h.reset(0);
        this.i.clear();
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            this.l.valueAt(i2).seek();
        }
        this.w = 0;
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        byte[] data = this.h.getData();
        q85Var.peekFully(data, 0, btg.g);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    q85Var.skipFully(i);
                    return true;
                }
                if (data[(i2 * D) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public ftg(xpf.a aVar) {
        this(1, 0, aVar, new tcg(0L), new nv3(0), E);
    }

    public ftg(int i, xpf.a aVar) {
        this(1, i, aVar, new tcg(0L), new nv3(0), E);
    }

    @Deprecated
    public ftg(int i) {
        this(1, 1, xpf.a.a, new tcg(0L), new nv3(i), E);
    }

    @Deprecated
    public ftg(int i, int i2, int i3) {
        this(i, 1, xpf.a.a, new tcg(0L), new nv3(i2), i3);
    }

    @Deprecated
    public ftg(int i, tcg tcgVar, gtg.c cVar) {
        this(i, 1, xpf.a.a, tcgVar, cVar, E);
    }

    @Deprecated
    public ftg(int i, tcg tcgVar, gtg.c cVar, int i2) {
        this(i, 1, xpf.a.a, tcgVar, cVar, i2);
    }

    public ftg(int i, int i2, xpf.a aVar, tcg tcgVar, gtg.c cVar, int i3) {
        this.j = (gtg.c) r80.checkNotNull(cVar);
        this.f = i3;
        this.d = i;
        this.e = i2;
        this.k = aVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.g = arrayList;
            arrayList.add(tcgVar);
        } else {
            this.g = Collections.singletonList(tcgVar);
        }
        this.h = new o0c(new byte[h0], 0);
        this.m = new SparseBooleanArray();
        this.n = new SparseBooleanArray();
        this.l = new SparseArray<>();
        this.i = new SparseIntArray();
        this.o = new ctg(i3);
        this.q = r85.w;
        this.x = -1;
        resetPayloadReaders();
    }
}
