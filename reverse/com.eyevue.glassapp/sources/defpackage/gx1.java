package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class gx1 {
    public static final int o = 512;
    public static final int p = 1667497984;
    public static final int q = 1650720768;
    public static final int r = 1651965952;
    public final fl0 a;
    public final rgg b;
    public final int c;
    public final int d;
    public final long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public long[] m;
    public int[] n;

    public gx1(int i, fl0 fl0Var, rgg rggVar) {
        this.a = fl0Var;
        int trackType = fl0Var.getTrackType();
        boolean z = true;
        if (trackType != 1 && trackType != 2) {
            z = false;
        }
        r80.checkArgument(z);
        this.c = getChunkIdFourCc(i, trackType == 2 ? p : r);
        this.e = fl0Var.getDurationUs();
        this.b = rggVar;
        this.d = trackType == 2 ? getChunkIdFourCc(i, q) : -1;
        this.l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f = fl0Var.e;
    }

    private static int getChunkIdFourCc(int i, int i2) {
        return (((i % 10) + 48) << 8) | ((i / 10) + 48) | i2;
    }

    private long getChunkTimestampUs(int i) {
        return (this.e * ((long) i)) / ((long) this.f);
    }

    private nbe getSeekPoint(int i) {
        return new nbe(((long) this.n[i]) * getFrameDurationUs(), this.m[i]);
    }

    public void advanceCurrentChunk() {
        this.i++;
    }

    public void appendIndexChunk(long j, boolean z) {
        if (this.l == -1) {
            this.l = j;
        }
        if (z) {
            if (this.k == this.n.length) {
                long[] jArr = this.m;
                this.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.n;
                this.n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.m;
            int i = this.k;
            jArr2[i] = j;
            this.n[i] = this.j;
            this.k = i + 1;
        }
        this.j++;
    }

    public void commitIndex() {
        int i;
        this.m = Arrays.copyOf(this.m, this.k);
        this.n = Arrays.copyOf(this.n, this.k);
        if (!isAudio() || this.a.g == 0 || (i = this.k) <= 0) {
            return;
        }
        this.f = i;
    }

    public long getCurrentChunkTimestampUs() {
        return getChunkTimestampUs(this.i);
    }

    public long getFrameDurationUs() {
        return getChunkTimestampUs(1);
    }

    public lbe.a getSeekPoints(long j) {
        if (this.k == 0) {
            return new lbe.a(new nbe(0L, this.l));
        }
        int frameDurationUs = (int) (j / getFrameDurationUs());
        int iBinarySearchFloor = x8h.binarySearchFloor(this.n, frameDurationUs, true, true);
        if (this.n[iBinarySearchFloor] == frameDurationUs) {
            return new lbe.a(getSeekPoint(iBinarySearchFloor));
        }
        nbe seekPoint = getSeekPoint(iBinarySearchFloor);
        int i = iBinarySearchFloor + 1;
        return i < this.m.length ? new lbe.a(seekPoint, getSeekPoint(i)) : new lbe.a(seekPoint);
    }

    public boolean handlesChunkId(int i) {
        return this.c == i || this.d == i;
    }

    public boolean isAudio() {
        return (this.c & r) == 1651965952;
    }

    public boolean isCurrentFrameAKeyFrame() {
        return Arrays.binarySearch(this.n, this.i) >= 0;
    }

    public boolean isVideo() {
        return (this.c & p) == 1667497984;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean onChunkData(q85 q85Var) throws IOException {
        int i = this.h;
        int iSampleData = i - this.b.sampleData((eg3) q85Var, i, false);
        this.h = iSampleData;
        boolean z = iSampleData == 0;
        if (z) {
            if (this.g > 0) {
                this.b.sampleMetadata(getCurrentChunkTimestampUs(), isCurrentFrameAKeyFrame() ? 1 : 0, this.g, 0, null);
            }
            advanceCurrentChunk();
        }
        return z;
    }

    public void onChunkStart(int i) {
        this.g = i;
        this.h = i;
    }

    public void seekToPosition(long j) {
        if (this.k == 0) {
            this.i = 0;
        } else {
            this.i = this.n[x8h.binarySearchFloor(this.m, j, true, true)];
        }
    }
}
