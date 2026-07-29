package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class jp3 implements qn4 {
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 4;
    public static final int l = 8;
    public static final int m = 8;
    public static final int n = 4;
    public static final int o = 8;
    public final byte[] a = new byte[8];
    public final ArrayDeque<b> b = new ArrayDeque<>();
    public final bbh c = new bbh();
    public pn4 d;
    public int e;
    public int f;
    public long g;

    public static final class b {
        public final int a;
        public final long b;

        private b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    @wmd({"processor"})
    private long maybeResyncToNextLevel1Element(q85 q85Var) throws IOException {
        q85Var.resetPeekPosition();
        while (true) {
            q85Var.peekFully(this.a, 0, 4);
            int unsignedVarintLength = bbh.parseUnsignedVarintLength(this.a[0]);
            if (unsignedVarintLength != -1 && unsignedVarintLength <= 4) {
                int iAssembleVarint = (int) bbh.assembleVarint(this.a, unsignedVarintLength, false);
                if (this.d.isLevel1Element(iAssembleVarint)) {
                    q85Var.skipFully(unsignedVarintLength);
                    return iAssembleVarint;
                }
            }
            q85Var.skipFully(1);
        }
    }

    private double readFloat(q85 q85Var, int i2) throws IOException {
        long integer = readInteger(q85Var, i2);
        return i2 == 4 ? Float.intBitsToFloat((int) integer) : Double.longBitsToDouble(integer);
    }

    private long readInteger(q85 q85Var, int i2) throws IOException {
        q85Var.readFully(this.a, 0, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | ((long) (this.a[i3] & 255));
        }
        return j2;
    }

    private static String readString(q85 q85Var, int i2) throws IOException {
        if (i2 == 0) {
            return "";
        }
        byte[] bArr = new byte[i2];
        q85Var.readFully(bArr, 0, i2);
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        return new String(bArr, 0, i2);
    }

    @Override // defpackage.qn4
    public void init(pn4 pn4Var) {
        this.d = pn4Var;
    }

    @Override // defpackage.qn4
    public boolean read(q85 q85Var) throws IOException {
        r80.checkStateNotNull(this.d);
        while (true) {
            b bVarPeek = this.b.peek();
            if (bVarPeek != null && q85Var.getPosition() >= bVarPeek.b) {
                this.d.endMasterElement(this.b.pop().a);
                return true;
            }
            if (this.e == 0) {
                long unsignedVarint = this.c.readUnsignedVarint(q85Var, true, false, 4);
                if (unsignedVarint == -2) {
                    unsignedVarint = maybeResyncToNextLevel1Element(q85Var);
                }
                if (unsignedVarint == -1) {
                    return false;
                }
                this.f = (int) unsignedVarint;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.readUnsignedVarint(q85Var, false, true, 8);
                this.e = 2;
            }
            int elementType = this.d.getElementType(this.f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = q85Var.getPosition();
                    this.b.push(new b(this.f, this.g + position));
                    this.d.startMasterElement(this.f, position, this.g);
                    this.e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j2 = this.g;
                    if (j2 <= 8) {
                        this.d.integerElement(this.f, readInteger(q85Var, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw b1c.createForMalformedContainer("Invalid integer size: " + this.g, null);
                }
                if (elementType == 3) {
                    long j3 = this.g;
                    if (j3 <= 2147483647L) {
                        this.d.stringElement(this.f, readString(q85Var, (int) j3));
                        this.e = 0;
                        return true;
                    }
                    throw b1c.createForMalformedContainer("String element size: " + this.g, null);
                }
                if (elementType == 4) {
                    this.d.binaryElement(this.f, (int) this.g, q85Var);
                    this.e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw b1c.createForMalformedContainer("Invalid element type " + elementType, null);
                }
                long j4 = this.g;
                if (j4 == 4 || j4 == 8) {
                    this.d.floatElement(this.f, readFloat(q85Var, (int) j4));
                    this.e = 0;
                    return true;
                }
                throw b1c.createForMalformedContainer("Invalid float size: " + this.g, null);
            }
            q85Var.skipFully((int) this.g);
            this.e = 0;
        }
    }

    @Override // defpackage.qn4
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.reset();
    }
}
