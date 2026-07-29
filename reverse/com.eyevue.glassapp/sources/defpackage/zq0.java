package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class zq0 {
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 0;
    public static final int m = 1;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g = -1;
    public int h;
    public byte[] i;

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            zq0 zq0Var = (zq0) obj;
            if (this.a == zq0Var.a && this.d == zq0Var.d && this.g == zq0Var.g) {
                return true;
            }
        }
        return false;
    }

    public int getHasResponse() {
        return this.b;
    }

    public int getOpCode() {
        return this.d;
    }

    public int getOpCodeSn() {
        return this.g;
    }

    public byte[] getParamData() {
        return this.i;
    }

    public int getParamLen() {
        return this.e;
    }

    public int getStatus() {
        return this.f;
    }

    public int getType() {
        return this.a;
    }

    public int getUnused() {
        return this.c;
    }

    public int getXmOpCode() {
        return this.h;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.d), Integer.valueOf(this.g));
    }

    public boolean isCommand() {
        return this.a == 1;
    }

    public zq0 setHasResponse(int i) {
        this.b = i;
        return this;
    }

    public zq0 setOpCode(int i) {
        this.d = i;
        return this;
    }

    public zq0 setOpCodeSn(int i) {
        this.g = i;
        return this;
    }

    public zq0 setParamData(byte[] bArr) {
        this.i = bArr;
        return this;
    }

    public zq0 setParamLen(int i) {
        this.e = i;
        return this;
    }

    public zq0 setStatus(int i) {
        this.f = i;
        return this;
    }

    public zq0 setType(int i) {
        this.a = i;
        return this;
    }

    public zq0 setXmOpCode(int i) {
        this.h = i;
        return this;
    }

    public String toString() {
        return "BasePacket{type=" + this.a + ", hasResponse=" + this.b + ", unused=" + this.c + ", opCode=" + oc2.formatInt(this.d) + ", paramLen=" + this.e + ", status=" + this.f + ", opCodeSn=" + oc2.formatInt(this.g) + ", xmOpCode=" + oc2.formatInt(this.h) + ",\nparamData=" + mj1.byte2HexStr(this.i) + '}';
    }
}
