package defpackage;

import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class n17 implements wp4 {
    public final dce a;
    public final String b;
    public String c;
    public rgg d;
    public a e;
    public boolean f;
    public long m;
    public final boolean[] g = new boolean[3];
    public final vra h = new vra(32, 128);
    public final vra i = new vra(33, 128);
    public final vra j = new vra(34, 128);
    public final vra k = new vra(39, 128);
    public final vra l = new vra(40, 128);
    public long n = ij1.b;
    public final o0c o = new o0c();

    public static final class a {
        public static final int n = 2;
        public final rgg a;
        public long b;
        public boolean c;
        public int d;
        public long e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public long k;
        public long l;
        public boolean m;

        public a(rgg rggVar) {
            this.a = rggVar;
        }

        private static boolean isPrefixNalUnit(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        private static boolean isVclBodyNalUnit(int i) {
            return i < 32 || i == 40;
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
            long j = this.l;
            if (j != ij1.b) {
                long j2 = this.b;
                long j3 = this.k;
                if (j2 == j3) {
                    return;
                }
                boolean z = this.m;
                this.a.sampleMetadata(j, z ? 1 : 0, (int) (j2 - j3), i, null);
            }
        }

        public void endNalUnit(long j, int i, boolean z) {
            if (this.j && this.g) {
                this.m = this.c;
                this.j = false;
            } else if (this.h || this.g) {
                if (z && this.i) {
                    outputSample(i + ((int) (j - this.b)));
                }
                this.k = this.b;
                this.l = this.e;
                this.m = this.c;
                this.i = true;
            }
        }

        public void readNalUnitData(byte[] bArr, int i, int i2) {
            if (this.f) {
                int i3 = this.d;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.d = i3 + (i2 - i);
                } else {
                    this.g = (bArr[i4] & 128) != 0;
                    this.f = false;
                }
            }
        }

        public void reset() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void startNalUnit(long j, int i, int i2, long j2, boolean z) {
            this.g = false;
            this.h = false;
            this.e = j2;
            this.d = 0;
            this.b = j;
            if (!isVclBodyNalUnit(i2)) {
                if (this.i && !this.j) {
                    if (z) {
                        outputSample(i);
                    }
                    this.i = false;
                }
                if (isPrefixNalUnit(i2)) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            boolean z2 = i2 >= 16 && i2 <= 21;
            this.c = z2;
            this.f = z2 || i2 <= 9;
        }
    }

    public n17(dce dceVar, String str) {
        this.a = dceVar;
        this.b = str;
    }

    @su4({"output", "sampleReader"})
    private void assertTracksCreated() {
        r80.checkStateNotNull(this.d);
        x8h.castNonNull(this.e);
    }

    @wmd({"output", "sampleReader"})
    private void endNalUnit(long j, int i, int i2, long j2) {
        this.e.endNalUnit(j, i, this.f);
        if (!this.f) {
            this.h.endNalUnit(i2);
            this.i.endNalUnit(i2);
            this.j.endNalUnit(i2);
            if (this.h.isCompleted() && this.i.isCompleted() && this.j.isCompleted()) {
                androidx.media3.common.a mediaFormat = parseMediaFormat(this.c, this.h, this.i, this.j, this.b);
                this.d.format(mediaFormat);
                bqc.checkState(mediaFormat.q != -1);
                this.a.setReorderingQueueSize(mediaFormat.q);
                this.f = true;
            }
        }
        if (this.k.endNalUnit(i2)) {
            vra vraVar = this.k;
            this.o.reset(this.k.d, wra.unescapeStream(vraVar.d, vraVar.e));
            this.o.skipBytes(5);
            this.a.consume(j2, this.o);
        }
        if (this.l.endNalUnit(i2)) {
            vra vraVar2 = this.l;
            this.o.reset(this.l.d, wra.unescapeStream(vraVar2.d, vraVar2.e));
            this.o.skipBytes(5);
            this.a.consume(j2, this.o);
        }
    }

    @wmd({"sampleReader"})
    private void nalUnitData(byte[] bArr, int i, int i2) {
        this.e.readNalUnitData(bArr, i, i2);
        if (!this.f) {
            this.h.appendToNalUnit(bArr, i, i2);
            this.i.appendToNalUnit(bArr, i, i2);
            this.j.appendToNalUnit(bArr, i, i2);
        }
        this.k.appendToNalUnit(bArr, i, i2);
        this.l.appendToNalUnit(bArr, i, i2);
    }

    private static androidx.media3.common.a parseMediaFormat(@l1b String str, vra vraVar, vra vraVar2, vra vraVar3, String str2) {
        int i = vraVar.e;
        byte[] bArr = new byte[vraVar2.e + i + vraVar3.e];
        System.arraycopy(vraVar.d, 0, bArr, 0, i);
        System.arraycopy(vraVar2.d, 0, bArr, vraVar.e, vraVar2.e);
        System.arraycopy(vraVar3.d, 0, bArr, vraVar.e + vraVar2.e, vraVar3.e);
        wra.h h265SpsNalUnit = wra.parseH265SpsNalUnit(vraVar2.d, 3, vraVar2.e, null);
        wra.c cVar = h265SpsNalUnit.c;
        return new androidx.media3.common.a.b().setId(str).setContainerMimeType(str2).setSampleMimeType(hfa.l).setCodecs(cVar != null ? m42.buildHevcCodecString(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f) : null).setWidth(h265SpsNalUnit.h).setHeight(h265SpsNalUnit.i).setDecodedWidth(h265SpsNalUnit.j).setDecodedHeight(h265SpsNalUnit.k).setColorInfo(new l92.b().setColorSpace(h265SpsNalUnit.n).setColorRange(h265SpsNalUnit.o).setColorTransfer(h265SpsNalUnit.p).setLumaBitdepth(h265SpsNalUnit.e + 8).setChromaBitdepth(h265SpsNalUnit.f + 8).build()).setPixelWidthHeightRatio(h265SpsNalUnit.l).setMaxNumReorderSamples(h265SpsNalUnit.m).setMaxSubLayers(h265SpsNalUnit.b + 1).setInitializationData(Collections.singletonList(bArr)).build();
    }

    @wmd({"sampleReader"})
    private void startNalUnit(long j, int i, int i2, long j2) {
        this.e.startNalUnit(j, i, i2, j2, this.f);
        if (!this.f) {
            this.h.startNalUnit(i2);
            this.i.startNalUnit(i2);
            this.j.startNalUnit(i2);
        }
        this.k.startNalUnit(i2);
        this.l.startNalUnit(i2);
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        int i;
        assertTracksCreated();
        while (o0cVar.bytesLeft() > 0) {
            int position = o0cVar.getPosition();
            int iLimit = o0cVar.limit();
            byte[] data = o0cVar.getData();
            this.m += (long) o0cVar.bytesLeft();
            this.d.sampleData(o0cVar, o0cVar.bytesLeft());
            while (position < iLimit) {
                int iFindNalUnit = wra.findNalUnit(data, position, iLimit, this.g);
                if (iFindNalUnit == iLimit) {
                    nalUnitData(data, position, iLimit);
                    return;
                }
                int h265NalUnitType = wra.getH265NalUnitType(data, iFindNalUnit);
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
                long j = this.m - ((long) i5);
                endNalUnit(j, i5, i4 < 0 ? -i4 : 0, this.n);
                startNalUnit(j, i5, h265NalUnitType, this.n);
                position = i2 + i3;
            }
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.c = eVar.getFormatId();
        rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 2);
        this.d = rggVarTrack;
        this.e = new a(rggVarTrack);
        this.a.createTracks(r85Var, eVar);
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z) {
        assertTracksCreated();
        if (z) {
            this.a.flush();
            endNalUnit(this.m, 0, 0, this.n);
            startNalUnit(this.m, 0, 48, this.n);
        }
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.n = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        this.m = 0L;
        this.n = ij1.b;
        wra.clearPrefixFlags(this.g);
        this.h.reset();
        this.i.reset();
        this.j.reset();
        this.k.reset();
        this.l.reset();
        this.a.clear();
        a aVar = this.e;
        if (aVar != null) {
            aVar.reset();
        }
    }
}
