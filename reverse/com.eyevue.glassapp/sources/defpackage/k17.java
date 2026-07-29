package defpackage;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class k17 implements wp4 {
    public static final int r = 0;
    public static final int s = 179;
    public static final int t = 181;
    public static final int u = 184;
    public static final int v = 178;
    public static final double[] w = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public rgg b;

    @l1b
    public final h7h c;
    public final String d;

    @l1b
    public final o0c e;

    @l1b
    public final vra f;
    public final boolean[] g;
    public final a h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public static final class a {
        public static final byte[] e = {0, 0, 1};
        public boolean a;
        public int b;
        public int c;
        public byte[] d;

        public a(int i) {
            this.d = new byte[i];
        }

        public void onData(byte[] bArr, int i, int i2) {
            if (this.a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i4 = this.b;
                if (length < i4 + i3) {
                    this.d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.d, this.b, i3);
                this.b += i3;
            }
        }

        public boolean onStartCode(int i, int i2) {
            if (this.a) {
                int i3 = this.b - i2;
                this.b = i3;
                if (this.c != 0 || i != 181) {
                    this.a = false;
                    return true;
                }
                this.c = i3;
            } else if (i == 179) {
                this.a = true;
            }
            byte[] bArr = e;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.a = false;
            this.b = 0;
            this.c = 0;
        }
    }

    public k17(String str) {
        this(null, str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c  */
    private static Pair<androidx.media3.common.a, Long> parseCsdBuffer(a aVar, String str, String str2) {
        float f;
        int i;
        float f2;
        int i2;
        long j;
        double[] dArr;
        double d;
        int i3;
        int i4;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.d, aVar.b);
        int i5 = bArrCopyOf[4] & 255;
        byte b = bArrCopyOf[5];
        int i6 = (i5 << 4) | ((b & 255) >> 4);
        int i7 = ((b & 15) << 8) | (bArrCopyOf[6] & 255);
        int i8 = (bArrCopyOf[7] & 240) >> 4;
        if (i8 == 2) {
            f = i7 * 4;
            i = i6 * 3;
        } else {
            if (i8 != 3) {
                if (i8 != 4) {
                    f2 = 1.0f;
                } else {
                    f = i7 * 121;
                    i = i6 * 100;
                }
                androidx.media3.common.a aVarBuild = new androidx.media3.common.a.b().setId(str).setContainerMimeType(str2).setSampleMimeType(hfa.t).setWidth(i6).setHeight(i7).setPixelWidthHeightRatio(f2).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
                i2 = (bArrCopyOf[7] & 15) - 1;
                if (i2 >= 0) {
                    dArr = w;
                    if (i2 < dArr.length) {
                        d = dArr[i2];
                        byte b2 = bArrCopyOf[aVar.c + 9];
                        i3 = (b2 & BuiltinOptions.NonMaxSuppressionV5Options) >> 5;
                        i4 = b2 & 31;
                        if (i3 != i4) {
                            d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    } else {
                        j = 0;
                    }
                } else {
                    j = 0;
                }
                return Pair.create(aVarBuild, Long.valueOf(j));
            }
            f = i7 * 16;
            i = i6 * 9;
        }
        f2 = f / i;
        androidx.media3.common.a aVarBuild2 = new androidx.media3.common.a.b().setId(str).setContainerMimeType(str2).setSampleMimeType(hfa.t).setWidth(i6).setHeight(i7).setPixelWidthHeightRatio(f2).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
        i2 = (bArrCopyOf[7] & 15) - 1;
        if (i2 >= 0) {
            dArr = w;
            if (i2 < dArr.length) {
                d = dArr[i2];
                byte b3 = bArrCopyOf[aVar.c + 9];
                i3 = (b3 & BuiltinOptions.NonMaxSuppressionV5Options) >> 5;
                i4 = b3 & 31;
                if (i3 != i4) {
                    d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                }
                j = (long) (1000000.0d / d);
            } else {
                j = 0;
            }
        } else {
            j = 0;
        }
        return Pair.create(aVarBuild2, Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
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
    @Override // defpackage.wp4
    public void consume(o0c o0cVar) {
        boolean z;
        int i;
        r80.checkStateNotNull(this.b);
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        byte[] data = o0cVar.getData();
        this.i += (long) o0cVar.bytesLeft();
        this.b.sampleData(o0cVar, o0cVar.bytesLeft());
        while (true) {
            int iFindNalUnit = wra.findNalUnit(data, position, iLimit, this.g);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i2 = iFindNalUnit + 3;
            int i3 = o0cVar.getData()[i2] & 255;
            int i4 = iFindNalUnit - position;
            if (!this.k) {
                if (i4 > 0) {
                    this.h.onData(data, position, iFindNalUnit);
                }
                if (this.h.onStartCode(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<androidx.media3.common.a, Long> csdBuffer = parseCsdBuffer(this.h, (String) r80.checkNotNull(this.a), this.d);
                    this.b.format((androidx.media3.common.a) csdBuffer.first);
                    this.l = ((Long) csdBuffer.second).longValue();
                    this.k = true;
                }
            }
            vra vraVar = this.f;
            if (vraVar != null) {
                if (i4 > 0) {
                    vraVar.appendToNalUnit(data, position, iFindNalUnit);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f.endNalUnit(i)) {
                    vra vraVar2 = this.f;
                    ((o0c) x8h.castNonNull(this.e)).reset(this.f.d, wra.unescapeStream(vraVar2.d, vraVar2.e));
                    ((h7h) x8h.castNonNull(this.c)).consume(this.o, this.e);
                }
                if (i3 == 178 && o0cVar.getData()[iFindNalUnit + 2] == 1) {
                    this.f.startNalUnit(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = iLimit - iFindNalUnit;
                if (this.q && this.k) {
                    long j = this.o;
                    if (j != ij1.b) {
                        this.b.sampleMetadata(j, this.p ? 1 : 0, ((int) (this.i - this.n)) - i5, i5, null);
                    }
                }
                if (!this.j || this.q) {
                    this.n = this.i - ((long) i5);
                    long j2 = this.m;
                    if (j2 == ij1.b) {
                        long j3 = this.o;
                        j2 = j3 != ij1.b ? j3 + this.l : -9223372036854775807L;
                    }
                    this.o = j2;
                    this.p = false;
                    this.m = ij1.b;
                    z = true;
                    this.j = true;
                } else {
                    z = true;
                }
                this.q = i3 == 0 ? z : false;
            } else if (i3 == 184) {
                this.p = true;
            }
            position = i2;
        }
        if (!this.k) {
            this.h.onData(data, position, iLimit);
        }
        vra vraVar3 = this.f;
        if (vraVar3 != null) {
            vraVar3.appendToNalUnit(data, position, iLimit);
        }
    }

    @Override // defpackage.wp4
    public void createTracks(r85 r85Var, gtg.e eVar) {
        eVar.generateNewId();
        this.a = eVar.getFormatId();
        this.b = r85Var.track(eVar.getTrackId(), 2);
        h7h h7hVar = this.c;
        if (h7hVar != null) {
            h7hVar.createTracks(r85Var, eVar);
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
    @Override // defpackage.wp4
    public void packetFinished(boolean z) {
        r80.checkStateNotNull(this.b);
        if (z) {
            boolean z2 = this.p;
            this.b.sampleMetadata(this.o, z2 ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // defpackage.wp4
    public void packetStarted(long j, int i) {
        this.m = j;
    }

    @Override // defpackage.wp4
    public void seek() {
        wra.clearPrefixFlags(this.g);
        this.h.reset();
        vra vraVar = this.f;
        if (vraVar != null) {
            vraVar.reset();
        }
        this.i = 0L;
        this.j = false;
        this.m = ij1.b;
        this.o = ij1.b;
    }

    public k17(@l1b h7h h7hVar, String str) {
        this.c = h7hVar;
        this.d = str;
        this.g = new boolean[4];
        this.h = new a(128);
        if (h7hVar != null) {
            this.f = new vra(178, 128);
            this.e = new o0c();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = ij1.b;
        this.o = ij1.b;
    }
}
