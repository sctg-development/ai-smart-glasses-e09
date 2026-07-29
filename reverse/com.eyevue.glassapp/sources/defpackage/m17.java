package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class m17 implements wp4 {
    public final dce a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public long h;
    public String j;
    public rgg k;
    public b l;
    public boolean m;
    public boolean o;
    public final boolean[] i = new boolean[3];
    public final vra e = new vra(7, 128);
    public final vra f = new vra(8, 128);
    public final vra g = new vra(6, 128);
    public long n = ij1.b;
    public final o0c p = new o0c();

    public static final class b {
        public static final int t = 128;
        public final rgg a;
        public final boolean b;
        public final boolean c;
        public final SparseArray<wra.m> d = new SparseArray<>();
        public final SparseArray<wra.l> e = new SparseArray<>();
        public final p0c f;
        public byte[] g;
        public int h;
        public int i;
        public long j;
        public boolean k;
        public long l;
        public a m;
        public a n;
        public boolean o;
        public long p;
        public long q;
        public boolean r;
        public boolean s;

        public static final class a {
            public static final int q = 2;
            public static final int r = 7;
            public boolean a;
            public boolean b;

            @l1b
            public wra.m c;
            public int d;
            public int e;
            public int f;
            public int g;
            public boolean h;
            public boolean i;
            public boolean j;
            public boolean k;
            public int l;
            public int m;
            public int n;
            public int o;
            public int p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean isFirstVclNalUnitOfPicture(a aVar) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.a) {
                    return false;
                }
                if (!aVar.a) {
                    return true;
                }
                wra.m mVar = (wra.m) r80.checkStateNotNull(this.c);
                wra.m mVar2 = (wra.m) r80.checkStateNotNull(aVar.c);
                return (this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && (!this.i || !aVar.i || this.j == aVar.j) && (((i = this.d) == (i2 = aVar.d) || (i != 0 && i2 != 0)) && (((i3 = mVar.n) != 0 || mVar2.n != 0 || (this.m == aVar.m && this.n == aVar.n)) && ((i3 != 1 || mVar2.n != 1 || (this.o == aVar.o && this.p == aVar.p)) && (z = this.k) == aVar.k && (!z || this.l == aVar.l))))) ? false : true;
            }

            public void clear() {
                this.b = false;
                this.a = false;
            }

            public boolean isISlice() {
                int i;
                return this.b && ((i = this.e) == 7 || i == 2);
            }

            public void setAll(wra.m mVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.c = mVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.o = i8;
                this.p = i9;
                this.a = true;
                this.b = true;
            }

            public void setSliceType(int i) {
                this.e = i;
                this.b = true;
            }
        }

        public b(rgg rggVar, boolean z, boolean z2) {
            this.a = rggVar;
            this.b = z;
            this.c = z2;
            this.m = new a();
            this.n = new a();
            byte[] bArr = new byte[128];
            this.g = bArr;
            this.f = new p0c(bArr, 0, 0);
            reset();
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
        private void outputSample(int i) {
            long j = this.q;
            if (j != ij1.b) {
                long j2 = this.j;
                long j3 = this.p;
                if (j2 == j3) {
                    return;
                }
                boolean z = this.r;
                this.a.sampleMetadata(j, z ? 1 : 0, (int) (j2 - j3), i, null);
            }
        }

        private void setSampleIsKeyframe() {
            boolean zIsISlice = this.b ? this.n.isISlice() : this.s;
            boolean z = this.r;
            int i = this.i;
            boolean z2 = true;
            if (i != 5 && (!zIsISlice || i != 1)) {
                z2 = false;
            }
            this.r = z | z2;
        }

        /* JADX WARN: Code duplicated, block: B:53:0x0100  */
        /* JADX WARN: Code duplicated, block: B:54:0x0103  */
        /* JADX WARN: Code duplicated, block: B:56:0x0107  */
        /* JADX WARN: Code duplicated, block: B:58:0x010f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x0110  */
        /* JADX WARN: Code duplicated, block: B:60:0x0119  */
        /* JADX WARN: Code duplicated, block: B:63:0x011f  */
        /* JADX WARN: Code duplicated, block: B:65:0x0129 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x012a  */
        /* JADX WARN: Code duplicated, block: B:76:0x0157  */
        public void appendToNalUnit(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean bit;
            boolean z3;
            int unsignedExpGolombCodedInt;
            int i3;
            int i4;
            int signedExpGolombCodedInt;
            int i5;
            int signedExpGolombCodedInt2;
            int bits;
            if (this.k) {
                int i6 = i2 - i;
                byte[] bArr2 = this.g;
                int length = bArr2.length;
                int i7 = this.h;
                if (length < i7 + i6) {
                    this.g = Arrays.copyOf(bArr2, (i7 + i6) * 2);
                }
                System.arraycopy(bArr, i, this.g, this.h, i6);
                int i8 = this.h + i6;
                this.h = i8;
                this.f.reset(this.g, 0, i8);
                if (this.f.canReadBits(8)) {
                    this.f.skipBit();
                    int bits2 = this.f.readBits(2);
                    this.f.skipBits(5);
                    if (this.f.canReadExpGolombCodedNum()) {
                        this.f.readUnsignedExpGolombCodedInt();
                        if (this.f.canReadExpGolombCodedNum()) {
                            int unsignedExpGolombCodedInt2 = this.f.readUnsignedExpGolombCodedInt();
                            if (!this.c) {
                                this.k = false;
                                this.n.setSliceType(unsignedExpGolombCodedInt2);
                                return;
                            }
                            if (this.f.canReadExpGolombCodedNum()) {
                                int unsignedExpGolombCodedInt3 = this.f.readUnsignedExpGolombCodedInt();
                                if (this.e.indexOfKey(unsignedExpGolombCodedInt3) < 0) {
                                    this.k = false;
                                    return;
                                }
                                wra.l lVar = this.e.get(unsignedExpGolombCodedInt3);
                                wra.m mVar = this.d.get(lVar.b);
                                if (mVar.k) {
                                    if (!this.f.canReadBits(2)) {
                                        return;
                                    } else {
                                        this.f.skipBits(2);
                                    }
                                }
                                if (this.f.canReadBits(mVar.m)) {
                                    int bits3 = this.f.readBits(mVar.m);
                                    if (!mVar.l) {
                                        if (this.f.canReadBits(1)) {
                                            boolean bit2 = this.f.readBit();
                                            if (!bit2) {
                                                z = bit2;
                                                z2 = false;
                                            } else {
                                                if (!this.f.canReadBits(1)) {
                                                    return;
                                                }
                                                z = bit2;
                                                z2 = true;
                                                bit = this.f.readBit();
                                            }
                                            if (this.i == 5) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                unsignedExpGolombCodedInt = 0;
                                            } else if (!this.f.canReadExpGolombCodedNum()) {
                                                return;
                                            } else {
                                                unsignedExpGolombCodedInt = this.f.readUnsignedExpGolombCodedInt();
                                            }
                                            i3 = mVar.n;
                                            if (i3 != 0) {
                                                if (this.f.canReadBits(mVar.o)) {
                                                    bits = this.f.readBits(mVar.o);
                                                    if (lVar.c || z) {
                                                        i4 = bits;
                                                        signedExpGolombCodedInt = 0;
                                                    } else {
                                                        if (!this.f.canReadExpGolombCodedNum()) {
                                                            return;
                                                        }
                                                        signedExpGolombCodedInt = this.f.readSignedExpGolombCodedInt();
                                                        i4 = bits;
                                                        i5 = 0;
                                                    }
                                                    signedExpGolombCodedInt2 = i5;
                                                    this.n.setAll(mVar, bits2, unsignedExpGolombCodedInt2, bits3, unsignedExpGolombCodedInt3, z, z2, bit, z3, unsignedExpGolombCodedInt, i4, signedExpGolombCodedInt, i5, signedExpGolombCodedInt2);
                                                    this.k = false;
                                                }
                                                return;
                                            }
                                            if (i3 == 1 || mVar.p) {
                                                i4 = 0;
                                                signedExpGolombCodedInt = 0;
                                            } else {
                                                if (!this.f.canReadExpGolombCodedNum()) {
                                                    return;
                                                }
                                                int signedExpGolombCodedInt3 = this.f.readSignedExpGolombCodedInt();
                                                if (!lVar.c || z) {
                                                    i5 = signedExpGolombCodedInt3;
                                                    i4 = 0;
                                                    signedExpGolombCodedInt = 0;
                                                    signedExpGolombCodedInt2 = 0;
                                                } else {
                                                    if (!this.f.canReadExpGolombCodedNum()) {
                                                        return;
                                                    }
                                                    signedExpGolombCodedInt2 = this.f.readSignedExpGolombCodedInt();
                                                    i5 = signedExpGolombCodedInt3;
                                                    i4 = 0;
                                                    signedExpGolombCodedInt = 0;
                                                }
                                            }
                                            this.n.setAll(mVar, bits2, unsignedExpGolombCodedInt2, bits3, unsignedExpGolombCodedInt3, z, z2, bit, z3, unsignedExpGolombCodedInt, i4, signedExpGolombCodedInt, i5, signedExpGolombCodedInt2);
                                            this.k = false;
                                            i5 = signedExpGolombCodedInt;
                                            signedExpGolombCodedInt2 = i5;
                                            this.n.setAll(mVar, bits2, unsignedExpGolombCodedInt2, bits3, unsignedExpGolombCodedInt3, z, z2, bit, z3, unsignedExpGolombCodedInt, i4, signedExpGolombCodedInt, i5, signedExpGolombCodedInt2);
                                            this.k = false;
                                        }
                                        return;
                                    }
                                    z = false;
                                    z2 = false;
                                    bit = z2;
                                    if (this.i == 5) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        unsignedExpGolombCodedInt = 0;
                                    } else if (!this.f.canReadExpGolombCodedNum()) {
                                        return;
                                    } else {
                                        unsignedExpGolombCodedInt = this.f.readUnsignedExpGolombCodedInt();
                                    }
                                    i3 = mVar.n;
                                    if (i3 != 0) {
                                        if (i3 == 1) {
                                        }
                                        i4 = 0;
                                        signedExpGolombCodedInt = 0;
                                    } else {
                                        if (this.f.canReadBits(mVar.o)) {
                                            return;
                                        }
                                        bits = this.f.readBits(mVar.o);
                                        if (lVar.c) {
                                        }
                                        i4 = bits;
                                        signedExpGolombCodedInt = 0;
                                    }
                                    i5 = signedExpGolombCodedInt;
                                    signedExpGolombCodedInt2 = i5;
                                    this.n.setAll(mVar, bits2, unsignedExpGolombCodedInt2, bits3, unsignedExpGolombCodedInt3, z, z2, bit, z3, unsignedExpGolombCodedInt, i4, signedExpGolombCodedInt, i5, signedExpGolombCodedInt2);
                                    this.k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean endNalUnit(long j, int i, boolean z) {
            if (this.i == 9 || (this.c && this.n.isFirstVclNalUnitOfPicture(this.m))) {
                if (z && this.o) {
                    outputSample(i + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            setSampleIsKeyframe();
            this.i = 24;
            return this.r;
        }

        public boolean needsSpsPps() {
            return this.c;
        }

        public void putPps(wra.l lVar) {
            this.e.append(lVar.a, lVar);
        }

        public void putSps(wra.m mVar) {
            this.d.append(mVar.d, mVar);
        }

        public void reset() {
            this.k = false;
            this.o = false;
            this.n.clear();
        }

        public void startNalUnit(long j, int i, long j2, boolean z) {
            this.i = i;
            this.l = j2;
            this.j = j;
            this.s = z;
            if (!this.b || i != 1) {
                if (!this.c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            aVar.clear();
            this.h = 0;
            this.k = true;
        }
    }

    public m17(dce dceVar, boolean z, boolean z2, String str) {
        this.a = dceVar;
        this.b = z;
        this.c = z2;
        this.d = str;
    }

    @su4({"output", "sampleReader"})
    private void assertTracksCreated() {
        r80.checkStateNotNull(this.k);
        x8h.castNonNull(this.l);
    }

    @wmd({"output", "sampleReader"})
    private void endNalUnit(long j, int i, int i2, long j2) {
        if (!this.m || this.l.needsSpsPps()) {
            this.e.endNalUnit(i2);
            this.f.endNalUnit(i2);
            if (this.m) {
                if (this.e.isCompleted()) {
                    vra vraVar = this.e;
                    wra.m spsNalUnit = wra.parseSpsNalUnit(vraVar.d, 3, vraVar.e);
                    this.a.setReorderingQueueSize(spsNalUnit.t);
                    this.l.putSps(spsNalUnit);
                    this.e.reset();
                } else if (this.f.isCompleted()) {
                    vra vraVar2 = this.f;
                    this.l.putPps(wra.parsePpsNalUnit(vraVar2.d, 3, vraVar2.e));
                    this.f.reset();
                }
            } else if (this.e.isCompleted() && this.f.isCompleted()) {
                ArrayList arrayList = new ArrayList();
                vra vraVar3 = this.e;
                arrayList.add(Arrays.copyOf(vraVar3.d, vraVar3.e));
                vra vraVar4 = this.f;
                arrayList.add(Arrays.copyOf(vraVar4.d, vraVar4.e));
                vra vraVar5 = this.e;
                wra.m spsNalUnit2 = wra.parseSpsNalUnit(vraVar5.d, 3, vraVar5.e);
                vra vraVar6 = this.f;
                wra.l ppsNalUnit = wra.parsePpsNalUnit(vraVar6.d, 3, vraVar6.e);
                this.k.format(new androidx.media3.common.a.b().setId(this.j).setContainerMimeType(this.d).setSampleMimeType(hfa.j).setCodecs(m42.buildAvcCodecString(spsNalUnit2.a, spsNalUnit2.b, spsNalUnit2.c)).setWidth(spsNalUnit2.f).setHeight(spsNalUnit2.g).setColorInfo(new l92.b().setColorSpace(spsNalUnit2.q).setColorRange(spsNalUnit2.r).setColorTransfer(spsNalUnit2.s).setLumaBitdepth(spsNalUnit2.i + 8).setChromaBitdepth(spsNalUnit2.j + 8).build()).setPixelWidthHeightRatio(spsNalUnit2.h).setInitializationData(arrayList).setMaxNumReorderSamples(spsNalUnit2.t).build());
                this.m = true;
                this.a.setReorderingQueueSize(spsNalUnit2.t);
                this.l.putSps(spsNalUnit2);
                this.l.putPps(ppsNalUnit);
                this.e.reset();
                this.f.reset();
            }
        }
        if (this.g.endNalUnit(i2)) {
            vra vraVar7 = this.g;
            this.p.reset(this.g.d, wra.unescapeStream(vraVar7.d, vraVar7.e));
            this.p.setPosition(4);
            this.a.consume(j2, this.p);
        }
        if (this.l.endNalUnit(j, i, this.m)) {
            this.o = false;
        }
    }

    @wmd({"sampleReader"})
    private void nalUnitData(byte[] bArr, int i, int i2) {
        if (!this.m || this.l.needsSpsPps()) {
            this.e.appendToNalUnit(bArr, i, i2);
            this.f.appendToNalUnit(bArr, i, i2);
        }
        this.g.appendToNalUnit(bArr, i, i2);
        this.l.appendToNalUnit(bArr, i, i2);
    }

    @wmd({"sampleReader"})
    private void startNalUnit(long j, int i, long j2) {
        if (!this.m || this.l.needsSpsPps()) {
            this.e.startNalUnit(i);
            this.f.startNalUnit(i);
        }
        this.g.startNalUnit(i);
        this.l.startNalUnit(j, i, j2, this.o);
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        int i;
        assertTracksCreated();
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        byte[] data = o0cVar.getData();
        this.h += (long) o0cVar.bytesLeft();
        this.k.sampleData(o0cVar, o0cVar.bytesLeft());
        while (true) {
            int iFindNalUnit = wra.findNalUnit(data, position, iLimit, this.i);
            if (iFindNalUnit == iLimit) {
                nalUnitData(data, position, iLimit);
                return;
            }
            int nalUnitType = wra.getNalUnitType(data, iFindNalUnit);
            if (iFindNalUnit <= 0 || data[iFindNalUnit - 1] != 0) {
                i = 3;
            } else {
                iFindNalUnit--;
                i = 4;
            }
            int i2 = iFindNalUnit;
            int i3 = i;
            int i4 = i2 - position;
            if (i4 > 0) {
                nalUnitData(data, position, i2);
            }
            int i5 = iLimit - i2;
            long j = this.h - ((long) i5);
            endNalUnit(j, i5, i4 < 0 ? -i4 : 0, this.n);
            startNalUnit(j, nalUnitType, this.n);
            position = i2 + i3;
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.j = eVar.getFormatId();
        rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 2);
        this.k = rggVarTrack;
        this.l = new b(rggVarTrack, this.b, this.c);
        this.a.createTracks(r85Var, eVar);
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z) {
        assertTracksCreated();
        if (z) {
            this.a.flush();
            endNalUnit(this.h, 0, 0, this.n);
            startNalUnit(this.h, 9, this.n);
            endNalUnit(this.h, 0, 0, this.n);
        }
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.n = j;
        this.o |= (i & 2) != 0;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.h = 0L;
        this.o = false;
        this.n = ij1.b;
        wra.clearPrefixFlags(this.i);
        this.e.reset();
        this.f.reset();
        this.g.reset();
        this.a.clear();
        b bVar = this.l;
        if (bVar != null) {
            bVar.reset();
        }
    }
}
