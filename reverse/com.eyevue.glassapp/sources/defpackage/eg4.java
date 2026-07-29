package defpackage;

import com.blankj.utilcode.util.f;
import com.eyevue.glassapp.bluetooth.ota.OtaConstant;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public abstract class eg4 {
    public bsd a = null;
    public qob b = null;

    public static ByteBuffer readLine(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b = 48;
        while (byteBuffer.hasRemaining()) {
            byte b2 = byteBuffer.get();
            byteBufferAllocate.put(b2);
            if (b == 13 && b2 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                return byteBufferAllocate;
            }
            b = b2;
        }
        byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
        return null;
    }

    public static String readStringLine(ByteBuffer byteBuffer) {
        ByteBuffer line = readLine(byteBuffer);
        if (line == null) {
            return null;
        }
        return su1.stringAscii(line.array(), 0, line.limit());
    }

    public static i27 translateHandshakeHttp(ByteBuffer byteBuffer, bsd bsdVar) throws f18 {
        String stringLine = readStringLine(byteBuffer);
        if (stringLine == null) {
            throw new vm7(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = stringLine.split(f.z, 3);
        if (strArrSplit.length != 3) {
            throw new f18();
        }
        i27 i27VarTranslateHandshakeHttpClient = bsdVar == bsd.CLIENT ? translateHandshakeHttpClient(strArrSplit, stringLine) : translateHandshakeHttpServer(strArrSplit, stringLine);
        String stringLine2 = readStringLine(byteBuffer);
        while (stringLine2 != null && stringLine2.length() > 0) {
            String[] strArrSplit2 = stringLine2.split(j9h.c, 2);
            if (strArrSplit2.length != 2) {
                throw new f18("not an http header");
            }
            if (i27VarTranslateHandshakeHttpClient.hasFieldValue(strArrSplit2[0])) {
                i27VarTranslateHandshakeHttpClient.put(strArrSplit2[0], i27VarTranslateHandshakeHttpClient.getFieldValue(strArrSplit2[0]) + "; " + strArrSplit2[1].replaceFirst("^ +", ""));
            } else {
                i27VarTranslateHandshakeHttpClient.put(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            }
            stringLine2 = readStringLine(byteBuffer);
        }
        if (stringLine2 != null) {
            return i27VarTranslateHandshakeHttpClient;
        }
        throw new vm7();
    }

    private static i27 translateHandshakeHttpClient(String[] strArr, String str) throws f18 {
        if (!"101".equals(strArr[1])) {
            throw new f18(String.format("Invalid status code received: %s Status line: %s", strArr[1], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[0])) {
            throw new f18(String.format("Invalid status line received: %s Status line: %s", strArr[0], str));
        }
        k27 k27Var = new k27();
        k27Var.setHttpStatus(Short.parseShort(strArr[1]));
        k27Var.setHttpStatusMessage(strArr[2]);
        return k27Var;
    }

    private static i27 translateHandshakeHttpServer(String[] strArr, String str) throws f18 {
        if (!"GET".equalsIgnoreCase(strArr[0])) {
            throw new f18(String.format("Invalid request method received: %s Status line: %s", strArr[0], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[2])) {
            throw new f18(String.format("Invalid status line received: %s Status line: %s", strArr[2], str));
        }
        j27 j27Var = new j27();
        j27Var.setResourceDescriptor(strArr[1]);
        return j27Var;
    }

    public boolean a(m27 m27Var) {
        return m27Var.getFieldValue("Upgrade").equalsIgnoreCase("websocket") && m27Var.getFieldValue("Connection").toLowerCase(Locale.ENGLISH).contains(OtaConstant.DIR_UPGRADE);
    }

    public abstract l27 acceptHandshakeAsClient(o12 o12Var, hke hkeVar) throws f18;

    public abstract l27 acceptHandshakeAsServer(o12 o12Var) throws f18;

    public int b(m27 m27Var) {
        String fieldValue = m27Var.getFieldValue(mb7.c2);
        if (fieldValue.length() > 0) {
            try {
                return new Integer(fieldValue.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    public int checkAlloc(int i) throws b18 {
        if (i >= 0) {
            return i;
        }
        throw new b18(1002, "Negative count");
    }

    public List<jj6> continuousFrame(qob qobVar, ByteBuffer byteBuffer, boolean z) {
        kj6 a4gVar;
        qob qobVar2 = qob.BINARY;
        if (qobVar != qobVar2 && qobVar != qob.TEXT) {
            throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
        }
        if (this.b != null) {
            a4gVar = new cz2();
        } else {
            this.b = qobVar;
            if (qobVar == qobVar2) {
                a4gVar = new xz0();
            } else {
                a4gVar = qobVar == qob.TEXT ? new a4g() : null;
            }
        }
        a4gVar.setPayload(byteBuffer);
        a4gVar.setFin(z);
        try {
            a4gVar.isValid();
            if (z) {
                this.b = null;
            } else {
                this.b = qobVar;
            }
            return Collections.singletonList(a4gVar);
        } catch (b18 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract eg4 copyInstance();

    public abstract ByteBuffer createBinaryFrame(jj6 jj6Var);

    public abstract List<jj6> createFrames(String str, boolean z);

    public abstract List<jj6> createFrames(ByteBuffer byteBuffer, boolean z);

    @Deprecated
    public List<ByteBuffer> createHandshake(m27 m27Var, bsd bsdVar) {
        return createHandshake(m27Var);
    }

    public abstract y22 getCloseHandshakeType();

    public bsd getRole() {
        return this.a;
    }

    public abstract p12 postProcessHandshakeRequestAsClient(p12 p12Var) throws f18;

    public abstract i27 postProcessHandshakeResponseAsServer(o12 o12Var, ike ikeVar) throws f18;

    public abstract void processFrame(nph nphVar, jj6 jj6Var) throws b18;

    public abstract void reset();

    public void setParseMode(bsd bsdVar) {
        this.a = bsdVar;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public abstract List<jj6> translateFrame(ByteBuffer byteBuffer) throws b18;

    public m27 translateHandshake(ByteBuffer byteBuffer) throws f18 {
        return translateHandshakeHttp(byteBuffer, this.a);
    }

    public List<ByteBuffer> createHandshake(m27 m27Var) {
        return createHandshake(m27Var, true);
    }

    @Deprecated
    public List<ByteBuffer> createHandshake(m27 m27Var, bsd bsdVar, boolean z) {
        return createHandshake(m27Var, z);
    }

    public List<ByteBuffer> createHandshake(m27 m27Var, boolean z) {
        StringBuilder sb = new StringBuilder(100);
        if (m27Var instanceof o12) {
            sb.append("GET ");
            sb.append(((o12) m27Var).getResourceDescriptor());
            sb.append(" HTTP/1.1");
        } else if (m27Var instanceof hke) {
            sb.append("HTTP/1.1 101 ");
            sb.append(((hke) m27Var).getHttpStatusMessage());
        } else {
            throw new IllegalArgumentException("unknown role");
        }
        sb.append("\r\n");
        Iterator<String> itIterateHttpFields = m27Var.iterateHttpFields();
        while (itIterateHttpFields.hasNext()) {
            String next = itIterateHttpFields.next();
            String fieldValue = m27Var.getFieldValue(next);
            sb.append(next);
            sb.append(": ");
            sb.append(fieldValue);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        byte[] bArrAsciiBytes = su1.asciiBytes(sb.toString());
        byte[] content = z ? m27Var.getContent() : null;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((content == null ? 0 : content.length) + bArrAsciiBytes.length);
        byteBufferAllocate.put(bArrAsciiBytes);
        if (content != null) {
            byteBufferAllocate.put(content);
        }
        byteBufferAllocate.flip();
        return Collections.singletonList(byteBufferAllocate);
    }
}
