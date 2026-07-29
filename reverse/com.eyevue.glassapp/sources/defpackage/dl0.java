package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class dl0 implements p85 {
    public static final int A = 1769369453;
    public static final int B = 829973609;
    public static final int C = 1263424842;
    public static final int D = 1718776947;
    public static final int E = 1852994675;
    public static final int F = 1752331379;
    public static final int G = 1935963489;
    public static final int H = 1937012852;
    public static final int I = 1935960438;
    public static final int J = 0;
    public static final int K = 1;
    public static final int L = 2;
    public static final int M = 3;
    public static final int N = 4;
    public static final int O = 5;
    public static final int P = 6;
    public static final int Q = 16;
    public static final int R = 1;
    public static final long S = 262144;
    public static final String t = "AviExtractor";
    public static final int u = 1179011410;
    public static final int v = 541677121;
    public static final int w = 1414744396;
    public static final int x = 1751742049;
    public static final int y = 1819436136;
    public static final int z = 1819440243;
    public final o0c d;
    public final c e;
    public final boolean f;
    public final xpf.a g;
    public int h;
    public r85 i;
    public el0 j;
    public long k;
    public gx1[] l;
    public long m;

    @l1b
    public gx1 n;
    public int o;
    public long p;
    public long q;
    public int r;
    public boolean s;

    public class b implements lbe {
        public final long d;

        public b(long j) {
            this.d = j;
        }

        @Override // defpackage.lbe
        public long getDurationUs() {
            return this.d;
        }

        @Override // defpackage.lbe
        public lbe.a getSeekPoints(long j) {
            lbe.a seekPoints = dl0.this.l[0].getSeekPoints(j);
            for (int i = 1; i < dl0.this.l.length; i++) {
                lbe.a seekPoints2 = dl0.this.l[i].getSeekPoints(j);
                if (seekPoints2.a.b < seekPoints.a.b) {
                    seekPoints = seekPoints2;
                }
            }
            return seekPoints;
        }

        @Override // defpackage.lbe
        public boolean isSeekable() {
            return true;
        }
    }

    public static class c {
        public int a;
        public int b;
        public int c;

        private c() {
        }

        public void populateFrom(o0c o0cVar) {
            this.a = o0cVar.readLittleEndianInt();
            this.b = o0cVar.readLittleEndianInt();
            this.c = 0;
        }

        public void populateWithListHeaderFrom(o0c o0cVar) throws b1c {
            populateFrom(o0cVar);
            if (this.a == 1414744396) {
                this.c = o0cVar.readLittleEndianInt();
                return;
            }
            throw b1c.createForMalformedContainer("LIST expected, found: " + this.a, null);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Deprecated
    public dl0() {
        this(1, xpf.a.a);
    }

    private static void alignInputToEvenPosition(q85 q85Var) throws IOException {
        if ((q85Var.getPosition() & 1) == 1) {
            q85Var.skipFully(1);
        }
    }

    @l1b
    private gx1 getChunkReader(int i) {
        for (gx1 gx1Var : this.l) {
            if (gx1Var.handlesChunkId(i)) {
                return gx1Var;
            }
        }
        return null;
    }

    private void parseHdrlBody(o0c o0cVar) throws IOException {
        ov8 from = ov8.parseFrom(y, o0cVar);
        if (from.getType() != 1819436136) {
            throw b1c.createForMalformedContainer("Unexpected header list type " + from.getType(), null);
        }
        el0 el0Var = (el0) from.getChild(el0.class);
        if (el0Var == null) {
            throw b1c.createForMalformedContainer("AviHeader not found", null);
        }
        this.j = el0Var;
        this.k = ((long) el0Var.c) * ((long) el0Var.a);
        ArrayList arrayList = new ArrayList();
        i3h<cl0> it = from.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            cl0 next = it.next();
            if (next.getType() == 1819440243) {
                int i2 = i + 1;
                gx1 gx1VarProcessStreamList = processStreamList((ov8) next, i);
                if (gx1VarProcessStreamList != null) {
                    arrayList.add(gx1VarProcessStreamList);
                }
                i = i2;
            }
        }
        this.l = (gx1[]) arrayList.toArray(new gx1[0]);
        this.i.endTracks();
    }

    private void parseIdx1Body(o0c o0cVar) {
        int i;
        long jPeekSeekOffset = peekSeekOffset(o0cVar);
        while (true) {
            if (o0cVar.bytesLeft() < 16) {
                break;
            }
            int littleEndianInt = o0cVar.readLittleEndianInt();
            int littleEndianInt2 = o0cVar.readLittleEndianInt();
            long littleEndianInt3 = ((long) o0cVar.readLittleEndianInt()) + jPeekSeekOffset;
            o0cVar.skipBytes(4);
            gx1 chunkReader = getChunkReader(littleEndianInt);
            if (chunkReader != null) {
                chunkReader.appendIndexChunk(littleEndianInt3, (littleEndianInt2 & 16) == 16);
            }
        }
        for (gx1 gx1Var : this.l) {
            gx1Var.commitIndex();
        }
        this.s = true;
        if (this.l.length == 0) {
            this.i.seekMap(new lbe.b(this.k));
        } else {
            this.i.seekMap(new b(this.k));
        }
    }

    private long peekSeekOffset(o0c o0cVar) {
        if (o0cVar.bytesLeft() < 16) {
            return 0L;
        }
        int position = o0cVar.getPosition();
        o0cVar.skipBytes(8);
        long littleEndianInt = o0cVar.readLittleEndianInt();
        long j = this.p;
        long j2 = littleEndianInt <= j ? j + 8 : 0L;
        o0cVar.setPosition(position);
        return j2;
    }

    @l1b
    private gx1 processStreamList(ov8 ov8Var, int i) {
        fl0 fl0Var = (fl0) ov8Var.getChild(fl0.class);
        mif mifVar = (mif) ov8Var.getChild(mif.class);
        if (fl0Var == null) {
            q49.w(t, "Missing Stream Header");
            return null;
        }
        if (mifVar == null) {
            q49.w(t, "Missing Stream Format");
            return null;
        }
        long durationUs = fl0Var.getDurationUs();
        androidx.media3.common.a aVar = mifVar.a;
        androidx.media3.common.a.b bVarBuildUpon = aVar.buildUpon();
        bVarBuildUpon.setId(i);
        int i2 = fl0Var.f;
        if (i2 != 0) {
            bVarBuildUpon.setMaxInputSize(i2);
        }
        rif rifVar = (rif) ov8Var.getChild(rif.class);
        if (rifVar != null) {
            bVarBuildUpon.setLabel(rifVar.a);
        }
        int trackType = hfa.getTrackType(aVar.o);
        if (trackType != 1 && trackType != 2) {
            return null;
        }
        rgg rggVarTrack = this.i.track(i, trackType);
        rggVarTrack.format(bVarBuildUpon.build());
        rggVarTrack.durationUs(durationUs);
        this.k = Math.max(this.k, durationUs);
        return new gx1(i, fl0Var, rggVarTrack);
    }

    private int readMoviChunks(q85 q85Var) throws IOException {
        if (q85Var.getPosition() >= this.q) {
            return -1;
        }
        gx1 gx1Var = this.n;
        if (gx1Var == null) {
            alignInputToEvenPosition(q85Var);
            q85Var.peekFully(this.d.getData(), 0, 12);
            this.d.setPosition(0);
            int littleEndianInt = this.d.readLittleEndianInt();
            if (littleEndianInt == 1414744396) {
                this.d.setPosition(8);
                q85Var.skipFully(this.d.readLittleEndianInt() != 1769369453 ? 8 : 12);
                q85Var.resetPeekPosition();
                return 0;
            }
            int littleEndianInt2 = this.d.readLittleEndianInt();
            if (littleEndianInt == 1263424842) {
                this.m = q85Var.getPosition() + ((long) littleEndianInt2) + 8;
                return 0;
            }
            q85Var.skipFully(8);
            q85Var.resetPeekPosition();
            gx1 chunkReader = getChunkReader(littleEndianInt);
            if (chunkReader == null) {
                this.m = q85Var.getPosition() + ((long) littleEndianInt2);
                return 0;
            }
            chunkReader.onChunkStart(littleEndianInt2);
            this.n = chunkReader;
        } else if (gx1Var.onChunkData(q85Var)) {
            this.n = null;
        }
        return 0;
    }

    private boolean resolvePendingReposition(q85 q85Var, jnc jncVar) throws IOException {
        boolean z2;
        if (this.m != -1) {
            long position = q85Var.getPosition();
            long j = this.m;
            if (j < position || j > 262144 + position) {
                jncVar.a = j;
                z2 = true;
            } else {
                q85Var.skipFully((int) (j - position));
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.m = -1L;
        return z2;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.h = 0;
        if (this.f) {
            r85Var = new zpf(r85Var, this.g);
        }
        this.i = r85Var;
        this.m = -1L;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        if (resolvePendingReposition(q85Var, jncVar)) {
            return 1;
        }
        switch (this.h) {
            case 0:
                if (!sniff(q85Var)) {
                    throw b1c.createForMalformedContainer("AVI Header List not found", null);
                }
                q85Var.skipFully(12);
                this.h = 1;
                return 0;
            case 1:
                q85Var.readFully(this.d.getData(), 0, 12);
                this.d.setPosition(0);
                this.e.populateWithListHeaderFrom(this.d);
                c cVar = this.e;
                if (cVar.c == 1819436136) {
                    this.o = cVar.b;
                    this.h = 2;
                    return 0;
                }
                throw b1c.createForMalformedContainer("hdrl expected, found: " + this.e.c, null);
            case 2:
                int i = this.o - 4;
                o0c o0cVar = new o0c(i);
                q85Var.readFully(o0cVar.getData(), 0, i);
                parseHdrlBody(o0cVar);
                this.h = 3;
                return 0;
            case 3:
                if (this.p != -1) {
                    long position = q85Var.getPosition();
                    long j = this.p;
                    if (position != j) {
                        this.m = j;
                        return 0;
                    }
                }
                q85Var.peekFully(this.d.getData(), 0, 12);
                q85Var.resetPeekPosition();
                this.d.setPosition(0);
                this.e.populateFrom(this.d);
                int littleEndianInt = this.d.readLittleEndianInt();
                int i2 = this.e.a;
                if (i2 == 1179011410) {
                    q85Var.skipFully(12);
                    return 0;
                }
                if (i2 != 1414744396 || littleEndianInt != 1769369453) {
                    this.m = q85Var.getPosition() + ((long) this.e.b) + 8;
                    return 0;
                }
                long position2 = q85Var.getPosition();
                this.p = position2;
                this.q = position2 + ((long) this.e.b) + 8;
                if (!this.s) {
                    if (((el0) r80.checkNotNull(this.j)).hasIndex()) {
                        this.h = 4;
                        this.m = this.q;
                        return 0;
                    }
                    this.i.seekMap(new lbe.b(this.k));
                    this.s = true;
                }
                this.m = q85Var.getPosition() + 12;
                this.h = 6;
                return 0;
            case 4:
                q85Var.readFully(this.d.getData(), 0, 8);
                this.d.setPosition(0);
                int littleEndianInt2 = this.d.readLittleEndianInt();
                int littleEndianInt3 = this.d.readLittleEndianInt();
                if (littleEndianInt2 == 829973609) {
                    this.h = 5;
                    this.r = littleEndianInt3;
                } else {
                    this.m = q85Var.getPosition() + ((long) littleEndianInt3);
                }
                return 0;
            case 5:
                o0c o0cVar2 = new o0c(this.r);
                q85Var.readFully(o0cVar2.getData(), 0, this.r);
                parseIdx1Body(o0cVar2);
                this.h = 6;
                this.m = this.p;
                return 0;
            case 6:
                return readMoviChunks(q85Var);
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.m = -1L;
        this.n = null;
        for (gx1 gx1Var : this.l) {
            gx1Var.seekToPosition(j);
        }
        if (j != 0) {
            this.h = 6;
        } else if (this.l.length == 0) {
            this.h = 0;
        } else {
            this.h = 3;
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        q85Var.peekFully(this.d.getData(), 0, 12);
        this.d.setPosition(0);
        if (this.d.readLittleEndianInt() != 1179011410) {
            return false;
        }
        this.d.skipBytes(4);
        return this.d.readLittleEndianInt() == 541677121;
    }

    public dl0(int i, xpf.a aVar) {
        this.g = aVar;
        this.f = (i & 1) == 0;
        this.d = new o0c(12);
        this.e = new c();
        this.i = new axa();
        this.l = new gx1[0];
        this.p = -1L;
        this.q = -1L;
        this.o = -1;
        this.k = ij1.b;
    }
}
