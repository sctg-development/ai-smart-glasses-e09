package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class kj6 implements jj6 {
    public qob b;
    public ByteBuffer c = gi1.getEmptyByteBuffer();
    public boolean a = true;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qob.values().length];
            a = iArr;
            try {
                iArr[qob.PING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[qob.PONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[qob.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[qob.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[qob.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[qob.CONTINUOUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public kj6(qob qobVar) {
        this.b = qobVar;
    }

    public static kj6 get(qob qobVar) {
        if (qobVar == null) {
            throw new IllegalArgumentException("Supplied opcode cannot be null");
        }
        switch (a.a[qobVar.ordinal()]) {
            case 1:
                return new uec();
            case 2:
                return new qmc();
            case 3:
                return new a4g();
            case 4:
                return new xz0();
            case 5:
                return new x22();
            case 6:
                return new cz2();
            default:
                throw new IllegalArgumentException("Supplied opcode is invalid");
        }
    }

    @Override // defpackage.jj6
    public void append(jj6 jj6Var) {
        ByteBuffer payloadData = jj6Var.getPayloadData();
        if (this.c == null) {
            this.c = ByteBuffer.allocate(payloadData.remaining());
            payloadData.mark();
            this.c.put(payloadData);
            payloadData.reset();
        } else {
            payloadData.mark();
            ByteBuffer byteBuffer = this.c;
            byteBuffer.position(byteBuffer.limit());
            ByteBuffer byteBuffer2 = this.c;
            byteBuffer2.limit(byteBuffer2.capacity());
            if (payloadData.remaining() > this.c.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(payloadData.remaining() + this.c.capacity());
                this.c.flip();
                byteBufferAllocate.put(this.c);
                byteBufferAllocate.put(payloadData);
                this.c = byteBufferAllocate;
            } else {
                this.c.put(payloadData);
            }
            this.c.rewind();
            payloadData.reset();
        }
        this.a = jj6Var.isFin();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        kj6 kj6Var = (kj6) obj;
        if (this.a != kj6Var.a || this.d != kj6Var.d || this.e != kj6Var.e || this.f != kj6Var.f || this.g != kj6Var.g || this.b != kj6Var.b) {
            return false;
        }
        ByteBuffer byteBuffer = this.c;
        ByteBuffer byteBuffer2 = kj6Var.c;
        if (byteBuffer != null) {
            return byteBuffer.equals(byteBuffer2);
        }
        return byteBuffer2 == null;
    }

    @Override // defpackage.jj6
    public qob getOpcode() {
        return this.b;
    }

    @Override // defpackage.jj6
    public ByteBuffer getPayloadData() {
        return this.c;
    }

    @Override // defpackage.jj6
    public boolean getTransfereMasked() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((this.a ? 1 : 0) * 31) + this.b.hashCode()) * 31;
        ByteBuffer byteBuffer = this.c;
        return ((((((((iHashCode + (byteBuffer != null ? byteBuffer.hashCode() : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0);
    }

    @Override // defpackage.jj6
    public boolean isFin() {
        return this.a;
    }

    @Override // defpackage.jj6
    public boolean isRSV1() {
        return this.e;
    }

    @Override // defpackage.jj6
    public boolean isRSV2() {
        return this.f;
    }

    @Override // defpackage.jj6
    public boolean isRSV3() {
        return this.g;
    }

    public abstract void isValid() throws b18;

    public void setFin(boolean z) {
        this.a = z;
    }

    public void setPayload(ByteBuffer byteBuffer) {
        this.c = byteBuffer;
    }

    public void setRSV1(boolean z) {
        this.e = z;
    }

    public void setRSV2(boolean z) {
        this.f = z;
    }

    public void setRSV3(boolean z) {
        this.g = z;
    }

    public void setTransferemasked(boolean z) {
        this.d = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Framedata{ optcode:");
        sb.append(getOpcode());
        sb.append(", fin:");
        sb.append(isFin());
        sb.append(", rsv1:");
        sb.append(isRSV1());
        sb.append(", rsv2:");
        sb.append(isRSV2());
        sb.append(", rsv3:");
        sb.append(isRSV3());
        sb.append(", payloadlength:[pos:");
        sb.append(this.c.position());
        sb.append(", len:");
        sb.append(this.c.remaining());
        sb.append("], payload:");
        sb.append(this.c.remaining() > 1000 ? "(too big to display)" : new String(this.c.array()));
        sb.append('}');
        return sb.toString();
    }
}
