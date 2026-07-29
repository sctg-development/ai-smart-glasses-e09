package defpackage;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class er1 extends ir1 {
    public static final long B = 16000;
    public static final String C = "Cea608Decoder";
    public static final int D = 4;
    public static final int E = 2;
    public static final int F = 1;
    public static final int G = 0;
    public static final int H = 1;
    public static final int I = 0;
    public static final int J = 1;
    public static final int K = 0;
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 3;
    public static final int R = 7;
    public static final int S = 8;
    public static final int T = 4;
    public static final byte U = -4;
    public static final byte V = 32;
    public static final byte W = 33;
    public static final byte X = 36;
    public static final byte Y = 37;
    public static final byte Z = 38;
    public static final byte a0 = 39;
    public static final byte b0 = 41;
    public static final byte c0 = 42;
    public static final byte d0 = 43;
    public static final byte e0 = 44;
    public static final byte f0 = 45;
    public static final byte g0 = 46;
    public static final byte h0 = 47;
    public long A;
    public final int k;
    public final int l;
    public final int m;
    public final long n;

    @l1b
    public List<d93> q;

    @l1b
    public List<d93> r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public byte w;
    public byte x;
    public boolean z;
    public static final int[] O = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] P = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] Q = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] i0 = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, BuiltinOperator.GATHER_ND, 108, 109, BuiltinOperator.RANK, 111, 112, 113, 114, BuiltinOperator.MATRIX_SET_DIAG, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, uq9.t2, 9632};
    public static final int[] j0 = {uq9.D1, 176, u0d.w, 191, 8482, 162, uq9.t1, 9834, 224, 32, rb2.n, rb2.h, 234, uq9.z1, 244, uq9.B1};
    public static final int[] k0 = {zv6.u, 201, 211, lq3.j, 220, 252, 8216, 161, 42, 39, 8212, cea.F, 8480, 8226, 8220, 8221, u0d.x, rb2.r, u8c.b, 200, 202, 203, 235, qm2.o, qm2.q, 239, rb2.p, 217, 249, 219, 171, uq9.q2};
    public static final int[] l0 = {rb2.s, rb2.i, 205, qm2.m, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, rb2.t, rb2.j, 214, 246, 223, uq9.A1, 164, 9474, 197, rb2.k, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] m0 = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final o0c j = new o0c();
    public final ArrayList<a> o = new ArrayList<>();
    public a p = new a(0, 4);
    public int y = 0;

    public static final class a {
        public static final int i = 32;
        public static final int j = 15;
        public final List<C0342a> a = new ArrayList();
        public final List<SpannableString> b = new ArrayList();
        public final StringBuilder c = new StringBuilder();
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;

        /* JADX INFO: renamed from: er1$a$a, reason: collision with other inner class name */
        public static class C0342a {
            public final int a;
            public final boolean b;
            public int c;

            public C0342a(int i, boolean z, int i2) {
                this.a = i;
                this.b = z;
                this.c = i2;
            }
        }

        public a(int i2, int i3) {
            reset(i2);
            this.h = i3;
        }

        private SpannableString buildCurrentLine() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
            int length = spannableStringBuilder.length();
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = 0;
            int i7 = 0;
            boolean z = false;
            while (i6 < this.a.size()) {
                C0342a c0342a = this.a.get(i6);
                boolean z2 = c0342a.b;
                int i8 = c0342a.a;
                if (i8 != 8) {
                    boolean z3 = i8 == 7;
                    if (i8 != 7) {
                        i5 = er1.Q[i8];
                    }
                    z = z3;
                }
                int i9 = c0342a.c;
                i6++;
                if (i9 != (i6 < this.a.size() ? this.a.get(i6).c : length)) {
                    if (i2 != -1 && !z2) {
                        setUnderlineSpan(spannableStringBuilder, i2, i9);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i9;
                    }
                    if (i3 != -1 && !z) {
                        setItalicSpan(spannableStringBuilder, i3, i9);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i9;
                    }
                    if (i5 != i4) {
                        setColorSpan(spannableStringBuilder, i7, i9, i4);
                        i4 = i5;
                        i7 = i9;
                    }
                }
            }
            if (i2 != -1 && i2 != length) {
                setUnderlineSpan(spannableStringBuilder, i2, length);
            }
            if (i3 != -1 && i3 != length) {
                setItalicSpan(spannableStringBuilder, i3, length);
            }
            if (i7 != length) {
                setColorSpan(spannableStringBuilder, i7, length, i4);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void setColorSpan(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4) {
            if (i4 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i2, i3, 33);
        }

        private static void setItalicSpan(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i2, i3, 33);
        }

        private static void setUnderlineSpan(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }

        public void append(char c) {
            if (this.c.length() < 32) {
                this.c.append(c);
            }
        }

        public void backspace() {
            int length = this.c.length();
            if (length > 0) {
                this.c.delete(length - 1, length);
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    C0342a c0342a = this.a.get(size);
                    int i2 = c0342a.c;
                    if (i2 != length) {
                        return;
                    }
                    c0342a.c = i2 - 1;
                }
            }
        }

        @l1b
        public d93 build(int i2) {
            float f;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.b.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) buildCurrentLine());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i4 = this.e + this.f;
            int length = (32 - i4) - spannableStringBuilder.length();
            int i5 = i4 - length;
            if (i2 == Integer.MIN_VALUE) {
                i2 = (this.g != 2 || (Math.abs(i5) >= 3 && length >= 0)) ? (this.g != 2 || i5 <= 0) ? 0 : 2 : 1;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    i4 = 32 - length;
                }
                f = ((i4 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i6 = this.d;
            if (i6 > 7) {
                i6 -= 17;
            } else if (this.g == 1) {
                i6 -= this.h - 1;
            }
            return new d93.c().setText(spannableStringBuilder).setTextAlignment(Layout.Alignment.ALIGN_NORMAL).setLine(i6, 1).setPosition(f).setPositionAnchor(i2).build();
        }

        public boolean isEmpty() {
            return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
        }

        public void reset(int i2) {
            this.g = i2;
            this.a.clear();
            this.b.clear();
            this.c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void rollUp() {
            this.b.add(buildCurrentLine());
            this.c.setLength(0);
            this.a.clear();
            int iMin = Math.min(this.h, this.d);
            while (this.b.size() >= iMin) {
                this.b.remove(0);
            }
        }

        public void setCaptionMode(int i2) {
            this.g = i2;
        }

        public void setCaptionRowCount(int i2) {
            this.h = i2;
        }

        public void setStyle(int i2, boolean z) {
            this.a.add(new C0342a(i2, z, this.c.length()));
        }
    }

    public er1(String str, int i, long j) {
        if (j != ij1.b) {
            r80.checkArgument(j >= B);
            this.n = j * 1000;
        } else {
            this.n = ij1.b;
        }
        this.k = hfa.F0.equals(str) ? 2 : 3;
        if (i == 1) {
            this.m = 0;
            this.l = 0;
        } else if (i == 2) {
            this.m = 1;
            this.l = 0;
        } else if (i == 3) {
            this.m = 0;
            this.l = 1;
        } else if (i != 4) {
            q49.w(C, "Invalid channel. Defaulting to CC1.");
            this.m = 0;
            this.l = 0;
        } else {
            this.m = 1;
            this.l = 1;
        }
        setCaptionMode(0);
        resetCueBuilders();
        this.z = true;
        this.A = ij1.b;
    }

    private static char getBasicChar(byte b) {
        return (char) i0[(b & 127) - 32];
    }

    private static int getChannel(byte b) {
        return (b >> 3) & 1;
    }

    private List<d93> getDisplayCues() {
        int size = this.o.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            d93 d93VarBuild = this.o.get(i).build(Integer.MIN_VALUE);
            arrayList.add(d93VarBuild);
            if (d93VarBuild != null) {
                iMin = Math.min(iMin, d93VarBuild.i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            d93 d93Var = (d93) arrayList.get(i2);
            if (d93Var != null) {
                if (d93Var.i != iMin) {
                    d93Var = (d93) r80.checkNotNull(this.o.get(i2).build(iMin));
                }
                arrayList2.add(d93Var);
            }
        }
        return arrayList2;
    }

    private static char getExtendedEsFrChar(byte b) {
        return (char) k0[b & 31];
    }

    private static char getExtendedPtDeChar(byte b) {
        return (char) l0[b & 31];
    }

    private static char getExtendedWestEuropeanChar(byte b, byte b2) {
        return (b & 1) == 0 ? getExtendedEsFrChar(b2) : getExtendedPtDeChar(b2);
    }

    private static char getSpecialNorthAmericanChar(byte b) {
        return (char) j0[b & 15];
    }

    private void handleMidrowCtrl(byte b) {
        this.p.append(' ');
        this.p.setStyle((b >> 1) & 7, (b & 1) == 1);
    }

    private void handleMiscCode(byte b) {
        if (b == 32) {
            setCaptionMode(2);
            return;
        }
        if (b == 41) {
            setCaptionMode(3);
            return;
        }
        switch (b) {
            case 37:
                setCaptionMode(1);
                setCaptionRowCount(2);
                break;
            case 38:
                setCaptionMode(1);
                setCaptionRowCount(3);
                break;
            case 39:
                setCaptionMode(1);
                setCaptionRowCount(4);
                break;
            default:
                int i = this.s;
                if (i != 0) {
                    if (b != 33) {
                        switch (b) {
                            case 44:
                                this.q = Collections.emptyList();
                                int i2 = this.s;
                                if (i2 == 1 || i2 == 3) {
                                    resetCueBuilders();
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.p.isEmpty()) {
                                    this.p.rollUp();
                                    break;
                                }
                                break;
                            case 46:
                                resetCueBuilders();
                                break;
                            case 47:
                                this.q = getDisplayCues();
                                resetCueBuilders();
                                break;
                        }
                    } else {
                        this.p.backspace();
                        break;
                    }
                }
                break;
        }
    }

    private void handlePreambleAddressCode(byte b, byte b2) {
        int i = O[b & 7];
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.p.d) {
            if (this.s != 1 && !this.p.isEmpty()) {
                a aVar = new a(this.s, this.t);
                this.p = aVar;
                this.o.add(aVar);
            }
            this.p.d = i;
        }
        boolean z = (b2 & 16) == 16;
        boolean z2 = (b2 & 1) == 1;
        int i2 = (b2 >> 1) & 7;
        this.p.setStyle(z ? 8 : i2, z2);
        if (z) {
            this.p.e = P[i2];
        }
    }

    private static boolean isCtrlCode(byte b) {
        return (b & 224) == 0;
    }

    private static boolean isExtendedWestEuropeanChar(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    private static boolean isMidrowCtrlCode(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    private static boolean isMiscCode(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    private static boolean isPreambleAddressCode(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & b15.o7) == 64;
    }

    private static boolean isRepeatable(byte b) {
        return (b & 240) == 16;
    }

    private boolean isRepeatedCommand(boolean z, byte b, byte b2) {
        if (!z || !isRepeatable(b)) {
            this.v = false;
        } else {
            if (this.v && this.w == b && this.x == b2) {
                this.v = false;
                return true;
            }
            this.v = true;
            this.w = b;
            this.x = b2;
        }
        return false;
    }

    private static boolean isServiceSwitchCommand(byte b) {
        return (b & 246) == 20;
    }

    private static boolean isSpecialNorthAmericanChar(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    private static boolean isTabCtrlCode(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    private static boolean isXdsControlCode(byte b) {
        return 1 <= b && b <= 15;
    }

    private void maybeUpdateIsInCaptionService(byte b, byte b2) {
        if (isXdsControlCode(b)) {
            this.z = false;
            return;
        }
        if (isServiceSwitchCommand(b)) {
            if (b2 != 32 && b2 != 47) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 42:
                            case 43:
                                this.z = false;
                                break;
                        }
                }
            }
            this.z = true;
        }
    }

    private void resetCueBuilders() {
        this.p.reset(this.s);
        this.o.clear();
        this.o.add(this.p);
    }

    private void setCaptionMode(int i) {
        int i2 = this.s;
        if (i2 == i) {
            return;
        }
        this.s = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.o.size(); i3++) {
                this.o.get(i3).setCaptionMode(i);
            }
            return;
        }
        resetCueBuilders();
        if (i2 == 3 || i == 1 || i == 0) {
            this.q = Collections.emptyList();
        }
    }

    private void setCaptionRowCount(int i) {
        this.t = i;
        this.p.setCaptionRowCount(i);
    }

    private boolean shouldClearStuckCaptions() {
        return (this.n == ij1.b || this.A == ij1.b || d() - this.A < this.n) ? false : true;
    }

    private boolean updateAndVerifyCurrentChannel(byte b) {
        if (isCtrlCode(b)) {
            this.y = getChannel(b);
        }
        return this.y == this.m;
    }

    @Override // defpackage.ir1
    public npf a() {
        List<d93> list = this.q;
        this.r = list;
        return new jr1((List) r80.checkNotNull(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // defpackage.ir1
    public void b(tpf tpfVar) {
        boolean z;
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(tpfVar.d);
        this.j.reset(byteBuffer.array(), byteBuffer.limit());
        boolean z2 = false;
        while (true) {
            int iBytesLeft = this.j.bytesLeft();
            int i = this.k;
            if (iBytesLeft < i) {
                break;
            }
            int unsignedByte = i == 2 ? -4 : this.j.readUnsignedByte();
            int unsignedByte2 = this.j.readUnsignedByte();
            int unsignedByte3 = this.j.readUnsignedByte();
            if ((unsignedByte & 2) == 0 && (unsignedByte & 1) == this.l) {
                byte b = (byte) (unsignedByte2 & 127);
                byte b2 = (byte) (unsignedByte3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z3 = this.u;
                    if ((unsignedByte & 4) == 4) {
                        boolean[] zArr = m0;
                        if (zArr[unsignedByte2] && zArr[unsignedByte3]) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    this.u = z;
                    if (!isRepeatedCommand(z, b, b2)) {
                        if (this.u) {
                            maybeUpdateIsInCaptionService(b, b2);
                            if (this.z && updateAndVerifyCurrentChannel(b)) {
                                if (!isCtrlCode(b)) {
                                    this.p.append(getBasicChar(b));
                                    if ((b2 & 224) != 0) {
                                        this.p.append(getBasicChar(b2));
                                    }
                                } else if (isSpecialNorthAmericanChar(b, b2)) {
                                    this.p.append(getSpecialNorthAmericanChar(b2));
                                } else if (isExtendedWestEuropeanChar(b, b2)) {
                                    this.p.backspace();
                                    this.p.append(getExtendedWestEuropeanChar(b, b2));
                                } else if (isMidrowCtrlCode(b, b2)) {
                                    handleMidrowCtrl(b2);
                                } else if (isPreambleAddressCode(b, b2)) {
                                    handlePreambleAddressCode(b, b2);
                                } else if (isTabCtrlCode(b, b2)) {
                                    this.p.f = b2 - 32;
                                } else if (isMiscCode(b, b2)) {
                                    handleMiscCode(b2);
                                }
                                z2 = true;
                            }
                        } else if (z3) {
                            resetCueBuilders();
                            z2 = true;
                        }
                    }
                }
            }
        }
        if (z2) {
            int i2 = this.s;
            if (i2 == 1 || i2 == 3) {
                this.q = getDisplayCues();
                this.A = d();
            }
        }
    }

    @Override // defpackage.ir1, defpackage.wj3
    @l1b
    public /* bridge */ /* synthetic */ tpf dequeueInputBuffer() throws ppf {
        return super.dequeueInputBuffer();
    }

    @Override // defpackage.ir1
    public boolean e() {
        return this.q != this.r;
    }

    @Override // defpackage.ir1, defpackage.wj3
    public void flush() {
        super.flush();
        this.q = null;
        this.r = null;
        setCaptionMode(0);
        setCaptionRowCount(4);
        resetCueBuilders();
        this.u = false;
        this.v = false;
        this.w = (byte) 0;
        this.x = (byte) 0;
        this.y = 0;
        this.z = true;
        this.A = ij1.b;
    }

    @Override // defpackage.ir1, defpackage.wj3
    public String getName() {
        return C;
    }

    @Override // defpackage.ir1
    public /* bridge */ /* synthetic */ void queueInputBuffer(tpf tpfVar) throws ppf {
        super.queueInputBuffer(tpfVar);
    }

    @Override // defpackage.ir1, defpackage.wj3
    public void release() {
    }

    @Override // defpackage.ir1, defpackage.opf
    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }

    @Override // defpackage.ir1, defpackage.wj3
    @l1b
    public upf dequeueOutputBuffer() throws ppf {
        upf upfVarC;
        upf upfVarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (upfVarDequeueOutputBuffer != null) {
            return upfVarDequeueOutputBuffer;
        }
        if (!shouldClearStuckCaptions() || (upfVarC = c()) == null) {
            return null;
        }
        this.q = Collections.emptyList();
        this.A = ij1.b;
        upfVarC.setContent(d(), a(), Long.MAX_VALUE);
        return upfVarC;
    }
}
