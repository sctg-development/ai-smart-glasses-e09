package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sbc implements xpf {
    public static final int e = 2;
    public static final int f = 20;
    public static final int g = 21;
    public static final int h = 22;
    public static final int i = 128;
    public final o0c a = new o0c();
    public final o0c b = new o0c();
    public final a c = new a();

    @l1b
    public Inflater d;

    public static final class a {
        public final o0c a = new o0c();
        public final int[] b = new int[256];
        public boolean c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        /* JADX INFO: Access modifiers changed from: private */
        public void parseBitmapSection(o0c o0cVar, int i) {
            int unsignedInt24;
            if (i < 4) {
                return;
            }
            o0cVar.skipBytes(3);
            int i2 = i - 4;
            if ((o0cVar.readUnsignedByte() & 128) != 0) {
                if (i2 < 7 || (unsignedInt24 = o0cVar.readUnsignedInt24()) < 4) {
                    return;
                }
                this.h = o0cVar.readUnsignedShort();
                this.i = o0cVar.readUnsignedShort();
                this.a.reset(unsignedInt24 - 4);
                i2 = i - 11;
            }
            int position = this.a.getPosition();
            int iLimit = this.a.limit();
            if (position >= iLimit || i2 <= 0) {
                return;
            }
            int iMin = Math.min(i2, iLimit - position);
            o0cVar.readBytes(this.a.getData(), position, iMin);
            this.a.setPosition(position + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void parseIdentifierSection(o0c o0cVar, int i) {
            if (i < 19) {
                return;
            }
            this.d = o0cVar.readUnsignedShort();
            this.e = o0cVar.readUnsignedShort();
            o0cVar.skipBytes(11);
            this.f = o0cVar.readUnsignedShort();
            this.g = o0cVar.readUnsignedShort();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void parsePaletteSection(o0c o0cVar, int i) {
            if (i % 5 != 2) {
                return;
            }
            o0cVar.skipBytes(2);
            Arrays.fill(this.b, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int unsignedByte = o0cVar.readUnsignedByte();
                int unsignedByte2 = o0cVar.readUnsignedByte();
                int unsignedByte3 = o0cVar.readUnsignedByte();
                int unsignedByte4 = o0cVar.readUnsignedByte();
                double d = unsignedByte2;
                double d2 = unsignedByte3 - 128;
                double d3 = unsignedByte4 - 128;
                this.b[unsignedByte] = (x8h.constrainValue((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (o0cVar.readUnsignedByte() << 24) | (x8h.constrainValue((int) ((1.402d * d2) + d), 0, 255) << 16) | x8h.constrainValue((int) (d + (d3 * 1.772d)), 0, 255);
            }
            this.c = true;
        }

        @l1b
        public d93 build() {
            int unsignedByte;
            if (this.d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.a.limit() == 0 || this.a.getPosition() != this.a.limit() || !this.c) {
                return null;
            }
            this.a.setPosition(0);
            int i = this.h * this.i;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int unsignedByte2 = this.a.readUnsignedByte();
                if (unsignedByte2 != 0) {
                    unsignedByte = i2 + 1;
                    iArr[i2] = this.b[unsignedByte2];
                } else {
                    int unsignedByte3 = this.a.readUnsignedByte();
                    if (unsignedByte3 != 0) {
                        unsignedByte = ((unsignedByte3 & 64) == 0 ? unsignedByte3 & 63 : ((unsignedByte3 & 63) << 8) | this.a.readUnsignedByte()) + i2;
                        Arrays.fill(iArr, i2, unsignedByte, (unsignedByte3 & 128) == 0 ? this.b[0] : this.b[this.a.readUnsignedByte()]);
                    }
                }
                i2 = unsignedByte;
            }
            return new d93.c().setBitmap(Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888)).setPosition(this.f / this.d).setPositionAnchor(0).setLine(this.g / this.e, 0).setLineAnchor(0).setSize(this.h / this.d).setBitmapHeight(this.i / this.e).build();
        }

        public void reset() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.a.reset(0);
            this.c = false;
        }
    }

    @l1b
    private static d93 readNextSection(o0c o0cVar, a aVar) {
        int iLimit = o0cVar.limit();
        int unsignedByte = o0cVar.readUnsignedByte();
        int unsignedShort = o0cVar.readUnsignedShort();
        int position = o0cVar.getPosition() + unsignedShort;
        d93 d93VarBuild = null;
        if (position > iLimit) {
            o0cVar.setPosition(iLimit);
            return null;
        }
        if (unsignedByte != 128) {
            switch (unsignedByte) {
                case 20:
                    aVar.parsePaletteSection(o0cVar, unsignedShort);
                    break;
                case 21:
                    aVar.parseBitmapSection(o0cVar, unsignedShort);
                    break;
                case 22:
                    aVar.parseIdentifierSection(o0cVar, unsignedShort);
                    break;
            }
        } else {
            d93VarBuild = aVar.build();
            aVar.reset();
        }
        o0cVar.setPosition(position);
        return d93VarBuild;
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i2, int i3, xpf.b bVar, qu2<m93> qu2Var) {
        this.a.reset(bArr, i3 + i2);
        this.a.setPosition(i2);
        if (this.d == null) {
            this.d = new Inflater();
        }
        if (x8h.maybeInflate(this.a, this.b, this.d)) {
            this.a.reset(this.b.getData(), this.b.limit());
        }
        this.c.reset();
        ArrayList arrayList = new ArrayList();
        while (this.a.bytesLeft() >= 3) {
            d93 nextSection = readNextSection(this.a, this.c);
            if (nextSection != null) {
                arrayList.add(nextSection);
            }
        }
        qu2Var.accept(new m93(arrayList, ij1.b, ij1.b));
    }
}
