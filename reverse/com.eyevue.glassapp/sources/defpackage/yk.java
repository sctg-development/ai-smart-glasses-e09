package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class yk {
    public String a;
    public byte[] b;
    public int c;
    public int d;
    public u2i e;
    public yah f;

    private byte[] cut(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public static yk gen(String str, String str2) {
        return gen(str, str2.getBytes(), u2i.TEXT, yah.STRING);
    }

    public String getKey() {
        return this.a;
    }

    public int getLen() {
        return this.c;
    }

    public int getStatus() {
        return this.d;
    }

    public u2i getType() {
        return this.e;
    }

    public byte[] getValue() {
        return this.b;
    }

    public yah getVarType() {
        return this.f;
    }

    public void setKey(String str) {
        this.a = str;
    }

    public void setLen(int i) {
        this.c = i;
    }

    public void setStatus(int i) {
        this.d = i;
    }

    public void setType(int i) {
        this.e = u2i.a(i);
    }

    public void setValue(byte[] bArr) {
        this.b = bArr;
    }

    public void setVarType(yah yahVar) {
        this.f = yahVar;
    }

    public String toString() {
        return "AiOutput{key='" + this.a + "', value=" + Arrays.toString(this.b) + ", len=" + this.c + ", type=" + this.e + ", status=" + this.d + ", varType=" + this.f + '}';
    }

    public static yk gen(String str, byte[] bArr, u2i u2iVar, yah yahVar) {
        yk ykVar = new yk();
        ykVar.setKey(str);
        ykVar.setValue(bArr);
        ykVar.setLen(bArr.length);
        ykVar.setType(u2iVar);
        ykVar.setVarType(yahVar);
        return ykVar;
    }

    public void setKey(byte[] bArr, int i, int i2) {
        this.a = new String(cut(bArr, i, i2));
    }

    public void setType(u2i u2iVar) {
        this.e = u2iVar;
    }

    public void setValue(byte[] bArr, int i, int i2) {
        this.b = cut(bArr, i, i2);
    }
}
