package defpackage;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gr1 extends ir1 {
    public static final int A = 127;
    public static final int A0 = 48;
    public static final int B = 159;
    public static final int B0 = 49;
    public static final int C = 255;
    public static final int C0 = 50;
    public static final int D = 31;
    public static final int D0 = 51;
    public static final int E = 127;
    public static final int E0 = 52;
    public static final int F = 159;
    public static final int F0 = 53;
    public static final int G = 255;
    public static final int G0 = 57;
    public static final int H = 0;
    public static final int H0 = 58;
    public static final int I = 3;
    public static final int I0 = 60;
    public static final int J = 8;
    public static final int J0 = 61;
    public static final int K = 12;
    public static final int K0 = 63;
    public static final int L = 13;
    public static final int L0 = 118;
    public static final int M = 14;
    public static final int M0 = 119;
    public static final int N = 16;
    public static final int N0 = 120;
    public static final int O = 17;
    public static final int O0 = 121;
    public static final int P = 23;
    public static final int P0 = 122;
    public static final int Q = 24;
    public static final int Q0 = 123;
    public static final int R = 31;
    public static final int R0 = 124;
    public static final int S = 128;
    public static final int S0 = 125;
    public static final int T = 129;
    public static final int T0 = 126;
    public static final int U = 130;
    public static final int U0 = 127;
    public static final int V = 131;
    public static final int W = 132;
    public static final int X = 133;
    public static final int Y = 134;
    public static final int Z = 135;
    public static final int a0 = 136;
    public static final int b0 = 137;
    public static final int c0 = 138;
    public static final int d0 = 139;
    public static final int e0 = 140;
    public static final int f0 = 141;
    public static final int g0 = 142;
    public static final int h0 = 143;
    public static final int i0 = 144;
    public static final int j0 = 145;
    public static final int k0 = 146;
    public static final int l0 = 151;
    public static final int m0 = 152;
    public static final int n0 = 153;
    public static final int o0 = 154;
    public static final int p0 = 155;
    public static final int q0 = 156;
    public static final int r0 = 157;
    public static final int s0 = 158;
    public static final int t0 = 159;
    public static final String u = "Cea708Decoder";
    public static final int u0 = 127;
    public static final int v = 8;
    public static final int v0 = 32;
    public static final int w = 2;
    public static final int w0 = 33;
    public static final int x = 3;
    public static final int x0 = 37;
    public static final int y = 4;
    public static final int y0 = 42;
    public static final int z = 31;
    public static final int z0 = 44;
    public final o0c j = new o0c();
    public final n0c k = new n0c();
    public int l = -1;
    public final boolean m;
    public final int n;
    public final b[] o;
    public b p;

    @l1b
    public List<d93> q;

    @l1b
    public List<d93> r;

    @l1b
    public c s;
    public int t;

    public static final class a {
        public static final Comparator<a> c = new Comparator() { // from class: fr1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return gr1.a.lambda$static$0((gr1.a) obj, (gr1.a) obj2);
            }
        };
        public final d93 a;
        public final int b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            d93.c size = new d93.c().setText(charSequence).setTextAlignment(alignment).setLine(f, i).setLineAnchor(i2).setPosition(f2).setPositionAnchor(i3).setSize(f3);
            if (z) {
                size.setWindowColor(i4);
            }
            this.a = size.build();
            this.b = i5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$static$0(a aVar, a aVar2) {
            return Integer.compare(aVar2.b, aVar.b);
        }
    }

    public static final class b {
        public static final int A = 0;
        public static final int B = 1;
        public static final int C = 2;
        public static final int D = 3;
        public static final int E = 0;
        public static final int F = 1;
        public static final int G = 2;
        public static final int H = 3;
        public static final int I = 0;
        public static final int J = 3;
        public static final int K = getArgbColorFromCeaColor(2, 2, 2, 0);
        public static final int L;
        public static final int M;
        public static final int N = 1;
        public static final int O = 0;
        public static final int P = 1;
        public static final int Q = 2;
        public static final int R = 3;
        public static final int S = 4;
        public static final int T = 1;
        public static final int[] U;
        public static final int[] V;
        public static final int[] W;
        public static final boolean[] X;
        public static final int[] Y;
        public static final int[] Z;
        public static final int[] a0;
        public static final int[] b0;
        public static final int v = 99;
        public static final int w = 74;
        public static final int x = 209;
        public static final int y = 4;
        public static final int z = 15;
        public final List<SpannableString> a = new ArrayList();
        public final SpannableStringBuilder b = new SpannableStringBuilder();
        public boolean c;
        public boolean d;
        public int e;
        public boolean f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;

        static {
            int argbColorFromCeaColor = getArgbColorFromCeaColor(0, 0, 0, 0);
            L = argbColorFromCeaColor;
            int argbColorFromCeaColor2 = getArgbColorFromCeaColor(0, 0, 0, 3);
            M = argbColorFromCeaColor2;
            U = new int[]{0, 0, 0, 0, 0, 2, 0};
            V = new int[]{0, 0, 0, 0, 0, 0, 2};
            W = new int[]{3, 3, 3, 3, 3, 3, 1};
            X = new boolean[]{false, false, false, true, true, true, false};
            Y = new int[]{argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor};
            Z = new int[]{0, 1, 2, 3, 4, 3, 4};
            a0 = new int[]{0, 0, 0, 0, 0, 3, 3};
            b0 = new int[]{argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor2};
        }

        public b() {
            reset();
        }

        public static int getArgbColorFromCeaColor(int i, int i2, int i3) {
            return getArgbColorFromCeaColor(i, i2, i3, 0);
        }

        public void append(char c) {
            if (c != '\n') {
                this.b.append(c);
                return;
            }
            this.a.add(buildSpannableString());
            this.b.clear();
            if (this.o != -1) {
                this.o = 0;
            }
            if (this.p != -1) {
                this.p = 0;
            }
            if (this.q != -1) {
                this.q = 0;
            }
            if (this.s != -1) {
                this.s = 0;
            }
            while (true) {
                if (this.a.size() < this.j && this.a.size() < 15) {
                    this.u = this.a.size();
                    return;
                }
                this.a.remove(0);
            }
        }

        public void backspace() {
            int length = this.b.length();
            if (length > 0) {
                this.b.delete(length - 1, length);
            }
        }

        @l1b
        public a build() {
            Layout.Alignment alignment;
            float f;
            float f2;
            if (isEmpty()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < this.a.size(); i++) {
                spannableStringBuilder.append((CharSequence) this.a.get(i));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) buildSpannableString());
            int i2 = this.k;
            if (i2 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i2 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.k);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f) {
                f = this.h / 99.0f;
                f2 = this.g / 99.0f;
            } else {
                f = this.h / 209.0f;
                f2 = this.g / 74.0f;
            }
            float f3 = (f * 0.9f) + 0.05f;
            float f4 = (f2 * 0.9f) + 0.05f;
            int i3 = this.i;
            return new a(spannableStringBuilder, alignment2, f4, 0, i3 / 3 == 0 ? 0 : i3 / 3 == 1 ? 1 : 2, f3, i3 % 3 == 0 ? 0 : i3 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.n != L, this.n, this.e);
        }

        public SpannableString buildSpannableString() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.o, length, 33);
                }
                if (this.p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.p, length, 33);
                }
                if (this.q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.r), this.q, length, 33);
                }
                if (this.s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.t), this.s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void clear() {
            this.a.clear();
            this.b.clear();
            this.o = -1;
            this.p = -1;
            this.q = -1;
            this.s = -1;
            this.u = 0;
        }

        public void defineWindow(boolean z2, int i, boolean z3, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.c = true;
            this.d = z2;
            this.e = i;
            this.f = z3;
            this.g = i2;
            this.h = i3;
            this.i = i5;
            int i8 = i4 + 1;
            if (this.j != i8) {
                this.j = i8;
                while (true) {
                    if (this.a.size() < this.j && this.a.size() < 15) {
                        break;
                    } else {
                        this.a.remove(0);
                    }
                }
            }
            if (i6 != 0 && this.l != i6) {
                this.l = i6;
                int i9 = i6 - 1;
                setWindowAttributes(Y[i9], M, X[i9], 0, V[i9], W[i9], U[i9]);
            }
            if (i7 == 0 || this.m == i7) {
                return;
            }
            this.m = i7;
            int i10 = i7 - 1;
            setPenAttributes(0, 1, 1, false, false, a0[i10], Z[i10]);
            setPenColor(K, b0[i10], L);
        }

        public boolean isDefined() {
            return this.c;
        }

        public boolean isEmpty() {
            return !isDefined() || (this.a.isEmpty() && this.b.length() == 0);
        }

        public boolean isVisible() {
            return this.d;
        }

        public void reset() {
            clear();
            this.c = false;
            this.d = false;
            this.e = 4;
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 15;
            this.k = 0;
            this.l = 0;
            this.m = 0;
            int i = L;
            this.n = i;
            this.r = K;
            this.t = i;
        }

        public void setPenAttributes(int i, int i2, int i3, boolean z2, boolean z3, int i4, int i5) {
            if (this.o != -1) {
                if (!z2) {
                    this.b.setSpan(new StyleSpan(2), this.o, this.b.length(), 33);
                    this.o = -1;
                }
            } else if (z2) {
                this.o = this.b.length();
            }
            if (this.p == -1) {
                if (z3) {
                    this.p = this.b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.b.setSpan(new UnderlineSpan(), this.p, this.b.length(), 33);
                this.p = -1;
            }
        }

        public void setPenColor(int i, int i2, int i3) {
            if (this.q != -1 && this.r != i) {
                this.b.setSpan(new ForegroundColorSpan(this.r), this.q, this.b.length(), 33);
            }
            if (i != K) {
                this.q = this.b.length();
                this.r = i;
            }
            if (this.s != -1 && this.t != i2) {
                this.b.setSpan(new BackgroundColorSpan(this.t), this.s, this.b.length(), 33);
            }
            if (i2 != L) {
                this.s = this.b.length();
                this.t = i2;
            }
        }

        public void setPenLocation(int i, int i2) {
            if (this.u != i) {
                append('\n');
            }
            this.u = i;
        }

        public void setVisibility(boolean z2) {
            this.d = z2;
        }

        public void setWindowAttributes(int i, int i2, boolean z2, int i3, int i4, int i5, int i6) {
            this.n = i;
            this.k = i6;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int getArgbColorFromCeaColor(int i, int i2, int i3, int i4) {
            int i5;
            r80.checkIndex(i, 0, 4);
            r80.checkIndex(i2, 0, 4);
            r80.checkIndex(i3, 0, 4);
            r80.checkIndex(i4, 0, 4);
            if (i4 == 0 || i4 == 1) {
                i5 = 255;
            } else if (i4 == 2) {
                i5 = 127;
            } else if (i4 != 3) {
                i5 = 255;
            } else {
                i5 = 0;
            }
            return Color.argb(i5, i > 1 ? 255 : 0, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0);
        }
    }

    public static final class c {
        public final int a;
        public final int b;
        public final byte[] c;
        public int d = 0;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = new byte[(i2 * 2) - 1];
        }
    }

    public gr1(int i, @l1b List<byte[]> list) {
        this.n = i == -1 ? 1 : i;
        this.m = list != null && m42.parseCea708InitializationData(list);
        this.o = new b[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.o[i2] = new b();
        }
        this.p = this.o[0];
    }

    private void finalizeCurrentPacket() {
        if (this.s == null) {
            return;
        }
        processCurrentPacket();
        this.s = null;
    }

    private List<d93> getDisplayCues() {
        a aVarBuild;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.o[i].isEmpty() && this.o[i].isVisible() && (aVarBuild = this.o[i].build()) != null) {
                arrayList.add(aVarBuild);
            }
        }
        Collections.sort(arrayList, a.c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((a) arrayList.get(i2)).a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void handleC0Command(int i) {
        if (i != 0) {
            if (i == 3) {
                this.q = getDisplayCues();
            }
            if (i == 8) {
                this.p.backspace();
                return;
            }
            switch (i) {
                case 12:
                    resetCueBuilders();
                    break;
                case 13:
                    this.p.append('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        q49.w(u, "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.k.skipBits(8);
                    } else if (i >= 24 && i <= 31) {
                        q49.w(u, "Currently unsupported COMMAND_P16 Command: " + i);
                        this.k.skipBits(16);
                    } else {
                        q49.w(u, "Invalid C0 command: " + i);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void handleC1Command(int i) {
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.t != i3) {
                    this.t = i3;
                    this.p = this.o[i3];
                }
                break;
            case 136:
                while (i2 <= 8) {
                    if (this.k.readBit()) {
                        this.o[8 - i2].clear();
                    }
                    i2++;
                }
                break;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.k.readBit()) {
                        this.o[8 - i4].setVisibility(true);
                    }
                }
                break;
            case 138:
                while (i2 <= 8) {
                    if (this.k.readBit()) {
                        this.o[8 - i2].setVisibility(false);
                    }
                    i2++;
                }
                break;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.k.readBit()) {
                        b bVar = this.o[8 - i5];
                        bVar.setVisibility(!bVar.isVisible());
                    }
                }
                break;
            case 140:
                while (i2 <= 8) {
                    if (this.k.readBit()) {
                        this.o[8 - i2].reset();
                    }
                    i2++;
                }
                break;
            case 141:
                this.k.skipBits(8);
                break;
            case 142:
                break;
            case 143:
                resetCueBuilders();
                break;
            case 144:
                if (this.p.isDefined()) {
                    handleSetPenAttributes();
                } else {
                    this.k.skipBits(16);
                }
                break;
            case 145:
                if (this.p.isDefined()) {
                    handleSetPenColor();
                } else {
                    this.k.skipBits(24);
                }
                break;
            case 146:
                if (this.p.isDefined()) {
                    handleSetPenLocation();
                } else {
                    this.k.skipBits(16);
                }
                break;
            case BuiltinOperator.BUCKETIZE /* 147 */:
            case 148:
            case 149:
            case 150:
            default:
                q49.w(u, "Invalid C1 command: " + i);
                break;
            case 151:
                if (this.p.isDefined()) {
                    handleSetWindowAttributes();
                } else {
                    this.k.skipBits(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i6 = i - 152;
                handleDefineWindow(i6);
                if (this.t != i6) {
                    this.t = i6;
                    this.p = this.o[i6];
                }
                break;
        }
    }

    private void handleC2Command(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.k.skipBits(8);
        } else if (i <= 23) {
            this.k.skipBits(16);
        } else if (i <= 31) {
            this.k.skipBits(24);
        }
    }

    private void handleC3Command(int i) {
        if (i <= 135) {
            this.k.skipBits(32);
            return;
        }
        if (i <= 143) {
            this.k.skipBits(40);
        } else if (i <= 159) {
            this.k.skipBits(2);
            this.k.skipBits(this.k.readBits(6) * 8);
        }
    }

    private void handleDefineWindow(int i) {
        b bVar = this.o[i];
        this.k.skipBits(2);
        boolean bit = this.k.readBit();
        this.k.skipBits(2);
        int bits = this.k.readBits(3);
        boolean bit2 = this.k.readBit();
        int bits2 = this.k.readBits(7);
        int bits3 = this.k.readBits(8);
        int bits4 = this.k.readBits(4);
        int bits5 = this.k.readBits(4);
        this.k.skipBits(2);
        this.k.skipBits(6);
        this.k.skipBits(2);
        bVar.defineWindow(bit, bits, bit2, bits2, bits3, bits5, bits4, this.k.readBits(3), this.k.readBits(3));
    }

    private void handleG0Character(int i) {
        if (i == 127) {
            this.p.append((char) 9835);
        } else {
            this.p.append((char) (i & 255));
        }
    }

    private void handleG1Character(int i) {
        this.p.append((char) (i & 255));
    }

    private void handleG2Character(int i) {
        if (i == 32) {
            this.p.append(' ');
        }
        if (i == 33) {
            this.p.append(rwg.g);
            return;
        }
        if (i == 37) {
            this.p.append(rwg.F);
            return;
        }
        if (i == 42) {
            this.p.append((char) 352);
            return;
        }
        if (i == 44) {
            this.p.append((char) 338);
            return;
        }
        if (i == 63) {
            this.p.append((char) 376);
            return;
        }
        if (i == 57) {
            this.p.append(rwg.J);
            return;
        }
        if (i == 58) {
            this.p.append((char) 353);
            return;
        }
        if (i == 60) {
            this.p.append((char) 339);
            return;
        }
        if (i == 61) {
            this.p.append((char) 8480);
            return;
        }
        switch (i) {
            case 48:
                this.p.append((char) 9608);
                break;
            case 49:
                this.p.append(rwg.w);
                break;
            case 50:
                this.p.append(rwg.x);
                break;
            case 51:
                this.p.append(rwg.z);
                break;
            case 52:
                this.p.append(rwg.A);
                break;
            case 53:
                this.p.append((char) 8226);
                break;
            default:
                switch (i) {
                    case 118:
                        this.p.append((char) 8539);
                        break;
                    case 119:
                        this.p.append((char) 8540);
                        break;
                    case 120:
                        this.p.append((char) 8541);
                        break;
                    case 121:
                        this.p.append((char) 8542);
                        break;
                    case 122:
                        this.p.append((char) 9474);
                        break;
                    case 123:
                        this.p.append((char) 9488);
                        break;
                    case 124:
                        this.p.append((char) 9492);
                        break;
                    case 125:
                        this.p.append((char) 9472);
                        break;
                    case 126:
                        this.p.append((char) 9496);
                        break;
                    case 127:
                        this.p.append((char) 9484);
                        break;
                    default:
                        q49.w(u, "Invalid G2 character: " + i);
                        break;
                }
                break;
        }
    }

    private void handleG3Character(int i) {
        if (i == 160) {
            this.p.append((char) 13252);
            return;
        }
        q49.w(u, "Invalid G3 character: " + i);
        this.p.append('_');
    }

    private void handleSetPenAttributes() {
        this.p.setPenAttributes(this.k.readBits(4), this.k.readBits(2), this.k.readBits(2), this.k.readBit(), this.k.readBit(), this.k.readBits(3), this.k.readBits(3));
    }

    private void handleSetPenColor() {
        int argbColorFromCeaColor = b.getArgbColorFromCeaColor(this.k.readBits(2), this.k.readBits(2), this.k.readBits(2), this.k.readBits(2));
        int argbColorFromCeaColor2 = b.getArgbColorFromCeaColor(this.k.readBits(2), this.k.readBits(2), this.k.readBits(2), this.k.readBits(2));
        this.k.skipBits(2);
        this.p.setPenColor(argbColorFromCeaColor, argbColorFromCeaColor2, b.getArgbColorFromCeaColor(this.k.readBits(2), this.k.readBits(2), this.k.readBits(2)));
    }

    private void handleSetPenLocation() {
        this.k.skipBits(4);
        int bits = this.k.readBits(4);
        this.k.skipBits(2);
        this.p.setPenLocation(bits, this.k.readBits(6));
    }

    private void handleSetWindowAttributes() {
        int argbColorFromCeaColor = b.getArgbColorFromCeaColor(this.k.readBits(2), this.k.readBits(2), this.k.readBits(2), this.k.readBits(2));
        int bits = this.k.readBits(2);
        int argbColorFromCeaColor2 = b.getArgbColorFromCeaColor(this.k.readBits(2), this.k.readBits(2), this.k.readBits(2));
        if (this.k.readBit()) {
            bits |= 4;
        }
        boolean bit = this.k.readBit();
        int bits2 = this.k.readBits(2);
        int bits3 = this.k.readBits(2);
        int bits4 = this.k.readBits(2);
        this.k.skipBits(8);
        this.p.setWindowAttributes(argbColorFromCeaColor, argbColorFromCeaColor2, bit, bits, bits2, bits3, bits4);
    }

    @wmd({"currentDtvCcPacket"})
    private void processCurrentPacket() {
        c cVar = this.s;
        if (cVar.d != (cVar.b * 2) - 1) {
            q49.d(u, "DtvCcPacket ended prematurely; size is " + ((this.s.b * 2) - 1) + ", but current index is " + this.s.d + " (sequence number " + this.s.a + ");");
        }
        n0c n0cVar = this.k;
        c cVar2 = this.s;
        n0cVar.reset(cVar2.c, cVar2.d);
        boolean z2 = false;
        while (this.k.bitsLeft() > 0) {
            int bits = this.k.readBits(3);
            int bits2 = this.k.readBits(5);
            if (bits == 7) {
                this.k.skipBits(2);
                bits = this.k.readBits(6);
                if (bits < 7) {
                    q49.w(u, "Invalid extended service number: " + bits);
                }
            }
            if (bits2 == 0) {
                if (bits == 0) {
                    break;
                }
                q49.w(u, "serviceNumber is non-zero (" + bits + ") when blockSize is 0");
                break;
            }
            if (bits != this.n) {
                this.k.skipBytes(bits2);
            } else {
                int position = this.k.getPosition() + (bits2 * 8);
                while (this.k.getPosition() < position) {
                    int bits3 = this.k.readBits(8);
                    if (bits3 == 16) {
                        int bits4 = this.k.readBits(8);
                        if (bits4 <= 31) {
                            handleC2Command(bits4);
                        } else {
                            if (bits4 <= 127) {
                                handleG2Character(bits4);
                            } else if (bits4 <= 159) {
                                handleC3Command(bits4);
                            } else if (bits4 <= 255) {
                                handleG3Character(bits4);
                            } else {
                                q49.w(u, "Invalid extended command: " + bits4);
                            }
                            z2 = true;
                        }
                    } else if (bits3 <= 31) {
                        handleC0Command(bits3);
                    } else {
                        if (bits3 <= 127) {
                            handleG0Character(bits3);
                        } else if (bits3 <= 159) {
                            handleC1Command(bits3);
                        } else if (bits3 <= 255) {
                            handleG1Character(bits3);
                        } else {
                            q49.w(u, "Invalid base command: " + bits3);
                        }
                        z2 = true;
                    }
                }
            }
        }
        if (z2) {
            this.q = getDisplayCues();
        }
    }

    private void resetCueBuilders() {
        for (int i = 0; i < 8; i++) {
            this.o[i].reset();
        }
    }

    @Override // defpackage.ir1
    public npf a() {
        List<d93> list = this.q;
        this.r = list;
        return new jr1((List) r80.checkNotNull(list));
    }

    @Override // defpackage.ir1
    public void b(tpf tpfVar) {
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(tpfVar.d);
        this.j.reset(byteBuffer.array(), byteBuffer.limit());
        while (this.j.bytesLeft() >= 3) {
            int unsignedByte = this.j.readUnsignedByte();
            int i = unsignedByte & 3;
            boolean z2 = (unsignedByte & 4) == 4;
            byte unsignedByte2 = (byte) this.j.readUnsignedByte();
            byte unsignedByte3 = (byte) this.j.readUnsignedByte();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        finalizeCurrentPacket();
                        int i2 = (unsignedByte2 & b15.o7) >> 6;
                        int i3 = this.l;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            resetCueBuilders();
                            q49.w(u, "Sequence number discontinuity. previous=" + this.l + " current=" + i2);
                        }
                        this.l = i2;
                        int i4 = unsignedByte2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        c cVar = new c(i2, i4);
                        this.s = cVar;
                        byte[] bArr = cVar.c;
                        int i5 = cVar.d;
                        cVar.d = i5 + 1;
                        bArr[i5] = unsignedByte3;
                    } else {
                        r80.checkArgument(i == 2);
                        c cVar2 = this.s;
                        if (cVar2 == null) {
                            q49.e(u, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.c;
                            int i6 = cVar2.d;
                            int i7 = i6 + 1;
                            cVar2.d = i7;
                            bArr2[i6] = unsignedByte2;
                            cVar2.d = i6 + 2;
                            bArr2[i7] = unsignedByte3;
                        }
                    }
                    c cVar3 = this.s;
                    if (cVar3.d == (cVar3.b * 2) - 1) {
                        finalizeCurrentPacket();
                    }
                }
            }
        }
    }

    @Override // defpackage.ir1, defpackage.wj3
    @l1b
    public /* bridge */ /* synthetic */ tpf dequeueInputBuffer() throws ppf {
        return super.dequeueInputBuffer();
    }

    @Override // defpackage.ir1, defpackage.wj3
    @l1b
    public /* bridge */ /* synthetic */ upf dequeueOutputBuffer() throws ppf {
        return super.dequeueOutputBuffer();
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
        this.t = 0;
        this.p = this.o[0];
        resetCueBuilders();
        this.s = null;
    }

    @Override // defpackage.ir1, defpackage.wj3
    public String getName() {
        return u;
    }

    @Override // defpackage.ir1
    public /* bridge */ /* synthetic */ void queueInputBuffer(tpf tpfVar) throws ppf {
        super.queueInputBuffer(tpfVar);
    }

    @Override // defpackage.ir1, defpackage.wj3
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // defpackage.ir1, defpackage.opf
    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }
}
