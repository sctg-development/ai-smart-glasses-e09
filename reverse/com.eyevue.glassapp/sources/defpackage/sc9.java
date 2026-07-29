package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class sc9 implements ad7 {
    public static final int e = 0;
    public static final int f = 1;
    public final int a;
    public int b;
    public int c;
    public byte[] d;

    public sc9() {
        this(0, 0, new byte[0]);
    }

    public static List<sc9> parseLTVData(byte[] bArr) {
        return parseLTVData(0, bArr);
    }

    public byte[] getData() {
        return this.d;
    }

    public int getLen() {
        return this.b;
    }

    public int getType() {
        return this.c;
    }

    public int getVersion() {
        return this.a;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 1) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                int iByteToInt = mj1.byteToInt(byteBufferWrap.get());
                int i = this.a != 0 ? 2 : 1;
                if (iByteToInt >= i && iByteToInt <= byteBufferWrap.remaining()) {
                    setLen(iByteToInt);
                    if (this.a == 0) {
                        setType(mj1.byteToInt(byteBufferWrap.get()));
                    } else {
                        setType(byteBufferWrap.getShort());
                    }
                    byte[] bArr2 = new byte[iByteToInt - i];
                    byteBufferWrap.get(bArr2);
                    setData(bArr2);
                    return byteBufferWrap.position();
                }
            }
        }
        return 0;
    }

    public sc9 setData(byte[] bArr) {
        this.d = bArr;
        return this;
    }

    public sc9 setLen(int i) {
        this.b = i;
        return this;
    }

    public sc9 setType(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.b);
            if (this.a == 0) {
                byteArrayOutputStream.write(this.c);
            } else {
                byteArrayOutputStream.write(mj1.int2byte2(this.c));
            }
            byte[] bArr = this.d;
            if (bArr != null) {
                byteArrayOutputStream.write(bArr);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "LtvBean{len=" + this.b + ", type=" + this.c + ", data=" + mj1.byte2HexStr(this.d) + '}';
    }

    public sc9(int i) {
        this(i, 0, 0, new byte[0]);
    }

    public static List<sc9> parseLTVData(int i, byte[] bArr) {
        sc9 sc9Var;
        int i2;
        if (bArr == null || bArr.length <= 1) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < bArr.length && (i2 = (sc9Var = new sc9(i)).parse(Arrays.copyOfRange(bArr, i3, bArr.length))) > 0) {
            i3 += i2;
            arrayList.add(sc9Var);
        }
        return arrayList;
    }

    public sc9(int i, byte[] bArr) {
        this((bArr == null ? 0 : bArr.length) + 1, i, bArr);
    }

    public sc9(int i, int i2, byte[] bArr) {
        this(0, i, i2, bArr);
    }

    public sc9(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = bArr;
    }
}
