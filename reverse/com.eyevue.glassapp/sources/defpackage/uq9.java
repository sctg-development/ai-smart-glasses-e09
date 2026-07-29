package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class uq9 implements p85 {
    public static final String A0 = "V_MPEGH/ISO/HEVC";
    public static final int A1 = 165;
    public static final int A2 = 30325;
    public static final String B0 = "V_MS/VFW/FOURCC";
    public static final int B1 = 251;
    public static final int B2 = 21432;
    public static final String C0 = "V_THEORA";
    public static final int C1 = 374648427;
    public static final int C2 = 21936;
    public static final String D0 = "A_VORBIS";
    public static final int D1 = 174;
    public static final int D2 = 21945;
    public static final String E0 = "A_OPUS";
    public static final int E1 = 215;
    public static final int E2 = 21938;
    public static final String F0 = "A_AAC";
    public static final int F1 = 131;
    public static final int F2 = 21946;
    public static final String G0 = "A_MPEG/L2";
    public static final int G1 = 136;
    public static final int G2 = 21947;
    public static final String H0 = "A_MPEG/L3";
    public static final int H1 = 21930;
    public static final int H2 = 21948;
    public static final String I0 = "A_AC3";
    public static final int I1 = 2352003;
    public static final int I2 = 21949;
    public static final String J0 = "A_EAC3";
    public static final int J1 = 21998;
    public static final int J2 = 21968;
    public static final String K0 = "A_TRUEHD";
    public static final int K1 = 16868;
    public static final int K2 = 21969;
    public static final String L0 = "A_DTS";
    public static final int L1 = 16871;
    public static final int L2 = 21970;
    public static final String M0 = "A_DTS/EXPRESS";
    public static final int M1 = 16877;
    public static final int M2 = 21971;
    public static final String N0 = "A_DTS/LOSSLESS";
    public static final int N1 = 21358;
    public static final int N2 = 21972;
    public static final String O0 = "A_FLAC";
    public static final int O1 = 134;
    public static final int O2 = 21973;
    public static final String P0 = "A_MS/ACM";
    public static final int P1 = 25506;
    public static final int P2 = 21974;
    public static final String Q0 = "A_PCM/INT/LIT";
    public static final int Q1 = 22186;
    public static final int Q2 = 21975;
    public static final String R0 = "A_PCM/INT/BIG";
    public static final int R1 = 22203;
    public static final int R2 = 21976;
    public static final String S0 = "A_PCM/FLOAT/IEEE";
    public static final int S1 = 30114;
    public static final int S2 = 21977;
    public static final String T0 = "S_TEXT/UTF8";
    public static final int T1 = 224;
    public static final int T2 = 21978;
    public static final String U0 = "S_TEXT/ASS";
    public static final int U1 = 176;
    public static final int U2 = 4;
    public static final String V0 = "S_TEXT/SSA";
    public static final int V1 = 186;
    public static final int V2 = 1685480259;
    public static final String W0 = "S_TEXT/WEBVTT";
    public static final int W1 = 21680;
    public static final int W2 = 1685485123;
    public static final String X0 = "S_VOBSUB";
    public static final int X1 = 21690;
    public static final int X2 = 0;
    public static final String Y0 = "S_HDMV/PGS";
    public static final int Y1 = 21682;
    public static final int Y2 = 1;
    public static final String Z0 = "S_DVBSUB";
    public static final int Z1 = 225;
    public static final int Z2 = 2;
    public static final int a1 = 8192;
    public static final int a2 = 159;
    public static final int a3 = 3;
    public static final int b1 = 5760;
    public static final int b2 = 25188;
    public static final int b3 = 1482049860;
    public static final int c1 = 8;
    public static final int c2 = 181;
    public static final int c3 = 859189832;
    public static final int d1 = 2;
    public static final int d2 = 28032;
    public static final int d3 = 826496599;
    public static final int e1 = 440786851;
    public static final int e2 = 25152;
    public static final int f1 = 17143;
    public static final int f2 = 20529;
    public static final int f3 = 19;
    public static final int g1 = 17026;
    public static final int g2 = 20530;
    public static final long g3 = 1000;
    public static final int h1 = 17029;
    public static final int h2 = 20532;
    public static final String h3 = "%02d:%02d:%02d,%03d";
    public static final int i0 = 1;
    public static final int i1 = 408125543;
    public static final int i2 = 16980;
    public static final int j0 = 2;
    public static final int j1 = 357149030;
    public static final int j2 = 16981;
    public static final int k1 = 290298740;
    public static final int k2 = 20533;
    public static final int k3 = 21;
    public static final String l0 = "MatroskaExtractor";
    public static final int l1 = 19899;
    public static final int l2 = 18401;
    public static final long l3 = 10000;
    public static final int m0 = -1;
    public static final int m1 = 21419;
    public static final int m2 = 18402;
    public static final String m3 = "%01d:%02d:%02d:%02d";
    public static final int n0 = 0;
    public static final int n1 = 21420;
    public static final int n2 = 18407;
    public static final int o0 = 1;
    public static final int o1 = 357149030;
    public static final int o2 = 18408;
    public static final int o3 = 25;
    public static final int p0 = 2;
    public static final int p1 = 2807729;
    public static final int p2 = 475249515;
    public static final long p3 = 1000;
    public static final String q0 = "matroska";
    public static final int q1 = 17545;
    public static final int q2 = 187;
    public static final String q3 = "%02d:%02d:%02d.%03d";
    public static final String r0 = "webm";
    public static final int r1 = 524531317;
    public static final int r2 = 179;
    public static final int r3 = 18;
    public static final String s0 = "V_VP8";
    public static final int s1 = 231;
    public static final int s2 = 183;
    public static final int s3 = 65534;
    public static final String t0 = "V_VP9";
    public static final int t1 = 163;
    public static final int t2 = 241;
    public static final int t3 = 1;
    public static final String u0 = "V_AV1";
    public static final int u1 = 160;
    public static final int u2 = 2274716;
    public static final String v0 = "V_MPEG2";
    public static final int v1 = 161;
    public static final int v2 = 30320;
    public static final Map<String, Integer> v3;
    public static final String w0 = "V_MPEG4/ISO/SP";
    public static final int w1 = 155;
    public static final int w2 = 30321;
    public static final String x0 = "V_MPEG4/ISO/ASP";
    public static final int x1 = 30113;
    public static final int x2 = 30322;
    public static final String y0 = "V_MPEG4/ISO/AP";
    public static final int y1 = 166;
    public static final int y2 = 30323;
    public static final String z0 = "V_MPEG4/ISO/AVC";
    public static final int z1 = 238;
    public static final int z2 = 30324;

    @l1b
    public d A;
    public boolean B;
    public int C;
    public long D;
    public boolean E;
    public long F;
    public long G;
    public long H;

    @l1b
    public g79 I;

    @l1b
    public g79 J;
    public boolean K;
    public boolean L;
    public int M;
    public long N;
    public long O;
    public int P;
    public int Q;
    public int[] R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public long X;
    public int Y;
    public int Z;
    public int a0;
    public boolean b0;
    public boolean c0;
    public final qn4 d;
    public boolean d0;
    public final bbh e;
    public int e0;
    public final SparseArray<d> f;
    public byte f0;
    public final boolean g;
    public boolean g0;
    public final boolean h;
    public r85 h0;
    public final xpf.a i;
    public final o0c j;
    public final o0c k;
    public final o0c l;
    public final o0c m;
    public final o0c n;
    public final o0c o;
    public final o0c p;
    public final o0c q;
    public final o0c r;
    public final o0c s;
    public ByteBuffer t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public boolean z;

    @Deprecated
    public static final u85 k0 = new u85() { // from class: tq9
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return uq9.lambda$static$1();
        }
    };
    public static final byte[] e3 = {49, 10, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, 44, 48, 48, 48, 32, 45, 45, BuiltinOptions.LogicalAndOptions, 32, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] i3 = x8h.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] j3 = {BuiltinOptions.FillOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.ScatterNdOptions, BuiltinOptions.HashtableFindOptions, BuiltinOptions.VarHandleOptions, 103, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.FakeQuantOptions, 32, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, 44, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, 44};
    public static final byte[] n3 = {BuiltinOptions.ReverseSequenceOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.SquareOptions, BuiltinOptions.RankOptions, BuiltinOptions.CosOptions, BuiltinOptions.CosOptions, 10, 10, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, 46, 48, 48, 48, 32, 45, 45, BuiltinOptions.LogicalAndOptions, 32, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, BuiltinOptions.FakeQuantOptions, 48, 48, 46, 48, 48, 48, 10};
    public static final UUID u3 = new UUID(72057594037932032L, -9223371306706625679L);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public final class c implements pn4 {
        private c() {
        }

        @Override // defpackage.pn4
        public void binaryElement(int i, int i2, q85 q85Var) throws IOException {
            uq9.this.f(i, i2, q85Var);
        }

        @Override // defpackage.pn4
        public void endMasterElement(int i) throws b1c {
            uq9.this.g(i);
        }

        @Override // defpackage.pn4
        public void floatElement(int i, double d) throws b1c {
            uq9.this.h(i, d);
        }

        @Override // defpackage.pn4
        public int getElementType(int i) {
            return uq9.this.j(i);
        }

        @Override // defpackage.pn4
        public void integerElement(int i, long j) throws b1c {
            uq9.this.m(i, j);
        }

        @Override // defpackage.pn4
        public boolean isLevel1Element(int i) {
            return uq9.this.n(i);
        }

        @Override // defpackage.pn4
        public void startMasterElement(int i, long j, long j2) throws b1c {
            uq9.this.o(i, j, j2);
        }

        @Override // defpackage.pn4
        public void stringElement(int i, String str) throws b1c {
            uq9.this.p(i, str);
        }
    }

    public static final class d {
        public static final int b0 = 0;
        public static final int c0 = 50000;
        public static final int d0 = 1000;
        public static final int e0 = 200;
        public byte[] P;
        public psg V;
        public boolean W;
        public rgg Z;
        public boolean a;
        public int a0;
        public String b;
        public String c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public boolean i;
        public byte[] j;
        public rgg.a k;
        public byte[] l;
        public DrmInitData m;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = 0;
        public int t = -1;
        public float u = 0.0f;
        public float v = 0.0f;
        public float w = 0.0f;
        public byte[] x = null;
        public int y = -1;
        public boolean z = false;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = 1000;
        public int E = 200;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public float N = -1.0f;
        public float O = -1.0f;
        public int Q = 1;
        public int R = -1;
        public int S = 8000;
        public long T = 0;
        public long U = 0;
        public boolean X = true;
        public String Y = "eng";

        /* JADX INFO: Access modifiers changed from: private */
        @su4({"output"})
        public void assertOutputInitialized() {
            r80.checkNotNull(this.Z);
        }

        @su4({"codecPrivate"})
        private byte[] getCodecPrivate(String str) throws b1c {
            byte[] bArr = this.l;
            if (bArr != null) {
                return bArr;
            }
            throw b1c.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
        }

        @l1b
        private byte[] getHdrStaticInfo() {
            if (this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f || this.N == -1.0f || this.O == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.M * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.N + 0.5f));
            byteBufferOrder.putShort((short) (this.O + 0.5f));
            byteBufferOrder.putShort((short) this.D);
            byteBufferOrder.putShort((short) this.E);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(o0c o0cVar) throws b1c {
            try {
                o0cVar.skipBytes(16);
                long littleEndianUnsignedInt = o0cVar.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(hfa.v, null);
                }
                if (littleEndianUnsignedInt == 859189832) {
                    return new Pair<>(hfa.i, null);
                }
                if (littleEndianUnsignedInt != 826496599) {
                    q49.w(uq9.l0, "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>(hfa.F, null);
                }
                byte[] data = o0cVar.getData();
                for (int position = o0cVar.getPosition() + 20; position < data.length - 4; position++) {
                    if (data[position] == 0 && data[position + 1] == 0 && data[position + 2] == 1 && data[position + 3] == 15) {
                        return new Pair<>(hfa.u, Collections.singletonList(Arrays.copyOfRange(data, position, data.length)));
                    }
                }
                throw b1c.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw b1c.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        private static boolean parseMsAcmCodecPrivate(o0c o0cVar) throws b1c {
            try {
                int littleEndianUnsignedShort = o0cVar.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != 65534) {
                    return false;
                }
                o0cVar.setPosition(24);
                return o0cVar.readLong() == uq9.u3.getMostSignificantBits() && o0cVar.readLong() == uq9.u3.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw b1c.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) throws b1c {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw b1c.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i3 = 0;
                int i4 = 1;
                while (true) {
                    i = bArr[i4];
                    if ((i & 255) != 255) {
                        break;
                    }
                    i3 += 255;
                    i4++;
                }
                int i5 = i4 + 1;
                int i6 = i3 + (i & 255);
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if ((i2 & 255) != 255) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                int i9 = i7 + (i2 & 255);
                if (bArr[i8] != 1) {
                    throw b1c.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i6];
                System.arraycopy(bArr, i8, bArr2, 0, i6);
                int i10 = i8 + i6;
                if (bArr[i10] != 3) {
                    throw b1c.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i11 = i10 + i9;
                if (bArr[i11] != 5) {
                    throw b1c.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i11];
                System.arraycopy(bArr, i11, bArr3, 0, bArr.length - i11);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw b1c.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean samplesHaveSupplementalData(boolean z) {
            if (uq9.E0.equals(this.c)) {
                return z;
            }
            return this.g > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:223:0x0461  */
        /* JADX WARN: Code duplicated, block: B:228:0x047a  */
        /* JADX WARN: Code duplicated, block: B:229:0x047c  */
        /* JADX WARN: Code duplicated, block: B:232:0x0489  */
        /* JADX WARN: Code duplicated, block: B:233:0x049b  */
        /* JADX WARN: Code duplicated, block: B:235:0x04a1  */
        /* JADX WARN: Code duplicated, block: B:237:0x04a5  */
        /* JADX WARN: Code duplicated, block: B:239:0x04aa  */
        /* JADX WARN: Code duplicated, block: B:242:0x04b2  */
        /* JADX WARN: Code duplicated, block: B:244:0x04b7  */
        /* JADX WARN: Code duplicated, block: B:247:0x04bc  */
        /* JADX WARN: Code duplicated, block: B:250:0x04ca  */
        /* JADX WARN: Code duplicated, block: B:253:0x04d0  */
        /* JADX WARN: Code duplicated, block: B:256:0x0503  */
        /* JADX WARN: Code duplicated, block: B:261:0x0523  */
        /* JADX WARN: Code duplicated, block: B:280:0x056f  */
        /* JADX WARN: Code duplicated, block: B:282:0x0595  */
        /* JADX WARN: Code duplicated, block: B:284:0x059b  */
        /* JADX WARN: Code duplicated, block: B:300:0x05c6  */
        /* JADX WARN: Code duplicated, block: B:305:0x05e1  */
        /* JADX WARN: Code duplicated, block: B:306:0x05e4  */
        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        @su4({"this.output"})
        @wmd({"codecId"})
        public void initializeOutput(r85 r85Var, int i) throws b1c {
            int i2;
            List<byte[]> listSingletonList;
            String str;
            int i3;
            int i4;
            List<byte[]> list;
            String str2;
            String str3;
            int i5;
            androidx.media3.common.a.b bVar;
            int i6;
            int iIntValue;
            int i7;
            float f;
            int i8;
            int i9;
            int i10;
            String str4;
            pc4 pc4Var;
            String str5 = this.c;
            str5.hashCode();
            String str6 = hfa.P;
            switch (str5) {
                case "V_MPEG4/ISO/AP":
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                    i2 = 0;
                    byte[] bArr = this.l;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str6 = hfa.q;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null && (pc4Var = pc4.parse(new o0c(this.P))) != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11 = i5 | (z ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    } else if (hfa.isVideo(str3)) {
                        if (this.s == 0) {
                            i9 = this.q;
                            iIntValue = -1;
                            if (i9 == -1) {
                                i9 = this.n;
                            }
                            this.q = i9;
                            i10 = this.r;
                            if (i10 == -1) {
                                i10 = this.o;
                            }
                            this.r = i10;
                        } else {
                            iIntValue = -1;
                        }
                        i7 = this.q;
                        if (i7 != iIntValue || (i8 = this.r) == iIntValue) {
                            f = -1.0f;
                        } else {
                            f = (this.o * i7) / (this.n * i8);
                        }
                        l92 l92VarBuild = this.z ? new l92.b().setColorSpace(this.A).setColorRange(this.C).setColorTransfer(this.B).setHdrStaticInfo(getHdrStaticInfo()).setLumaBitdepth(this.p).setChromaBitdepth(this.p).build() : null;
                        if (this.b != null && uq9.v3.containsKey(this.b)) {
                            iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                        }
                        if (this.t == 0 || Float.compare(this.u, 0.0f) != 0 || Float.compare(this.v, 0.0f) != 0) {
                            i2 = iIntValue;
                        } else if (Float.compare(this.w, 0.0f) != 0) {
                            if (Float.compare(this.w, 90.0f) == 0) {
                                i2 = 90;
                            } else if (Float.compare(this.w, -180.0f) == 0 || Float.compare(this.w, 180.0f) == 0) {
                                i2 = 180;
                            } else if (Float.compare(this.w, -90.0f) == 0) {
                                i2 = 270;
                            } else {
                                i2 = iIntValue;
                            }
                        }
                        bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                        i6 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !hfa.q0.equals(str3) && !hfa.p0.equals(str3) && !hfa.H0.equals(str3) && !hfa.I0.equals(str3) && !hfa.O0.equals(str3)) {
                            throw b1c.createForMalformedContainer("Unexpected MIME type.", null);
                        }
                        i6 = 3;
                    }
                    if (this.b != null && !uq9.v3.containsKey(this.b)) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild = id.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i11 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack;
                    rggVarTrack.format(aVarBuild);
                    return;
                case "A_MS/ACM":
                    i2 = 0;
                    if (parseMsAcmCodecPrivate(new o0c(getCodecPrivate(this.c)))) {
                        int pcmEncoding = x8h.getPcmEncoding(this.R);
                        if (pcmEncoding != 0) {
                            i3 = pcmEncoding;
                            listSingletonList = null;
                            str = null;
                            i4 = -1;
                            if (this.P != null) {
                                str = pc4Var.c;
                                str6 = hfa.x;
                            }
                            str3 = str6;
                            boolean z2 = this.X;
                            if (this.W) {
                                i5 = 2;
                            } else {
                                i5 = i2;
                            }
                            int i12 = i5 | (z2 ? 1 : 0);
                            bVar = new androidx.media3.common.a.b();
                            if (hfa.isAudio(str3)) {
                                if (hfa.isVideo(str3)) {
                                    if (this.s == 0) {
                                        i9 = this.q;
                                        iIntValue = -1;
                                        if (i9 == -1) {
                                            i9 = this.n;
                                        }
                                        this.q = i9;
                                        i10 = this.r;
                                        if (i10 == -1) {
                                            i10 = this.o;
                                        }
                                        this.r = i10;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i7 = this.q;
                                    if (i7 != iIntValue) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (this.z) {
                                    }
                                    if (this.b != null) {
                                        iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                                    }
                                    if (this.t == 0) {
                                        i2 = iIntValue;
                                    } else {
                                        i2 = iIntValue;
                                    }
                                    bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                                    i6 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i6 = 3;
                                }
                                break;
                            } else {
                                bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                                i6 = 1;
                            }
                            if (this.b != null) {
                                bVar.setLabel(this.b);
                            }
                            androidx.media3.common.a.b id2 = bVar.setId(i);
                            if (this.a) {
                                str4 = hfa.h;
                            } else {
                                str4 = hfa.g;
                            }
                            androidx.media3.common.a aVarBuild2 = id2.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i12 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                            rgg rggVarTrack2 = r85Var.track(this.d, i6);
                            this.Z = rggVarTrack2;
                            rggVarTrack2.format(aVarBuild2);
                            return;
                        }
                        q49.w(uq9.l0, "Unsupported PCM bit depth: " + this.R + ". Setting mimeType to " + hfa.o0);
                    } else {
                        q49.w(uq9.l0, "Non-PCM MS/ACM is unsupported. Setting mimeType to " + hfa.o0);
                    }
                    listSingletonList = null;
                    str = null;
                    str6 = hfa.o0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z3 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i13 = i5 | (z3 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id3 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild3 = id3.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i13 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack3 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack3;
                    rggVarTrack3.format(aVarBuild3);
                    return;
                case "A_TRUEHD":
                    i2 = 0;
                    this.V = new psg();
                    str6 = hfa.W;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z4 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i14 = i5 | (z4 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id4 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild4 = id4.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i14 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack4 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack4;
                    rggVarTrack4.format(aVarBuild4);
                    return;
                case "A_VORBIS":
                    i2 = 0;
                    listSingletonList = parseVorbisCodecPrivate(getCodecPrivate(this.c));
                    str6 = hfa.b0;
                    i4 = 8192;
                    str = null;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z5 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i15 = i5 | (z5 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id5 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild5 = id5.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i15 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack5 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack5;
                    rggVarTrack5.format(aVarBuild5);
                    return;
                case "A_MPEG/L2":
                    i2 = 0;
                    str6 = hfa.M;
                    listSingletonList = null;
                    str = null;
                    i4 = 4096;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z6 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i16 = i5 | (z6 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id6 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild6 = id6.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i16 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack6 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack6;
                    rggVarTrack6.format(aVarBuild6);
                    return;
                case "A_MPEG/L3":
                    i2 = 0;
                    str6 = hfa.K;
                    listSingletonList = null;
                    str = null;
                    i4 = 4096;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z7 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i17 = i5 | (z7 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id7 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild7 = id7.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i17 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack7 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack7;
                    rggVarTrack7.format(aVarBuild7);
                    return;
                case "V_MS/VFW/FOURCC":
                    i2 = 0;
                    Pair<String, List<byte[]>> fourCcPrivate = parseFourCcPrivate(new o0c(getCodecPrivate(this.c)));
                    str6 = (String) fourCcPrivate.first;
                    listSingletonList = (List) fourCcPrivate.second;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z8 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i18 = i5 | (z8 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id8 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild8 = id8.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i18 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack8 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack8;
                    rggVarTrack8.format(aVarBuild8);
                    return;
                case "S_DVBSUB":
                    byte[] bArr2 = new byte[4];
                    i2 = 0;
                    System.arraycopy(getCodecPrivate(this.c), 0, bArr2, 0, 4);
                    listSingletonList = qk7.of(bArr2);
                    str6 = hfa.O0;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z9 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i19 = i5 | (z9 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id9 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild9 = id9.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i19 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack9 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack9;
                    rggVarTrack9.format(aVarBuild9);
                    return;
                case "V_MPEG4/ISO/AVC":
                    bl0 bl0Var = bl0.parse(new o0c(getCodecPrivate(this.c)));
                    list = bl0Var.a;
                    this.a0 = bl0Var.b;
                    str2 = bl0Var.l;
                    str6 = hfa.j;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    List<byte[]> list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z10 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i110 = i5 | (z10 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id10 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild10 = id10.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i110 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack10 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack10;
                    rggVarTrack10.format(aVarBuild10);
                    return;
                case "S_VOBSUB":
                    listSingletonList = qk7.of(getCodecPrivate(this.c));
                    str6 = hfa.H0;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z11 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i111 = i5 | (z11 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id11 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild11 = id11.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i111 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack11 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack11;
                    rggVarTrack11.format(aVarBuild11);
                    return;
                case "A_DTS/LOSSLESS":
                    str6 = hfa.Y;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z12 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i112 = i5 | (z12 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id12 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild12 = id12.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i112 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack12 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack12;
                    rggVarTrack12.format(aVarBuild12);
                    return;
                case "A_AAC":
                    listSingletonList = Collections.singletonList(getCodecPrivate(this.c));
                    j.c audioSpecificConfig = j.parseAudioSpecificConfig(this.l);
                    this.S = audioSpecificConfig.a;
                    this.Q = audioSpecificConfig.b;
                    str = audioSpecificConfig.c;
                    str6 = hfa.H;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z13 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i113 = i5 | (z13 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id13 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild13 = id13.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i113 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack13 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack13;
                    rggVarTrack13.format(aVarBuild13);
                    return;
                case "A_AC3":
                    str6 = hfa.S;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z14 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i114 = i5 | (z14 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id14 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild14 = id14.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i114 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack14 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack14;
                    rggVarTrack14.format(aVarBuild14);
                    return;
                case "A_DTS":
                case "A_DTS/EXPRESS":
                    str6 = hfa.X;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z15 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i115 = i5 | (z15 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id15 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild15 = id15.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i115 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack15 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack15;
                    rggVarTrack15.format(aVarBuild15);
                    return;
                case "V_AV1":
                    byte[] bArr3 = this.l;
                    listSingletonList = bArr3 == null ? null : qk7.of(bArr3);
                    str6 = hfa.o;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z16 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i116 = i5 | (z16 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id16 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild16 = id16.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i116 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack16 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack16;
                    rggVarTrack16.format(aVarBuild16);
                    return;
                case "V_VP8":
                    str6 = hfa.m;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z17 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i117 = i5 | (z17 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id17 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild17 = id17.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i117 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack17 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack17;
                    rggVarTrack17.format(aVarBuild17);
                    return;
                case "V_VP9":
                    byte[] bArr4 = this.l;
                    listSingletonList = bArr4 == null ? null : qk7.of(bArr4);
                    str6 = hfa.n;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z18 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i118 = i5 | (z18 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id18 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild18 = id18.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i118 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack18 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack18;
                    rggVarTrack18.format(aVarBuild18);
                    return;
                case "S_HDMV/PGS":
                    str6 = hfa.I0;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z19 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i119 = i5 | (z19 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id19 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild19 = id19.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i119 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack19 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack19;
                    rggVarTrack19.format(aVarBuild19);
                    return;
                case "V_THEORA":
                    str6 = hfa.F;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z110 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1110 = i5 | (z110 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id110 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild110 = id110.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1110 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack110 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack110;
                    rggVarTrack110.format(aVarBuild110);
                    return;
                case "A_PCM/FLOAT/IEEE":
                    if (this.R == 32) {
                        listSingletonList = null;
                        str = null;
                        i2 = 0;
                        i4 = -1;
                        i3 = 4;
                    } else {
                        q49.w(uq9.l0, "Unsupported floating point PCM bit depth: " + this.R + ". Setting mimeType to " + hfa.o0);
                        listSingletonList = null;
                        str = null;
                        str6 = hfa.o0;
                        i2 = 0;
                        i4 = -1;
                        i3 = -1;
                    }
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z111 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1111 = i5 | (z111 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id111 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild111 = id111.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1111 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack111 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack111;
                    rggVarTrack111.format(aVarBuild111);
                    return;
                case "A_PCM/INT/BIG":
                    int i20 = this.R;
                    if (i20 == 8) {
                        i3 = 3;
                    } else if (i20 == 16) {
                        i3 = 268435456;
                    } else if (i20 == 24) {
                        i3 = ij1.D;
                    } else {
                        if (i20 != 32) {
                            q49.w(uq9.l0, "Unsupported big endian PCM bit depth: " + this.R + ". Setting mimeType to " + hfa.o0);
                            listSingletonList = null;
                            str = null;
                            str6 = hfa.o0;
                            i2 = 0;
                            i4 = -1;
                            i3 = -1;
                            if (this.P != null) {
                                str = pc4Var.c;
                                str6 = hfa.x;
                            }
                            str3 = str6;
                            boolean z112 = this.X;
                            if (this.W) {
                                i5 = 2;
                            } else {
                                i5 = i2;
                            }
                            int i1112 = i5 | (z112 ? 1 : 0);
                            bVar = new androidx.media3.common.a.b();
                            if (hfa.isAudio(str3)) {
                                if (hfa.isVideo(str3)) {
                                    if (this.s == 0) {
                                        i9 = this.q;
                                        iIntValue = -1;
                                        if (i9 == -1) {
                                            i9 = this.n;
                                        }
                                        this.q = i9;
                                        i10 = this.r;
                                        if (i10 == -1) {
                                            i10 = this.o;
                                        }
                                        this.r = i10;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i7 = this.q;
                                    if (i7 != iIntValue) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (this.z) {
                                    }
                                    if (this.b != null) {
                                        iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                                    }
                                    if (this.t == 0) {
                                        i2 = iIntValue;
                                    } else {
                                        i2 = iIntValue;
                                    }
                                    bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                                    i6 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i6 = 3;
                                }
                                break;
                            } else {
                                bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                                i6 = 1;
                            }
                            if (this.b != null) {
                                bVar.setLabel(this.b);
                            }
                            androidx.media3.common.a.b id112 = bVar.setId(i);
                            if (this.a) {
                                str4 = hfa.h;
                            } else {
                                str4 = hfa.g;
                            }
                            androidx.media3.common.a aVarBuild112 = id112.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1112 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                            rgg rggVarTrack112 = r85Var.track(this.d, i6);
                            this.Z = rggVarTrack112;
                            rggVarTrack112.format(aVarBuild112);
                            return;
                        }
                        i3 = ij1.F;
                    }
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z113 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1113 = i5 | (z113 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id113 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild113 = id113.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1113 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack113 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack113;
                    rggVarTrack113.format(aVarBuild113);
                    return;
                case "A_PCM/INT/LIT":
                    int pcmEncoding2 = x8h.getPcmEncoding(this.R);
                    if (pcmEncoding2 != 0) {
                        i3 = pcmEncoding2;
                        listSingletonList = null;
                        str = null;
                        i2 = 0;
                        i4 = -1;
                        if (this.P != null) {
                            str = pc4Var.c;
                            str6 = hfa.x;
                        }
                        str3 = str6;
                        boolean z114 = this.X;
                        if (this.W) {
                            i5 = 2;
                        } else {
                            i5 = i2;
                        }
                        int i1114 = i5 | (z114 ? 1 : 0);
                        bVar = new androidx.media3.common.a.b();
                        if (hfa.isAudio(str3)) {
                            if (hfa.isVideo(str3)) {
                                if (this.s == 0) {
                                    i9 = this.q;
                                    iIntValue = -1;
                                    if (i9 == -1) {
                                        i9 = this.n;
                                    }
                                    this.q = i9;
                                    i10 = this.r;
                                    if (i10 == -1) {
                                        i10 = this.o;
                                    }
                                    this.r = i10;
                                } else {
                                    iIntValue = -1;
                                }
                                i7 = this.q;
                                if (i7 != iIntValue) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (this.z) {
                                }
                                if (this.b != null) {
                                    iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                                }
                                if (this.t == 0) {
                                    i2 = iIntValue;
                                } else {
                                    i2 = iIntValue;
                                }
                                bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                                i6 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i6 = 3;
                            }
                            break;
                        } else {
                            bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                            i6 = 1;
                        }
                        if (this.b != null) {
                            bVar.setLabel(this.b);
                        }
                        androidx.media3.common.a.b id114 = bVar.setId(i);
                        if (this.a) {
                            str4 = hfa.h;
                        } else {
                            str4 = hfa.g;
                        }
                        androidx.media3.common.a aVarBuild114 = id114.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1114 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                        rgg rggVarTrack114 = r85Var.track(this.d, i6);
                        this.Z = rggVarTrack114;
                        rggVarTrack114.format(aVarBuild114);
                        return;
                    }
                    q49.w(uq9.l0, "Unsupported little endian PCM bit depth: " + this.R + ". Setting mimeType to " + hfa.o0);
                    listSingletonList = null;
                    str = null;
                    str6 = hfa.o0;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z115 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1115 = i5 | (z115 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id115 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild115 = id115.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1115 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack115 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack115;
                    rggVarTrack115.format(aVarBuild115);
                    return;
                case "S_TEXT/ASS":
                case "S_TEXT/SSA":
                    listSingletonList = qk7.of(uq9.i3, getCodecPrivate(this.c));
                    str = null;
                    str6 = hfa.q0;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z116 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1116 = i5 | (z116 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id116 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild116 = id116.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1116 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack116 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack116;
                    rggVarTrack116.format(aVarBuild116);
                    return;
                case "V_MPEGH/ISO/HEVC":
                    h77 h77Var = h77.parse(new o0c(getCodecPrivate(this.c)));
                    list = h77Var.a;
                    this.a0 = h77Var.b;
                    str2 = h77Var.p;
                    str6 = hfa.l;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    List<byte[]> list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z117 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1117 = i5 | (z117 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id117 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild117 = id117.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1117 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack117 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack117;
                    rggVarTrack117.format(aVarBuild117);
                    return;
                case "S_TEXT/WEBVTT":
                    listSingletonList = null;
                    str = null;
                    str6 = hfa.p0;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z118 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1118 = i5 | (z118 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id118 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild118 = id118.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1118 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack118 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack118;
                    rggVarTrack118.format(aVarBuild118);
                    return;
                case "S_TEXT/UTF8":
                    listSingletonList = null;
                    str = null;
                    str6 = "application/x-subrip";
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z119 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1119 = i5 | (z119 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id119 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild119 = id119.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i1119 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack119 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack119;
                    rggVarTrack119.format(aVarBuild119);
                    return;
                case "V_MPEG2":
                    str6 = hfa.t;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z1110 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11110 = i5 | (z1110 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id1110 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild1110 = id1110.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i11110 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack1110 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack1110;
                    rggVarTrack1110.format(aVarBuild1110);
                    return;
                case "A_EAC3":
                    str6 = hfa.T;
                    listSingletonList = null;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z1111 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11111 = i5 | (z1111 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id1111 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild1111 = id1111.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i11111 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack1111 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack1111;
                    rggVarTrack1111.format(aVarBuild1111);
                    return;
                case "A_FLAC":
                    listSingletonList = Collections.singletonList(getCodecPrivate(this.c));
                    str6 = hfa.g0;
                    str = null;
                    i2 = 0;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z1112 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11112 = i5 | (z1112 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id1112 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild1112 = id1112.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i11112 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack1112 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack1112;
                    rggVarTrack1112.format(aVarBuild1112);
                    return;
                case "A_OPUS":
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(getCodecPrivate(this.c));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.T).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.U).array());
                    str6 = hfa.c0;
                    i4 = uq9.b1;
                    str = null;
                    i2 = 0;
                    i3 = -1;
                    if (this.P != null) {
                        str = pc4Var.c;
                        str6 = hfa.x;
                    }
                    str3 = str6;
                    boolean z1113 = this.X;
                    if (this.W) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11113 = i5 | (z1113 ? 1 : 0);
                    bVar = new androidx.media3.common.a.b();
                    if (hfa.isAudio(str3)) {
                        if (hfa.isVideo(str3)) {
                            if (this.s == 0) {
                                i9 = this.q;
                                iIntValue = -1;
                                if (i9 == -1) {
                                    i9 = this.n;
                                }
                                this.q = i9;
                                i10 = this.r;
                                if (i10 == -1) {
                                    i10 = this.o;
                                }
                                this.r = i10;
                            } else {
                                iIntValue = -1;
                            }
                            i7 = this.q;
                            if (i7 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b != null) {
                                iIntValue = ((Integer) uq9.v3.get(this.b)).intValue();
                            }
                            if (this.t == 0) {
                                i2 = iIntValue;
                            } else {
                                i2 = iIntValue;
                            }
                            bVar.setWidth(this.n).setHeight(this.o).setPixelWidthHeightRatio(f).setRotationDegrees(i2).setProjectionData(this.x).setStereoMode(this.y).setColorInfo(l92VarBuild);
                            i6 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i6 = 3;
                        }
                        break;
                    } else {
                        bVar.setChannelCount(this.Q).setSampleRate(this.S).setPcmEncoding(i3);
                        i6 = 1;
                    }
                    if (this.b != null) {
                        bVar.setLabel(this.b);
                    }
                    androidx.media3.common.a.b id1113 = bVar.setId(i);
                    if (this.a) {
                        str4 = hfa.h;
                    } else {
                        str4 = hfa.g;
                    }
                    androidx.media3.common.a aVarBuild1113 = id1113.setContainerMimeType(str4).setSampleMimeType(str3).setMaxInputSize(i4).setLanguage(this.Y).setSelectionFlags(i11113 == true ? 1 : 0).setInitializationData(listSingletonList).setCodecs(str).setDrmInitData(this.m).build();
                    rgg rggVarTrack1113 = r85Var.track(this.d, i6);
                    this.Z = rggVarTrack1113;
                    rggVarTrack1113.format(aVarBuild1113);
                    return;
                default:
                    throw b1c.createForMalformedContainer("Unrecognized codec identifier.", null);
            }
        }

        @wmd({"output"})
        public void outputPendingSampleMetadata() {
            psg psgVar = this.V;
            if (psgVar != null) {
                psgVar.outputPendingSampleMetadata(this.Z, this.k);
            }
        }

        public void reset() {
            psg psgVar = this.V;
            if (psgVar != null) {
                psgVar.reset();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        v3 = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public uq9() {
        this(new jp3(), 2, xpf.a.a);
    }

    @su4({"cueTimesUs", "cueClusterPositions"})
    private void assertInCues(int i) throws b1c {
        if (this.I == null || this.J == null) {
            throw b1c.createForMalformedContainer("Element " + i + " must be in a Cues", null);
        }
    }

    @su4({"currentTrack"})
    private void assertInTrackEntry(int i) throws b1c {
        if (this.A != null) {
            return;
        }
        throw b1c.createForMalformedContainer("Element " + i + " must be in a TrackEntry", null);
    }

    @su4({"extractorOutput"})
    private void assertInitialized() {
        r80.checkStateNotNull(this.h0);
    }

    private lbe buildSeekMap(@l1b g79 g79Var, @l1b g79 g79Var2) {
        int i;
        if (this.v == -1 || this.y == ij1.b || g79Var == null || g79Var.size() == 0 || g79Var2 == null || g79Var2.size() != g79Var.size()) {
            return new lbe.b(this.y);
        }
        int size = g79Var.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            jArrCopyOf3[i5] = g79Var.get(i5);
            jArrCopyOf[i5] = this.v + g79Var2.get(i5);
        }
        while (true) {
            i = size - 1;
            if (i4 >= i) {
                break;
            }
            int i6 = i4 + 1;
            iArrCopyOf[i4] = (int) (jArrCopyOf[i6] - jArrCopyOf[i4]);
            jArrCopyOf2[i4] = jArrCopyOf3[i6] - jArrCopyOf3[i4];
            i4 = i6;
        }
        int i7 = i;
        while (i7 > 0 && jArrCopyOf3[i7] > this.y) {
            i7--;
        }
        iArrCopyOf[i7] = (int) ((this.v + this.u) - jArrCopyOf[i7]);
        jArrCopyOf2[i7] = this.y - jArrCopyOf3[i7];
        if (i7 < i) {
            q49.w(l0, "Discarding trailing cue points with timestamps greater than total duration");
            int i8 = i7 + 1;
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i8);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i8);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i8);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i8);
        }
        return new ex1(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    @wmd({"#1.output"})
    private void commitSampleToOutput(d dVar, long j, int i, int i4, int i5) {
        psg psgVar = dVar.V;
        if (psgVar != null) {
            psgVar.sampleMetadata(dVar.Z, j, i, i4, i5, dVar.k);
        } else {
            if (T0.equals(dVar.c) || U0.equals(dVar.c) || V0.equals(dVar.c) || W0.equals(dVar.c)) {
                if (this.Q > 1) {
                    q49.w(l0, "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.O;
                    if (j4 == ij1.b) {
                        q49.w(l0, "Skipping subtitle sample with no duration.");
                    } else {
                        setSubtitleEndTime(dVar.c, j4, this.p.getData());
                        for (int position = this.p.getPosition(); position < this.p.limit(); position++) {
                            if (this.p.getData()[position] == 0) {
                                this.p.setLimit(position);
                                break;
                            }
                        }
                        rgg rggVar = dVar.Z;
                        o0c o0cVar = this.p;
                        rggVar.sampleData(o0cVar, o0cVar.limit());
                        i4 += this.p.limit();
                    }
                }
            }
            if ((268435456 & i) != 0) {
                if (this.Q > 1) {
                    this.s.reset(0);
                } else {
                    int iLimit = this.s.limit();
                    dVar.Z.sampleData(this.s, iLimit, 2);
                    i4 += iLimit;
                }
            }
            dVar.Z.sampleMetadata(j, i, i4, i5, dVar.k);
        }
        this.L = true;
    }

    private static int[] ensureArrayCapacity(@l1b int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private int finishWriteSampleData() {
        int i = this.Z;
        resetWriteSampleData();
        return i;
    }

    private static byte[] formatSubtitleTimecode(long j, String str, long j4) {
        r80.checkArgument(j != ij1.b);
        int i = (int) (j / 3600000000L);
        long j5 = j - (((long) i) * 3600000000L);
        int i4 = (int) (j5 / 60000000);
        long j6 = j5 - (((long) i4) * 60000000);
        int i5 = (int) (j6 / 1000000);
        return x8h.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf((int) ((j6 - (((long) i5) * 1000000)) / j4))));
    }

    private static boolean isCodecSupported(String str) {
        str.hashCode();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$newFactory$0(xpf.a aVar) {
        return new p85[]{new uq9(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$1() {
        return new p85[]{new uq9(xpf.a.a, 2)};
    }

    private boolean maybeSeekForCues(jnc jncVar, long j) {
        if (this.E) {
            this.G = j;
            jncVar.a = this.F;
            this.E = false;
            return true;
        }
        if (this.B) {
            long j4 = this.G;
            if (j4 != -1) {
                jncVar.a = j4;
                this.G = -1L;
                return true;
            }
        }
        return false;
    }

    public static u85 newFactory(final xpf.a aVar) {
        return new u85() { // from class: sq9
            @Override // defpackage.u85
            public final p85[] createExtractors() {
                return uq9.lambda$newFactory$0(aVar);
            }
        };
    }

    private void readScratch(q85 q85Var, int i) throws IOException {
        if (this.l.limit() >= i) {
            return;
        }
        if (this.l.capacity() < i) {
            o0c o0cVar = this.l;
            o0cVar.ensureCapacity(Math.max(o0cVar.capacity() * 2, i));
        }
        q85Var.readFully(this.l.getData(), this.l.limit(), i - this.l.limit());
        this.l.setLimit(i);
    }

    private void resetWriteSampleData() {
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = 0;
        this.f0 = (byte) 0;
        this.g0 = false;
        this.o.reset(0);
    }

    private long scaleTimecodeToUs(long j) throws b1c {
        long j4 = this.w;
        if (j4 != ij1.b) {
            return x8h.scaleLargeTimestamp(j, j4, 1000L);
        }
        throw b1c.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void setSubtitleEndTime(String str, long j, byte[] bArr) {
        byte[] subtitleTimecode;
        int i;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
                subtitleTimecode = formatSubtitleTimecode(j, m3, 10000L);
                i = 21;
                break;
            case "S_TEXT/WEBVTT":
                subtitleTimecode = formatSubtitleTimecode(j, q3, 1000L);
                i = 25;
                break;
            case "S_TEXT/UTF8":
                subtitleTimecode = formatSubtitleTimecode(j, h3, 1000L);
                i = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(subtitleTimecode, 0, bArr, i, subtitleTimecode.length);
    }

    @wmd({"#2.output"})
    private int writeSampleData(q85 q85Var, d dVar, int i, boolean z) throws IOException {
        int i4;
        if (T0.equals(dVar.c)) {
            writeSubtitleSampleData(q85Var, e3, i);
            return finishWriteSampleData();
        }
        if (U0.equals(dVar.c) || V0.equals(dVar.c)) {
            writeSubtitleSampleData(q85Var, j3, i);
            return finishWriteSampleData();
        }
        if (W0.equals(dVar.c)) {
            writeSubtitleSampleData(q85Var, n3, i);
            return finishWriteSampleData();
        }
        rgg rggVar = dVar.Z;
        if (!this.b0) {
            if (dVar.i) {
                this.U &= -1073741825;
                if (!this.c0) {
                    q85Var.readFully(this.l.getData(), 0, 1);
                    this.Y++;
                    if ((this.l.getData()[0] & 128) == 128) {
                        throw b1c.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.f0 = this.l.getData()[0];
                    this.c0 = true;
                }
                byte b4 = this.f0;
                if ((b4 & 1) == 1) {
                    boolean z3 = (b4 & 2) == 2;
                    this.U |= 1073741824;
                    if (!this.g0) {
                        q85Var.readFully(this.q.getData(), 0, 8);
                        this.Y += 8;
                        this.g0 = true;
                        this.l.getData()[0] = (byte) ((z3 ? 128 : 0) | 8);
                        this.l.setPosition(0);
                        rggVar.sampleData(this.l, 1, 1);
                        this.Z++;
                        this.q.setPosition(0);
                        rggVar.sampleData(this.q, 8, 1);
                        this.Z += 8;
                    }
                    if (z3) {
                        if (!this.d0) {
                            q85Var.readFully(this.l.getData(), 0, 1);
                            this.Y++;
                            this.l.setPosition(0);
                            this.e0 = this.l.readUnsignedByte();
                            this.d0 = true;
                        }
                        int i5 = this.e0 * 4;
                        this.l.reset(i5);
                        q85Var.readFully(this.l.getData(), 0, i5);
                        this.Y += i5;
                        short s = (short) ((this.e0 / 2) + 1);
                        int i6 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.t;
                        if (byteBuffer == null || byteBuffer.capacity() < i6) {
                            this.t = ByteBuffer.allocate(i6);
                        }
                        this.t.position(0);
                        this.t.putShort(s);
                        int i7 = 0;
                        int i8 = 0;
                        while (true) {
                            i4 = this.e0;
                            if (i7 >= i4) {
                                break;
                            }
                            int unsignedIntToInt = this.l.readUnsignedIntToInt();
                            if (i7 % 2 == 0) {
                                this.t.putShort((short) (unsignedIntToInt - i8));
                            } else {
                                this.t.putInt(unsignedIntToInt - i8);
                            }
                            i7++;
                            i8 = unsignedIntToInt;
                        }
                        int i9 = (i - this.Y) - i8;
                        if (i4 % 2 == 1) {
                            this.t.putInt(i9);
                        } else {
                            this.t.putShort((short) i9);
                            this.t.putInt(0);
                        }
                        this.r.reset(this.t.array(), i6);
                        rggVar.sampleData(this.r, i6, 1);
                        this.Z += i6;
                    }
                }
            } else {
                byte[] bArr = dVar.j;
                if (bArr != null) {
                    this.o.reset(bArr, bArr.length);
                }
            }
            if (dVar.samplesHaveSupplementalData(z)) {
                this.U |= 268435456;
                this.s.reset(0);
                int iLimit = (this.o.limit() + i) - this.Y;
                this.l.reset(4);
                this.l.getData()[0] = (byte) ((iLimit >> 24) & 255);
                this.l.getData()[1] = (byte) ((iLimit >> 16) & 255);
                this.l.getData()[2] = (byte) ((iLimit >> 8) & 255);
                this.l.getData()[3] = (byte) (iLimit & 255);
                rggVar.sampleData(this.l, 4, 2);
                this.Z += 4;
            }
            this.b0 = true;
        }
        int iLimit2 = i + this.o.limit();
        if (!z0.equals(dVar.c) && !A0.equals(dVar.c)) {
            if (dVar.V != null) {
                r80.checkState(this.o.limit() == 0);
                dVar.V.startSample(q85Var);
            }
            while (true) {
                int i10 = this.Y;
                if (i10 >= iLimit2) {
                    break;
                }
                int iWriteToOutput = writeToOutput(q85Var, rggVar, iLimit2 - i10);
                this.Y += iWriteToOutput;
                this.Z += iWriteToOutput;
            }
        } else {
            byte[] data = this.k.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i11 = dVar.a0;
            int i12 = 4 - i11;
            while (this.Y < iLimit2) {
                int i13 = this.a0;
                if (i13 == 0) {
                    writeToTarget(q85Var, data, i12, i11);
                    this.Y += i11;
                    this.k.setPosition(0);
                    this.a0 = this.k.readUnsignedIntToInt();
                    this.j.setPosition(0);
                    rggVar.sampleData(this.j, 4);
                    this.Z += 4;
                } else {
                    int iWriteToOutput2 = writeToOutput(q85Var, rggVar, i13);
                    this.Y += iWriteToOutput2;
                    this.Z += iWriteToOutput2;
                    this.a0 -= iWriteToOutput2;
                }
            }
        }
        if (D0.equals(dVar.c)) {
            this.m.setPosition(0);
            rggVar.sampleData(this.m, 4);
            this.Z += 4;
        }
        return finishWriteSampleData();
    }

    private void writeSubtitleSampleData(q85 q85Var, byte[] bArr, int i) throws IOException {
        int length = bArr.length + i;
        if (this.p.capacity() < length) {
            this.p.reset(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.p.getData(), 0, bArr.length);
        }
        q85Var.readFully(this.p.getData(), bArr.length, i);
        this.p.setPosition(0);
        this.p.setLimit(length);
    }

    private int writeToOutput(q85 q85Var, rgg rggVar, int i) throws IOException {
        int iBytesLeft = this.o.bytesLeft();
        if (iBytesLeft <= 0) {
            return rggVar.sampleData((eg3) q85Var, i, false);
        }
        int iMin = Math.min(i, iBytesLeft);
        rggVar.sampleData(this.o, iMin);
        return iMin;
    }

    private void writeToTarget(q85 q85Var, byte[] bArr, int i, int i4) throws IOException {
        int iMin = Math.min(i4, this.o.bytesLeft());
        q85Var.readFully(bArr, i + iMin, i4 - iMin);
        if (iMin > 0) {
            this.o.readBytes(bArr, i, iMin);
        }
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0282  */
    @em1
    public void f(int i, int i4, q85 q85Var) throws IOException {
        d dVar;
        int i5;
        d dVar2;
        d dVar3;
        long j;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        int i11 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.M != 2) {
                    return;
                }
                l(this.f.get(this.S), this.V, q85Var, i4);
                return;
            }
            if (i == 16877) {
                k(i(i), q85Var, i4);
                return;
            }
            if (i == 16981) {
                assertInTrackEntry(i);
                byte[] bArr = new byte[i4];
                this.A.j = bArr;
                q85Var.readFully(bArr, 0, i4);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i4];
                q85Var.readFully(bArr2, 0, i4);
                i(i).k = new rgg.a(1, bArr2, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.n.getData(), (byte) 0);
                q85Var.readFully(this.n.getData(), 4 - i4, i4);
                this.n.setPosition(0);
                this.C = (int) this.n.readUnsignedInt();
                return;
            }
            if (i == 25506) {
                assertInTrackEntry(i);
                byte[] bArr3 = new byte[i4];
                this.A.l = bArr3;
                q85Var.readFully(bArr3, 0, i4);
                return;
            }
            if (i != 30322) {
                throw b1c.createForMalformedContainer("Unexpected id: " + i, null);
            }
            assertInTrackEntry(i);
            byte[] bArr4 = new byte[i4];
            this.A.x = bArr4;
            q85Var.readFully(bArr4, 0, i4);
            return;
        }
        if (this.M == 0) {
            this.S = (int) this.e.readUnsignedVarint(q85Var, false, true, 8);
            this.T = this.e.getLastLength();
            this.O = ij1.b;
            this.M = 1;
            this.l.reset(0);
        }
        d dVar4 = this.f.get(this.S);
        if (dVar4 == null) {
            q85Var.skipFully(i4 - this.T);
            this.M = 0;
            return;
        }
        dVar4.assertOutputInitialized();
        if (this.M == 1) {
            readScratch(q85Var, 3);
            int i12 = (this.l.getData()[2] & 6) >> 1;
            byte b4 = 255;
            if (i12 == 0) {
                this.Q = 1;
                int[] iArrEnsureArrayCapacity = ensureArrayCapacity(this.R, 1);
                this.R = iArrEnsureArrayCapacity;
                iArrEnsureArrayCapacity[0] = (i4 - this.T) - 3;
            } else {
                int i13 = 4;
                readScratch(q85Var, 4);
                int i14 = (this.l.getData()[3] & 255) + 1;
                this.Q = i14;
                int[] iArrEnsureArrayCapacity2 = ensureArrayCapacity(this.R, i14);
                this.R = iArrEnsureArrayCapacity2;
                if (i12 == 2) {
                    int i15 = (i4 - this.T) - 4;
                    int i16 = this.Q;
                    Arrays.fill(iArrEnsureArrayCapacity2, 0, i16, i15 / i16);
                } else {
                    if (i12 == 1) {
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            i6 = this.Q;
                            if (i17 >= i6 - 1) {
                                break;
                            }
                            this.R[i17] = 0;
                            while (true) {
                                i7 = i13 + 1;
                                readScratch(q85Var, i7);
                                int i19 = this.l.getData()[i13] & 255;
                                int[] iArr = this.R;
                                i8 = iArr[i17] + i19;
                                iArr[i17] = i8;
                                if (i19 != 255) {
                                    break;
                                } else {
                                    i13 = i7;
                                }
                            }
                            i18 += i8;
                            i17++;
                            i13 = i7;
                        }
                        this.R[i6 - 1] = ((i4 - this.T) - i13) - i18;
                    } else {
                        if (i12 != 3) {
                            throw b1c.createForMalformedContainer("Unexpected lacing value: " + i12, null);
                        }
                        int i20 = 0;
                        int i21 = 0;
                        while (true) {
                            int i22 = this.Q;
                            if (i20 >= i22 - 1) {
                                dVar2 = dVar4;
                                this.R[i22 - 1] = ((i4 - this.T) - i13) - i21;
                                break;
                            }
                            this.R[i20] = i10;
                            int i23 = i13 + 1;
                            readScratch(q85Var, i23);
                            if (this.l.getData()[i13] == 0) {
                                throw b1c.createForMalformedContainer("No valid varint length mask found", null);
                            }
                            int i24 = i10;
                            while (true) {
                                if (i24 >= 8) {
                                    dVar3 = dVar4;
                                    j = 0;
                                    break;
                                }
                                int i25 = i11 << (7 - i24);
                                if ((this.l.getData()[i13] & i25) != 0) {
                                    i23 += i24;
                                    readScratch(q85Var, i23);
                                    dVar3 = dVar4;
                                    j = (~i25) & this.l.getData()[i13] & b4;
                                    int i26 = i13 + 1;
                                    while (i26 < i23) {
                                        j = (j << 8) | ((long) (this.l.getData()[i26] & b4));
                                        i26++;
                                        b4 = 255;
                                    }
                                    if (i20 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i24 * 7) + 6)) - 1;
                                    break;
                                }
                                i24++;
                                i11 = 1;
                                b4 = 255;
                            }
                            i13 = i23;
                            if (j < -2147483648L || j > 2147483647L) {
                                throw b1c.createForMalformedContainer("EBML lacing sample size out of range.", null);
                            }
                            int i27 = (int) j;
                            int[] iArr2 = this.R;
                            if (i20 != 0) {
                                i27 += iArr2[i20 - 1];
                            }
                            iArr2[i20] = i27;
                            i21 += i27;
                            i20++;
                            dVar4 = dVar3;
                            i10 = 0;
                            i11 = 1;
                            b4 = 255;
                        }
                    }
                    this.N = this.H + scaleTimecodeToUs((this.l.getData()[0] << 8) | (this.l.getData()[1] & 255));
                    dVar = dVar2;
                    if (dVar.e != 2 || (i == 163 && (this.l.getData()[2] & 128) == 128)) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    this.U = i9;
                    this.M = 2;
                    this.P = 0;
                    i5 = t1;
                }
            }
            dVar2 = dVar4;
            this.N = this.H + scaleTimecodeToUs((this.l.getData()[0] << 8) | (this.l.getData()[1] & 255));
            dVar = dVar2;
            if (dVar.e != 2) {
                i9 = 1;
            } else {
                i9 = 1;
            }
            this.U = i9;
            this.M = 2;
            this.P = 0;
            i5 = t1;
        } else {
            dVar = dVar4;
            i5 = 163;
        }
        if (i == i5) {
            while (true) {
                int i28 = this.P;
                if (i28 >= this.Q) {
                    this.M = 0;
                    return;
                }
                commitSampleToOutput(dVar, ((long) ((this.P * dVar.f) / 1000)) + this.N, this.U, writeSampleData(q85Var, dVar, this.R[i28], false), 0);
                this.P++;
            }
        } else {
            while (true) {
                int i29 = this.P;
                if (i29 >= this.Q) {
                    return;
                }
                int[] iArr3 = this.R;
                iArr3[i29] = writeSampleData(q85Var, dVar, iArr3[i29], true);
                this.P++;
            }
        }
    }

    @em1
    public void g(int i) throws b1c {
        assertInitialized();
        if (i == 160) {
            if (this.M != 2) {
                return;
            }
            d dVar = this.f.get(this.S);
            dVar.assertOutputInitialized();
            if (this.X > 0 && E0.equals(dVar.c)) {
                this.s.reset(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.X).array());
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.Q; i5++) {
                i4 += this.R[i5];
            }
            int i6 = 0;
            while (i6 < this.Q) {
                long j = this.N + ((long) ((dVar.f * i6) / 1000));
                int i7 = this.U;
                if (i6 == 0 && !this.W) {
                    i7 |= 1;
                }
                int i8 = this.R[i6];
                int i9 = i4 - i8;
                commitSampleToOutput(dVar, j, i7, i8, i9);
                i6++;
                i4 = i9;
            }
            this.M = 0;
            return;
        }
        if (i == 174) {
            d dVar2 = (d) r80.checkStateNotNull(this.A);
            String str = dVar2.c;
            if (str == null) {
                throw b1c.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (isCodecSupported(str)) {
                dVar2.initializeOutput(this.h0, dVar2.d);
                this.f.put(dVar2.d, dVar2);
            }
            this.A = null;
            return;
        }
        if (i == 19899) {
            int i10 = this.C;
            if (i10 != -1) {
                long j4 = this.D;
                if (j4 != -1) {
                    if (i10 == 475249515) {
                        this.F = j4;
                        return;
                    }
                    return;
                }
            }
            throw b1c.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i == 25152) {
            assertInTrackEntry(i);
            d dVar3 = this.A;
            if (dVar3.i) {
                if (dVar3.k == null) {
                    throw b1c.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                dVar3.m = new DrmInitData(new DrmInitData.SchemeData(ij1.k2, hfa.h, this.A.k.b));
                return;
            }
            return;
        }
        if (i == 28032) {
            assertInTrackEntry(i);
            d dVar4 = this.A;
            if (dVar4.i && dVar4.j != null) {
                throw b1c.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i == 357149030) {
            if (this.w == ij1.b) {
                this.w = 1000000L;
            }
            long j5 = this.x;
            if (j5 != ij1.b) {
                this.y = scaleTimecodeToUs(j5);
                return;
            }
            return;
        }
        if (i == 374648427) {
            if (this.f.size() == 0) {
                throw b1c.createForMalformedContainer("No valid tracks were found", null);
            }
            this.h0.endTracks();
        } else {
            if (i != 475249515) {
                return;
            }
            if (!this.B) {
                this.h0.seekMap(buildSeekMap(this.I, this.J));
                this.B = true;
            }
            this.I = null;
            this.J = null;
        }
    }

    @em1
    public void h(int i, double d4) throws b1c {
        if (i == 181) {
            i(i).S = (int) d4;
        }
        if (i == 17545) {
            this.x = (long) d4;
            return;
        }
        switch (i) {
            case K2 /* 21969 */:
                i(i).F = (float) d4;
                break;
            case L2 /* 21970 */:
                i(i).G = (float) d4;
                break;
            case M2 /* 21971 */:
                i(i).H = (float) d4;
                break;
            case N2 /* 21972 */:
                i(i).I = (float) d4;
                break;
            case O2 /* 21973 */:
                i(i).J = (float) d4;
                break;
            case P2 /* 21974 */:
                i(i).K = (float) d4;
                break;
            case Q2 /* 21975 */:
                i(i).L = (float) d4;
                break;
            case R2 /* 21976 */:
                i(i).M = (float) d4;
                break;
            case S2 /* 21977 */:
                i(i).N = (float) d4;
                break;
            case T2 /* 21978 */:
                i(i).O = (float) d4;
                break;
            default:
                switch (i) {
                    case y2 /* 30323 */:
                        i(i).u = (float) d4;
                        break;
                    case z2 /* 30324 */:
                        i(i).v = (float) d4;
                        break;
                    case A2 /* 30325 */:
                        i(i).w = (float) d4;
                        break;
                }
                break;
        }
    }

    public d i(int i) throws b1c {
        assertInTrackEntry(i);
        return this.A;
    }

    @Override // defpackage.p85
    public final void init(r85 r85Var) {
        if (this.h) {
            r85Var = new zpf(r85Var, this.i);
        }
        this.h0 = r85Var;
    }

    @em1
    public int j(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case V1 /* 186 */:
            case E1 /* 215 */:
            case 231:
            case z1 /* 238 */:
            case t2 /* 241 */:
            case B1 /* 251 */:
            case L1 /* 16871 */:
            case i2 /* 16980 */:
            case h1 /* 17029 */:
            case f1 /* 17143 */:
            case l2 /* 18401 */:
            case o2 /* 18408 */:
            case f2 /* 20529 */:
            case g2 /* 20530 */:
            case n1 /* 21420 */:
            case B2 /* 21432 */:
            case W1 /* 21680 */:
            case Y1 /* 21682 */:
            case X1 /* 21690 */:
            case H1 /* 21930 */:
            case E2 /* 21938 */:
            case D2 /* 21945 */:
            case F2 /* 21946 */:
            case G2 /* 21947 */:
            case H2 /* 21948 */:
            case I2 /* 21949 */:
            case J1 /* 21998 */:
            case Q1 /* 22186 */:
            case R1 /* 22203 */:
            case b2 /* 25188 */:
            case S1 /* 30114 */:
            case w2 /* 30321 */:
            case I1 /* 2352003 */:
            case p1 /* 2807729 */:
                return 2;
            case 134:
            case 17026:
            case N1 /* 21358 */:
            case u2 /* 2274716 */:
                return 3;
            case 160:
            case y1 /* 166 */:
            case D1 /* 174 */:
            case 183:
            case q2 /* 187 */:
            case 224:
            case 225:
            case K1 /* 16868 */:
            case n2 /* 18407 */:
            case l1 /* 19899 */:
            case h2 /* 20532 */:
            case k2 /* 20533 */:
            case C2 /* 21936 */:
            case J2 /* 21968 */:
            case e2 /* 25152 */:
            case d2 /* 28032 */:
            case x1 /* 30113 */:
            case v2 /* 30320 */:
            case k1 /* 290298740 */:
            case 357149030:
            case C1 /* 374648427 */:
            case i1 /* 408125543 */:
            case 440786851:
            case p2 /* 475249515 */:
            case r1 /* 524531317 */:
                return 1;
            case 161:
            case t1 /* 163 */:
            case A1 /* 165 */:
            case 16877:
            case j2 /* 16981 */:
            case m2 /* 18402 */:
            case m1 /* 21419 */:
            case P1 /* 25506 */:
            case x2 /* 30322 */:
                return 4;
            case 181:
            case q1 /* 17545 */:
            case K2 /* 21969 */:
            case L2 /* 21970 */:
            case M2 /* 21971 */:
            case N2 /* 21972 */:
            case O2 /* 21973 */:
            case P2 /* 21974 */:
            case Q2 /* 21975 */:
            case R2 /* 21976 */:
            case S2 /* 21977 */:
            case T2 /* 21978 */:
            case y2 /* 30323 */:
            case z2 /* 30324 */:
            case A2 /* 30325 */:
                return 5;
            default:
                return 0;
        }
    }

    public void k(d dVar, q85 q85Var, int i) throws IOException {
        if (dVar.h != 1685485123 && dVar.h != 1685480259) {
            q85Var.skipFully(i);
            return;
        }
        byte[] bArr = new byte[i];
        dVar.P = bArr;
        q85Var.readFully(bArr, 0, i);
    }

    public void l(d dVar, int i, q85 q85Var, int i4) throws IOException {
        if (i != 4 || !t0.equals(dVar.c)) {
            q85Var.skipFully(i4);
        } else {
            this.s.reset(i4);
            q85Var.readFully(this.s.getData(), 0, i4);
        }
    }

    @em1
    public void m(int i, long j) throws b1c {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw b1c.createForMalformedContainer("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw b1c.createForMalformedContainer("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i) {
            case 131:
                i(i).e = (int) j;
                return;
            case 136:
                i(i).X = j == 1;
                return;
            case 155:
                this.O = scaleTimecodeToUs(j);
                return;
            case 159:
                i(i).Q = (int) j;
                return;
            case 176:
                i(i).n = (int) j;
                return;
            case 179:
                assertInCues(i);
                this.I.add(scaleTimecodeToUs(j));
                return;
            case V1 /* 186 */:
                i(i).o = (int) j;
                return;
            case E1 /* 215 */:
                i(i).d = (int) j;
                return;
            case 231:
                this.H = scaleTimecodeToUs(j);
                return;
            case z1 /* 238 */:
                this.V = (int) j;
                return;
            case t2 /* 241 */:
                if (this.K) {
                    return;
                }
                assertInCues(i);
                this.J.add(j);
                this.K = true;
                return;
            case B1 /* 251 */:
                this.W = true;
                return;
            case L1 /* 16871 */:
                i(i).h = (int) j;
                return;
            case i2 /* 16980 */:
                if (j == 3) {
                    return;
                }
                throw b1c.createForMalformedContainer("ContentCompAlgo " + j + " not supported", null);
            case h1 /* 17029 */:
                if (j < 1 || j > 2) {
                    throw b1c.createForMalformedContainer("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case f1 /* 17143 */:
                if (j == 1) {
                    return;
                }
                throw b1c.createForMalformedContainer("EBMLReadVersion " + j + " not supported", null);
            case l2 /* 18401 */:
                if (j == 5) {
                    return;
                }
                throw b1c.createForMalformedContainer("ContentEncAlgo " + j + " not supported", null);
            case o2 /* 18408 */:
                if (j == 1) {
                    return;
                }
                throw b1c.createForMalformedContainer("AESSettingsCipherMode " + j + " not supported", null);
            case n1 /* 21420 */:
                this.D = j + this.v;
                return;
            case B2 /* 21432 */:
                int i4 = (int) j;
                assertInTrackEntry(i);
                if (i4 == 0) {
                    this.A.y = 0;
                    return;
                }
                if (i4 == 1) {
                    this.A.y = 2;
                    return;
                } else if (i4 == 3) {
                    this.A.y = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    this.A.y = 3;
                    return;
                }
            case W1 /* 21680 */:
                i(i).q = (int) j;
                return;
            case Y1 /* 21682 */:
                i(i).s = (int) j;
                return;
            case X1 /* 21690 */:
                i(i).r = (int) j;
                return;
            case H1 /* 21930 */:
                i(i).W = j == 1;
                return;
            case E2 /* 21938 */:
                assertInTrackEntry(i);
                d dVar = this.A;
                dVar.z = true;
                dVar.p = (int) j;
                return;
            case J1 /* 21998 */:
                i(i).g = (int) j;
                return;
            case Q1 /* 22186 */:
                i(i).T = j;
                return;
            case R1 /* 22203 */:
                i(i).U = j;
                return;
            case b2 /* 25188 */:
                i(i).R = (int) j;
                return;
            case S1 /* 30114 */:
                this.X = j;
                return;
            case w2 /* 30321 */:
                assertInTrackEntry(i);
                int i5 = (int) j;
                if (i5 == 0) {
                    this.A.t = 0;
                    return;
                }
                if (i5 == 1) {
                    this.A.t = 1;
                    return;
                } else if (i5 == 2) {
                    this.A.t = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.A.t = 3;
                    return;
                }
            case I1 /* 2352003 */:
                i(i).f = (int) j;
                return;
            case p1 /* 2807729 */:
                this.w = j;
                return;
            default:
                switch (i) {
                    case D2 /* 21945 */:
                        assertInTrackEntry(i);
                        int i6 = (int) j;
                        if (i6 == 1) {
                            this.A.C = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            this.A.C = 1;
                            return;
                        }
                    case F2 /* 21946 */:
                        assertInTrackEntry(i);
                        int iIsoTransferCharacteristicsToColorTransfer = l92.isoTransferCharacteristicsToColorTransfer((int) j);
                        if (iIsoTransferCharacteristicsToColorTransfer != -1) {
                            this.A.B = iIsoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case G2 /* 21947 */:
                        assertInTrackEntry(i);
                        this.A.z = true;
                        int iIsoColorPrimariesToColorSpace = l92.isoColorPrimariesToColorSpace((int) j);
                        if (iIsoColorPrimariesToColorSpace != -1) {
                            this.A.A = iIsoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case H2 /* 21948 */:
                        i(i).D = (int) j;
                        return;
                    case I2 /* 21949 */:
                        i(i).E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @em1
    public boolean n(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    @em1
    public void o(int i, long j, long j4) throws b1c {
        assertInitialized();
        if (i == 160) {
            this.W = false;
            this.X = 0L;
            return;
        }
        if (i == 174) {
            d dVar = new d();
            this.A = dVar;
            dVar.a = this.z;
            return;
        }
        if (i == 187) {
            this.K = false;
            return;
        }
        if (i == 19899) {
            this.C = -1;
            this.D = -1L;
            return;
        }
        if (i == 20533) {
            i(i).i = true;
            return;
        }
        if (i == 21968) {
            i(i).z = true;
            return;
        }
        if (i == 408125543) {
            long j5 = this.v;
            if (j5 != -1 && j5 != j) {
                throw b1c.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.v = j;
            this.u = j4;
            return;
        }
        if (i == 475249515) {
            this.I = new g79();
            this.J = new g79();
        } else if (i == 524531317 && !this.B) {
            if (this.g && this.F != -1) {
                this.E = true;
            } else {
                this.h0.seekMap(new lbe.b(this.y));
                this.B = true;
            }
        }
    }

    @em1
    public void p(int i, String str) throws b1c {
        if (i == 134) {
            i(i).c = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                i(i).b = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                i(i).Y = str;
                return;
            }
        }
        if (r0.equals(str) || q0.equals(str)) {
            this.z = Objects.equals(str, r0);
            return;
        }
        throw b1c.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    @Override // defpackage.p85
    public final int read(q85 q85Var, jnc jncVar) throws IOException {
        this.L = false;
        boolean z = true;
        while (z && !this.L) {
            z = this.d.read(q85Var);
            if (z && maybeSeekForCues(jncVar, q85Var.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.f.size(); i++) {
            d dVarValueAt = this.f.valueAt(i);
            dVarValueAt.assertOutputInitialized();
            dVarValueAt.outputPendingSampleMetadata();
        }
        return -1;
    }

    @Override // defpackage.p85
    public final void release() {
    }

    @Override // defpackage.p85
    @em1
    public void seek(long j, long j4) {
        this.H = ij1.b;
        this.M = 0;
        this.d.reset();
        this.e.reset();
        resetWriteSampleData();
        for (int i = 0; i < this.f.size(); i++) {
            this.f.valueAt(i).reset();
        }
    }

    @Override // defpackage.p85
    public final boolean sniff(q85 q85Var) throws IOException {
        return new a8f().sniff(q85Var);
    }

    @Deprecated
    public uq9(int i) {
        this(new jp3(), i | 2, xpf.a.a);
    }

    public uq9(xpf.a aVar) {
        this(new jp3(), 0, aVar);
    }

    public uq9(xpf.a aVar, int i) {
        this(new jp3(), i, aVar);
    }

    public uq9(qn4 qn4Var, int i, xpf.a aVar) {
        this.v = -1L;
        this.w = ij1.b;
        this.x = ij1.b;
        this.y = ij1.b;
        this.F = -1L;
        this.G = -1L;
        this.H = ij1.b;
        this.d = qn4Var;
        qn4Var.init(new c());
        this.i = aVar;
        this.g = (i & 1) == 0;
        this.h = (i & 2) == 0;
        this.e = new bbh();
        this.f = new SparseArray<>();
        this.l = new o0c(4);
        this.m = new o0c(ByteBuffer.allocate(4).putInt(-1).array());
        this.n = new o0c(4);
        this.j = new o0c(wra.C);
        this.k = new o0c(4);
        this.o = new o0c();
        this.p = new o0c();
        this.q = new o0c(8);
        this.r = new o0c();
        this.s = new o0c();
        this.R = new int[1];
    }
}
