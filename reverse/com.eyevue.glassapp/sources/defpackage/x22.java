package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class x22 extends kz2 {
    public static final int A = -3;
    public static final int j = 1000;
    public static final int k = 1001;
    public static final int l = 1002;
    public static final int m = 1003;
    public static final int n = 1005;
    public static final int o = 1006;
    public static final int p = 1007;
    public static final int q = 1008;
    public static final int r = 1009;
    public static final int s = 1010;
    public static final int t = 1011;
    public static final int u = 1012;
    public static final int v = 1013;
    public static final int w = 1014;
    public static final int x = 1015;
    public static final int y = -1;
    public static final int z = -2;
    public int h;
    public String i;

    public x22() {
        super(qob.CLOSING);
        setReason("");
        setCode(1000);
    }

    private void updatePayload() {
        byte[] bArrUtf8Bytes = su1.utf8Bytes(this.i);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(this.h);
        byteBufferAllocate.position(2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrUtf8Bytes.length + 2);
        byteBufferAllocate2.put(byteBufferAllocate);
        byteBufferAllocate2.put(bArrUtf8Bytes);
        byteBufferAllocate2.rewind();
        super.setPayload(byteBufferAllocate2);
    }

    private void validateUtf8(ByteBuffer byteBuffer, int i) throws b18 {
        try {
            try {
                byteBuffer.position(byteBuffer.position() + 2);
                this.i = su1.stringUtf8(byteBuffer);
                byteBuffer.position(i);
            } catch (IllegalArgumentException unused) {
                throw new b18(1007);
            }
        } catch (Throwable th) {
            byteBuffer.position(i);
            throw th;
        }
    }

    @Override // defpackage.kj6
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        x22 x22Var = (x22) obj;
        if (this.h != x22Var.h) {
            return false;
        }
        String str = this.i;
        String str2 = x22Var.i;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int getCloseCode() {
        return this.h;
    }

    public String getMessage() {
        return this.i;
    }

    @Override // defpackage.kj6, defpackage.jj6
    public ByteBuffer getPayloadData() {
        return this.h == 1005 ? gi1.getEmptyByteBuffer() : super.getPayloadData();
    }

    @Override // defpackage.kj6
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.h) * 31;
        String str = this.i;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.kz2, defpackage.kj6
    public void isValid() throws b18 {
        super.isValid();
        if (this.h == 1007 && this.i.isEmpty()) {
            throw new b18(1007, "Received text is no valid utf8 string!");
        }
        if (this.h == 1005 && this.i.length() > 0) {
            throw new b18(1002, "A close frame must have a closecode if it has a reason");
        }
        int i = this.h;
        if (i > 1015 && i < 3000) {
            throw new b18(1002, "Trying to send an illegal close code!");
        }
        if (i == 1006 || i == 1015 || i == 1005 || i > 4999 || i < 1000 || i == 1004) {
            throw new e18("closecode must not be sent over the wire: " + this.h);
        }
    }

    public void setCode(int i) {
        this.h = i;
        if (i == 1015) {
            this.h = 1005;
            this.i = "";
        }
        updatePayload();
    }

    @Override // defpackage.kj6
    public void setPayload(ByteBuffer byteBuffer) {
        this.h = 1005;
        this.i = "";
        byteBuffer.mark();
        if (byteBuffer.remaining() == 0) {
            this.h = 1000;
            return;
        }
        if (byteBuffer.remaining() == 1) {
            this.h = 1002;
            return;
        }
        if (byteBuffer.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBuffer.getShort());
            byteBufferAllocate.position(0);
            this.h = byteBufferAllocate.getInt();
        }
        byteBuffer.reset();
        try {
            validateUtf8(byteBuffer, byteBuffer.position());
        } catch (b18 unused) {
            this.h = 1007;
            this.i = null;
        }
    }

    public void setReason(String str) {
        if (str == null) {
            str = "";
        }
        this.i = str;
        updatePayload();
    }

    @Override // defpackage.kj6
    public String toString() {
        return super.toString() + "code: " + this.h;
    }
}
