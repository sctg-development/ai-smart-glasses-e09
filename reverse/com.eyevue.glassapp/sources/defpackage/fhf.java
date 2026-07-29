package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes6.dex */
@aw1
@ak7
public final class fhf {
    public static final List<fhf> d = buildStatusList();
    public static final fhf e = b.OK.toStatus();
    public static final fhf f = b.CANCELLED.toStatus();
    public static final fhf g = b.UNKNOWN.toStatus();
    public static final fhf h = b.INVALID_ARGUMENT.toStatus();
    public static final fhf i = b.DEADLINE_EXCEEDED.toStatus();
    public static final fhf j = b.NOT_FOUND.toStatus();
    public static final fhf k = b.ALREADY_EXISTS.toStatus();
    public static final fhf l = b.PERMISSION_DENIED.toStatus();
    public static final fhf m = b.UNAUTHENTICATED.toStatus();
    public static final fhf n = b.RESOURCE_EXHAUSTED.toStatus();
    public static final fhf o = b.FAILED_PRECONDITION.toStatus();
    public static final fhf p = b.ABORTED.toStatus();
    public static final fhf q = b.OUT_OF_RANGE.toStatus();
    public static final fhf r = b.UNIMPLEMENTED.toStatus();
    public static final fhf s = b.INTERNAL.toStatus();
    public static final fhf t = b.UNAVAILABLE.toStatus();
    public static final fhf u = b.DATA_LOSS.toStatus();
    public static final bda.i<fhf> v;
    public static final bda.m<String> w;
    public static final bda.i<String> x;
    public final b a;
    public final String b;
    public final Throwable c;

    public enum b {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        public final int a;
        public final byte[] b;

        b(int i) {
            this.a = i;
            this.b = Integer.toString(i).getBytes(uu1.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] valueAscii() {
            return this.b;
        }

        public fhf toStatus() {
            return (fhf) fhf.d.get(this.a);
        }

        public int value() {
            return this.a;
        }
    }

    public static final class c implements bda.m<fhf> {
        private c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // bda.m
        public fhf parseAsciiString(byte[] bArr) {
            return fhf.fromCodeValue(bArr);
        }

        @Override // bda.m
        public byte[] toAsciiString(fhf fhfVar) {
            return fhfVar.getCode().valueAscii();
        }
    }

    public static final class d implements bda.m<String> {
        public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, BuiltinOptions.ArgMinOptions, BuiltinOptions.FloorDivOptions, BuiltinOptions.SquareOptions, BuiltinOptions.ZerosLikeOptions, BuiltinOptions.FillOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.BidirectionalSequenceRNNOptions};

        private d() {
        }

        private static boolean isEscapingChar(byte b) {
            return b < 32 || b >= 126 || b == 37;
        }

        private static String parseAsciiStringSlow(byte[] bArr) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
            int i = 0;
            while (i < bArr.length) {
                if (bArr[i] == 37 && i + 2 < bArr.length) {
                    try {
                        byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i + 1, 2, uu1.a), 16));
                        i += 3;
                    } catch (NumberFormatException unused) {
                        byteBufferAllocate.put(bArr[i]);
                        i++;
                    }
                }
                byteBufferAllocate.put(bArr[i]);
                i++;
            }
            return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), uu1.c);
        }

        private static byte[] toAsciiStringSlow(byte[] bArr, int i) {
            byte[] bArr2 = new byte[((bArr.length - i) * 3) + i];
            if (i != 0) {
                System.arraycopy(bArr, 0, bArr2, 0, i);
            }
            int i2 = i;
            while (i < bArr.length) {
                byte b = bArr[i];
                if (isEscapingChar(b)) {
                    bArr2[i2] = 37;
                    byte[] bArr3 = a;
                    bArr2[i2 + 1] = bArr3[(b >> 4) & 15];
                    bArr2[i2 + 2] = bArr3[b & 15];
                    i2 += 3;
                } else {
                    bArr2[i2] = b;
                    i2++;
                }
                i++;
            }
            return Arrays.copyOf(bArr2, i2);
        }

        @Override // bda.m
        public String parseAsciiString(byte[] bArr) {
            for (int i = 0; i < bArr.length; i++) {
                byte b = bArr[i];
                if (b < 32 || b >= 126 || (b == 37 && i + 2 < bArr.length)) {
                    return parseAsciiStringSlow(bArr);
                }
            }
            return new String(bArr, 0);
        }

        @Override // bda.m
        public byte[] toAsciiString(String str) {
            byte[] bytes = str.getBytes(uu1.c);
            for (int i = 0; i < bytes.length; i++) {
                if (isEscapingChar(bytes[i])) {
                    return toAsciiStringSlow(bytes, i);
                }
            }
            return bytes;
        }
    }

    static {
        v = bda.i.d("grpc-status", false, new c());
        d dVar = new d();
        w = dVar;
        x = bda.i.d("grpc-message", false, dVar);
    }

    private fhf(b bVar) {
        this(bVar, null, null);
    }

    private static List<fhf> buildStatusList() {
        TreeMap treeMap = new TreeMap();
        for (b bVar : b.values()) {
            fhf fhfVar = (fhf) treeMap.put(Integer.valueOf(bVar.value()), new fhf(bVar));
            if (fhfVar != null) {
                throw new IllegalStateException("Code value duplication between " + fhfVar.getCode().name() + " & " + bVar.name());
            }
        }
        return Collections.unmodifiableList(new ArrayList(treeMap.values()));
    }

    public static String c(fhf fhfVar) {
        if (fhfVar.b == null) {
            return fhfVar.a.toString();
        }
        return fhfVar.a + ": " + fhfVar.b;
    }

    public static fhf fromCode(b bVar) {
        return bVar.toStatus();
    }

    public static fhf fromCodeValue(int i2) {
        if (i2 >= 0) {
            List<fhf> list = d;
            if (i2 < list.size()) {
                return list.get(i2);
            }
        }
        return g.withDescription("Unknown code " + i2);
    }

    private static fhf fromCodeValueSlow(byte[] bArr) {
        int i2;
        byte b2;
        int length = bArr.length;
        char c2 = 1;
        if (length != 1) {
            i2 = (length == 2 && (b2 = bArr[0]) >= 48 && b2 <= 57) ? (b2 - 48) * 10 : 0;
            return g.withDescription("Unknown code " + new String(bArr, uu1.a));
        }
        c2 = 0;
        byte b3 = bArr[c2];
        if (b3 >= 48 && b3 <= 57) {
            int i3 = i2 + (b3 - 48);
            List<fhf> list = d;
            if (i3 < list.size()) {
                return list.get(i3);
            }
        }
        return g.withDescription("Unknown code " + new String(bArr, uu1.a));
    }

    public static fhf fromThrowable(Throwable th) {
        for (Throwable cause = (Throwable) bqc.checkNotNull(th, "t"); cause != null; cause = cause.getCause()) {
            if (cause instanceof ihf) {
                return ((ihf) cause).getStatus();
            }
            if (cause instanceof nhf) {
                return ((nhf) cause).getStatus();
            }
        }
        return g.withCause(th);
    }

    @i1b
    public static bda trailersFromThrowable(Throwable th) {
        for (Throwable cause = (Throwable) bqc.checkNotNull(th, "t"); cause != null; cause = cause.getCause()) {
            if (cause instanceof ihf) {
                return ((ihf) cause).getTrailers();
            }
            if (cause instanceof nhf) {
                return ((nhf) cause).getTrailers();
            }
        }
        return null;
    }

    public ihf asException() {
        return new ihf(this);
    }

    public nhf asRuntimeException() {
        return new nhf(this);
    }

    public fhf augmentDescription(String str) {
        if (str == null) {
            return this;
        }
        if (this.b == null) {
            return new fhf(this.a, str, this.c);
        }
        return new fhf(this.a, this.b + "\n" + str, this.c);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @i1b
    public Throwable getCause() {
        return this.c;
    }

    public b getCode() {
        return this.a;
    }

    @i1b
    public String getDescription() {
        return this.b;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean isOk() {
        return b.OK == this.a;
    }

    public String toString() {
        tia.b bVarAdd = tia.toStringHelper(this).add(ax4.e, this.a.name()).add("description", this.b);
        Throwable th = this.c;
        Object stackTraceAsString = th;
        if (th != null) {
            stackTraceAsString = w9g.getStackTraceAsString(th);
        }
        return bVarAdd.add("cause", stackTraceAsString).toString();
    }

    public fhf withCause(Throwable th) {
        return v3b.equal(this.c, th) ? this : new fhf(this.a, this.b, th);
    }

    public fhf withDescription(String str) {
        return v3b.equal(this.b, str) ? this : new fhf(this.a, str, this.c);
    }

    private fhf(b bVar, @i1b String str, @i1b Throwable th) {
        this.a = (b) bqc.checkNotNull(bVar, ax4.e);
        this.b = str;
        this.c = th;
    }

    public ihf asException(@i1b bda bdaVar) {
        return new ihf(this, bdaVar);
    }

    public nhf asRuntimeException(@i1b bda bdaVar) {
        return new nhf(this, bdaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static fhf fromCodeValue(byte[] bArr) {
        if (bArr.length == 1 && bArr[0] == 48) {
            return e;
        }
        return fromCodeValueSlow(bArr);
    }
}
