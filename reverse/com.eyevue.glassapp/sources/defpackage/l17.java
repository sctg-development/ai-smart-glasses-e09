package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class l17 implements wp4 {
    public static final String m = "H263Reader";
    public static final int n = 176;
    public static final int o = 178;
    public static final int p = 179;
    public static final int q = 181;
    public static final int r = 182;
    public static final int s = 31;
    public static final int t = -1;
    public static final float[] u = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public static final int v = 0;

    @l1b
    public final h7h a;
    public final String b;

    @l1b
    public final o0c c;
    public final boolean[] d;
    public final a e;

    @l1b
    public final vra f;
    public b g;
    public long h;
    public String i;
    public rgg j;
    public boolean k;
    public long l;

    public static final class a {
        public static final byte[] f = {0, 0, 1};
        public static final int g = 0;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
        public static final int k = 4;
        public boolean a;
        public int b;
        public int c;
        public int d;
        public byte[] e;

        public a(int i2) {
            this.e = new byte[i2];
        }

        public void onData(byte[] bArr, int i2, int i3) {
            if (this.a) {
                int i4 = i3 - i2;
                byte[] bArr2 = this.e;
                int length = bArr2.length;
                int i5 = this.c;
                if (length < i5 + i4) {
                    this.e = Arrays.copyOf(bArr2, (i5 + i4) * 2);
                }
                System.arraycopy(bArr, i2, this.e, this.c, i4);
                this.c += i4;
            }
        }

        public boolean onStartCode(int i2, int i3) {
            int i4 = this.b;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i2 == 179 || i2 == 181) {
                                this.c -= i3;
                                this.a = false;
                                return true;
                            }
                        } else if ((i2 & 240) != 32) {
                            q49.w(l17.m, "Unexpected start code value");
                            reset();
                        } else {
                            this.d = this.c;
                            this.b = 4;
                        }
                    } else if (i2 > 31) {
                        q49.w(l17.m, "Unexpected start code value");
                        reset();
                    } else {
                        this.b = 3;
                    }
                } else if (i2 != 181) {
                    q49.w(l17.m, "Unexpected start code value");
                    reset();
                } else {
                    this.b = 2;
                }
            } else if (i2 == 176) {
                this.b = 1;
                this.a = true;
            }
            byte[] bArr = f;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.a = false;
            this.c = 0;
            this.b = 0;
        }
    }

    public static final class b {
        public static final int i = 1;
        public static final int j = 0;
        public final rgg a;
        public boolean b;
        public boolean c;
        public boolean d;
        public int e;
        public int f;
        public long g;
        public long h;

        public b(rgg rggVar) {
            this.a = rggVar;
        }

        public void onData(byte[] bArr, int i2, int i3) {
            if (this.c) {
                int i4 = this.f;
                int i5 = (i2 + 1) - i4;
                if (i5 >= i3) {
                    this.f = i4 + (i3 - i2);
                } else {
                    this.d = ((bArr[i5] & b15.o7) >> 6) == 0;
                    this.c = false;
                }
            }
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
        public void onDataEnd(long j2, int i2, boolean z) {
            r80.checkState(this.h != ij1.b);
            if (this.e == 182 && z && this.b) {
                this.a.sampleMetadata(this.h, this.d ? 1 : 0, (int) (j2 - this.g), i2, null);
            }
            if (this.e != 179) {
                this.g = j2;
            }
        }

        public void onStartCode(int i2, long j2) {
            this.e = i2;
            this.d = false;
            this.b = i2 == 182 || i2 == 179;
            this.c = i2 == 182;
            this.f = 0;
            this.h = j2;
        }

        public void reset() {
            this.b = false;
            this.c = false;
            this.d = false;
            this.e = -1;
        }
    }

    public l17(String str) {
        this(null, str);
    }

    private static androidx.media3.common.a parseCsdBuffer(a aVar, int i, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.e, aVar.c);
        n0c n0cVar = new n0c(bArrCopyOf);
        n0cVar.skipBytes(i);
        n0cVar.skipBytes(4);
        n0cVar.skipBit();
        n0cVar.skipBits(8);
        if (n0cVar.readBit()) {
            n0cVar.skipBits(4);
            n0cVar.skipBits(3);
        }
        int bits = n0cVar.readBits(4);
        float f = 1.0f;
        if (bits == 15) {
            int bits2 = n0cVar.readBits(8);
            int bits3 = n0cVar.readBits(8);
            if (bits3 == 0) {
                q49.w(m, "Invalid aspect ratio");
            } else {
                f = bits2 / bits3;
            }
        } else {
            float[] fArr = u;
            if (bits < fArr.length) {
                f = fArr[bits];
            } else {
                q49.w(m, "Invalid aspect ratio");
            }
        }
        if (n0cVar.readBit()) {
            n0cVar.skipBits(2);
            n0cVar.skipBits(1);
            if (n0cVar.readBit()) {
                n0cVar.skipBits(15);
                n0cVar.skipBit();
                n0cVar.skipBits(15);
                n0cVar.skipBit();
                n0cVar.skipBits(15);
                n0cVar.skipBit();
                n0cVar.skipBits(3);
                n0cVar.skipBits(11);
                n0cVar.skipBit();
                n0cVar.skipBits(15);
                n0cVar.skipBit();
            }
        }
        if (n0cVar.readBits(2) != 0) {
            q49.w(m, "Unhandled video object layer shape");
        }
        n0cVar.skipBit();
        int bits4 = n0cVar.readBits(16);
        n0cVar.skipBit();
        if (n0cVar.readBit()) {
            if (bits4 == 0) {
                q49.w(m, "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = bits4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                n0cVar.skipBits(i2);
            }
        }
        n0cVar.skipBit();
        int bits5 = n0cVar.readBits(13);
        n0cVar.skipBit();
        int bits6 = n0cVar.readBits(13);
        n0cVar.skipBit();
        n0cVar.skipBit();
        return new androidx.media3.common.a.b().setId(str).setContainerMimeType(str2).setSampleMimeType(hfa.q).setWidth(bits5).setHeight(bits6).setPixelWidthHeightRatio(f).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
    }

    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        r80.checkStateNotNull(this.g);
        r80.checkStateNotNull(this.j);
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        byte[] data = o0cVar.getData();
        this.h += (long) o0cVar.bytesLeft();
        this.j.sampleData(o0cVar, o0cVar.bytesLeft());
        while (true) {
            int iFindNalUnit = wra.findNalUnit(data, position, iLimit, this.d);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i = iFindNalUnit + 3;
            int i2 = o0cVar.getData()[i] & 255;
            int i3 = iFindNalUnit - position;
            int i4 = 0;
            if (!this.k) {
                if (i3 > 0) {
                    this.e.onData(data, position, iFindNalUnit);
                }
                if (this.e.onStartCode(i2, i3 < 0 ? -i3 : 0)) {
                    rgg rggVar = this.j;
                    a aVar = this.e;
                    rggVar.format(parseCsdBuffer(aVar, aVar.d, (String) r80.checkNotNull(this.i), this.b));
                    this.k = true;
                }
            }
            this.g.onData(data, position, iFindNalUnit);
            vra vraVar = this.f;
            if (vraVar != null) {
                if (i3 > 0) {
                    vraVar.appendToNalUnit(data, position, iFindNalUnit);
                } else {
                    i4 = -i3;
                }
                if (this.f.endNalUnit(i4)) {
                    vra vraVar2 = this.f;
                    ((o0c) x8h.castNonNull(this.c)).reset(this.f.d, wra.unescapeStream(vraVar2.d, vraVar2.e));
                    ((h7h) x8h.castNonNull(this.a)).consume(this.l, this.c);
                }
                if (i2 == 178 && o0cVar.getData()[iFindNalUnit + 2] == 1) {
                    this.f.startNalUnit(i2);
                }
            }
            int i5 = iLimit - iFindNalUnit;
            this.g.onDataEnd(this.h - ((long) i5), i5, this.k);
            this.g.onStartCode(i2, this.l);
            position = i;
        }
        if (!this.k) {
            this.e.onData(data, position, iLimit);
        }
        this.g.onData(data, position, iLimit);
        vra vraVar3 = this.f;
        if (vraVar3 != null) {
            vraVar3.appendToNalUnit(data, position, iLimit);
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.i = eVar.getFormatId();
        rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 2);
        this.j = rggVarTrack;
        this.g = new b(rggVarTrack);
        h7h h7hVar = this.a;
        if (h7hVar != null) {
            h7hVar.createTracks(r85Var, eVar);
        }
    }

    @Override // defpackage.wp4
    public void packetFinished(boolean z) {
        r80.checkStateNotNull(this.g);
        if (z) {
            this.g.onDataEnd(this.h, 0, this.k);
            this.g.reset();
        }
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.l = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        wra.clearPrefixFlags(this.d);
        this.e.reset();
        b bVar = this.g;
        if (bVar != null) {
            bVar.reset();
        }
        vra vraVar = this.f;
        if (vraVar != null) {
            vraVar.reset();
        }
        this.h = 0L;
        this.l = ij1.b;
    }

    public l17(@l1b h7h h7hVar, String str) {
        this.a = h7hVar;
        this.b = str;
        this.d = new boolean[4];
        this.e = new a(128);
        this.l = ij1.b;
        if (h7hVar != null) {
            this.f = new vra(178, 128);
            this.c = new o0c();
        } else {
            this.f = null;
            this.c = null;
        }
    }
}
