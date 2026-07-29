package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class skh implements xpf {
    public static final int e = 2;
    public static final String f = "VobsubParser";
    public static final int g = 5000000;
    public final o0c a = new o0c();
    public final o0c b = new o0c();
    public final b c;

    @l1b
    public Inflater d;

    public static final class b {
        public static final int j = 0;
        public static final int k = 1;
        public static final int l = 2;
        public static final int m = 3;
        public static final int n = 4;
        public static final int o = 5;
        public static final int p = 6;
        public static final int q = 255;
        public boolean b;
        public boolean c;
        public int[] d;
        public int e;
        public int f;

        @l1b
        public Rect g;
        public final int[] a = new int[4];
        public int h = -1;
        public int i = -1;

        public static final class a {
            public int a;
            public int b;

            private a() {
            }
        }

        private static int getColor(int[] iArr, int i) {
            return (i < 0 || i >= iArr.length) ? iArr[0] : iArr[i];
        }

        private static int parseColor(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException unused) {
                return 0;
            }
        }

        private void parseControl(int[] iArr, o0c o0cVar, int i) {
            while (o0cVar.getPosition() < i && o0cVar.bytesLeft() > 0) {
                switch (o0cVar.readUnsignedByte()) {
                    case 0:
                    case 1:
                    case 2:
                        break;
                    case 3:
                        if (!parseControlColors(iArr, o0cVar)) {
                            return;
                        }
                        break;
                    case 4:
                        if (!parseControlAlpha(o0cVar)) {
                            return;
                        }
                        break;
                    case 5:
                        if (!parseControlArea(o0cVar)) {
                            return;
                        }
                        break;
                    case 6:
                        if (!parseControlOffsets(o0cVar)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
        }

        private boolean parseControlAlpha(o0c o0cVar) {
            if (o0cVar.bytesLeft() < 2 || !this.c) {
                return false;
            }
            int unsignedByte = o0cVar.readUnsignedByte();
            int unsignedByte2 = o0cVar.readUnsignedByte();
            int[] iArr = this.a;
            iArr[3] = setAlpha(iArr[3], unsignedByte >> 4);
            int[] iArr2 = this.a;
            iArr2[2] = setAlpha(iArr2[2], unsignedByte & 15);
            int[] iArr3 = this.a;
            iArr3[1] = setAlpha(iArr3[1], unsignedByte2 >> 4);
            int[] iArr4 = this.a;
            iArr4[0] = setAlpha(iArr4[0], unsignedByte2 & 15);
            return true;
        }

        private boolean parseControlArea(o0c o0cVar) {
            if (o0cVar.bytesLeft() < 6) {
                return false;
            }
            int unsignedByte = o0cVar.readUnsignedByte();
            int unsignedByte2 = o0cVar.readUnsignedByte();
            int i = (unsignedByte << 4) | (unsignedByte2 >> 4);
            int unsignedByte3 = ((unsignedByte2 & 15) << 8) | o0cVar.readUnsignedByte();
            int unsignedByte4 = o0cVar.readUnsignedByte();
            int unsignedByte5 = o0cVar.readUnsignedByte();
            this.g = new Rect(i, (unsignedByte4 << 4) | (unsignedByte5 >> 4), unsignedByte3 + 1, (o0cVar.readUnsignedByte() | ((unsignedByte5 & 15) << 8)) + 1);
            return true;
        }

        private boolean parseControlColors(int[] iArr, o0c o0cVar) {
            if (o0cVar.bytesLeft() < 2) {
                return false;
            }
            int unsignedByte = o0cVar.readUnsignedByte();
            int unsignedByte2 = o0cVar.readUnsignedByte();
            this.a[3] = getColor(iArr, unsignedByte >> 4);
            this.a[2] = getColor(iArr, unsignedByte & 15);
            this.a[1] = getColor(iArr, unsignedByte2 >> 4);
            this.a[0] = getColor(iArr, unsignedByte2 & 15);
            this.c = true;
            return true;
        }

        private boolean parseControlOffsets(o0c o0cVar) {
            if (o0cVar.bytesLeft() < 4) {
                return false;
            }
            this.h = o0cVar.readUnsignedShort();
            this.i = o0cVar.readUnsignedShort();
            return true;
        }

        private void parseRleData(n0c n0cVar, boolean z, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i = !z ? 1 : 0;
            int i2 = i * iWidth;
            a aVar = new a();
            while (true) {
                int i3 = 0;
                do {
                    parseRun(n0cVar, iWidth, aVar);
                    int iMin = Math.min(aVar.b, iWidth - i3);
                    if (iMin > 0) {
                        int i4 = i2 + iMin;
                        Arrays.fill(iArr, i2, i4, this.a[aVar.a]);
                        i3 += iMin;
                        i2 = i4;
                    }
                } while (i3 < iWidth);
                i += 2;
                if (i >= iHeight) {
                    return;
                }
                i2 = i * iWidth;
                n0cVar.byteAlign();
            }
        }

        private static void parseRun(n0c n0cVar, int i, a aVar) {
            int bits = 0;
            for (int i2 = 1; bits < i2 && i2 <= 64; i2 <<= 2) {
                if (n0cVar.bitsLeft() < 4) {
                    aVar.a = -1;
                    aVar.b = 0;
                    return;
                }
                bits = (bits << 4) | n0cVar.readBits(4);
            }
            aVar.a = bits & 3;
            if (bits >= 4) {
                i = bits >> 2;
            }
            aVar.b = i;
        }

        private static int setAlpha(int i, int i2) {
            return (i & 16777215) | ((i2 * 17) << 24);
        }

        @l1b
        public d93 build(o0c o0cVar) {
            Rect rect;
            if (this.d == null || !this.b || !this.c || (rect = this.g) == null || this.h == -1 || this.i == -1 || rect.width() < 2 || this.g.height() < 2) {
                return null;
            }
            Rect rect2 = this.g;
            int[] iArr = new int[rect2.width() * rect2.height()];
            n0c n0cVar = new n0c();
            o0cVar.setPosition(this.h);
            n0cVar.reset(o0cVar);
            parseRleData(n0cVar, true, rect2, iArr);
            o0cVar.setPosition(this.i);
            n0cVar.reset(o0cVar);
            parseRleData(n0cVar, false, rect2, iArr);
            return new d93.c().setBitmap(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888)).setPosition(rect2.left / this.e).setPositionAnchor(0).setLine(rect2.top / this.f, 0).setLineAnchor(0).setSize(rect2.width() / this.e).setBitmapHeight(rect2.height() / this.f).build();
        }

        public void parseIdx(String str) {
            for (String str2 : x8h.split(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrSplit = x8h.split(str2.substring(9), ",");
                    this.d = new int[strArrSplit.length];
                    for (int i = 0; i < strArrSplit.length; i++) {
                        this.d[i] = parseColor(strArrSplit[i].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrSplit2 = x8h.split(str2.substring(6).trim(), "x");
                    if (strArrSplit2.length == 2) {
                        try {
                            this.e = Integer.parseInt(strArrSplit2[0]);
                            this.f = Integer.parseInt(strArrSplit2[1]);
                            this.b = true;
                        } catch (RuntimeException e) {
                            q49.w(skh.f, "Parsing IDX failed", e);
                        }
                    }
                }
            }
        }

        public void parseSpu(o0c o0cVar) {
            int[] iArr = this.d;
            if (iArr == null || !this.b) {
                return;
            }
            o0cVar.skipBytes(o0cVar.readUnsignedShort() - 2);
            parseControl(iArr, o0cVar, o0cVar.readUnsignedShort());
        }

        public void reset() {
            this.c = false;
            this.g = null;
            this.h = -1;
            this.i = -1;
        }
    }

    public skh(List<byte[]> list) {
        b bVar = new b();
        this.c = bVar;
        bVar.parseIdx(new String(list.get(0), StandardCharsets.UTF_8));
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i, int i2, xpf.b bVar, qu2<m93> qu2Var) {
        this.a.reset(bArr, i2 + i);
        this.a.setPosition(i);
        d93 d93Var = parse();
        qu2Var.accept(new m93(d93Var != null ? qk7.of(d93Var) : qk7.of(), ij1.b, 5000000L));
    }

    @l1b
    private d93 parse() {
        if (this.d == null) {
            this.d = new Inflater();
        }
        if (x8h.maybeInflate(this.a, this.b, this.d)) {
            this.a.reset(this.b.getData(), this.b.limit());
        }
        this.c.reset();
        int iBytesLeft = this.a.bytesLeft();
        if (iBytesLeft < 2 || this.a.readUnsignedShort() != iBytesLeft) {
            return null;
        }
        this.c.parseSpu(this.a);
        return this.c.build(this.a);
    }
}
