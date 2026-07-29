package defpackage;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import okhttp3.internal.ws.WebSocketProtocol;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes7.dex */
public class fg4 extends eg4 {
    public static final String m = "Sec-WebSocket-Key";
    public static final String n = "Sec-WebSocket-Protocol";
    public static final String o = "Sec-WebSocket-Extensions";
    public static final String p = "Sec-WebSocket-Accept";
    public static final String q = "Upgrade";
    public static final String r = "Connection";
    public static final /* synthetic */ boolean s = false;
    public final b69 c;
    public bd7 d;
    public List<bd7> e;
    public md7 f;
    public List<md7> g;
    public jj6 h;
    public final List<ByteBuffer> i;
    public ByteBuffer j;
    public final Random k;
    public int l;

    public class a {
        public int a;
        public int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getPayloadLength() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getRealPackageSize() {
            return this.b;
        }
    }

    public fg4() {
        this((List<bd7>) Collections.emptyList());
    }

    private void addToBufferList(ByteBuffer byteBuffer) {
        synchronized (this.i) {
            this.i.add(byteBuffer);
        }
    }

    private void checkBufferLimit() throws ws8 {
        long byteBufferListSize = getByteBufferListSize();
        if (byteBufferListSize <= this.l) {
            return;
        }
        clearBufferList();
        this.c.trace("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(this.l), Long.valueOf(byteBufferListSize));
        throw new ws8(this.l);
    }

    private void clearBufferList() {
        synchronized (this.i) {
            this.i.clear();
        }
    }

    private l27 containsRequestedProtocol(String str) {
        for (md7 md7Var : this.g) {
            if (md7Var.acceptProvidedProtocol(str)) {
                this.f = md7Var;
                this.c.trace("acceptHandshake - Matching protocol found: {}", md7Var);
                return l27.MATCHED;
            }
        }
        return l27.NOT_MATCHED;
    }

    private ByteBuffer createByteBufferFromFramedata(jj6 jj6Var) {
        ByteBuffer payloadData = jj6Var.getPayloadData();
        int i = 0;
        boolean z = this.a == bsd.CLIENT;
        int sizeBytes = getSizeBytes(payloadData);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((sizeBytes > 1 ? sizeBytes + 1 : sizeBytes) + 1 + (z ? 4 : 0) + payloadData.remaining());
        byte bFromOpcode = (byte) (fromOpcode(jj6Var.getOpcode()) | ((byte) (jj6Var.isFin() ? -128 : 0)));
        if (jj6Var.isRSV1()) {
            bFromOpcode = (byte) (bFromOpcode | getRSVByte(1));
        }
        if (jj6Var.isRSV2()) {
            bFromOpcode = (byte) (bFromOpcode | getRSVByte(2));
        }
        if (jj6Var.isRSV3()) {
            bFromOpcode = (byte) (getRSVByte(3) | bFromOpcode);
        }
        byteBufferAllocate.put(bFromOpcode);
        byte[] byteArray = toByteArray(payloadData.remaining(), sizeBytes);
        if (sizeBytes == 1) {
            byteBufferAllocate.put((byte) (byteArray[0] | getMaskByte(z)));
        } else if (sizeBytes == 2) {
            byteBufferAllocate.put((byte) (getMaskByte(z) | BuiltinOptions.RightShiftOptions));
            byteBufferAllocate.put(byteArray);
        } else {
            if (sizeBytes != 8) {
                throw new IllegalStateException("Size representation not supported/specified");
            }
            byteBufferAllocate.put((byte) (getMaskByte(z) | 127));
            byteBufferAllocate.put(byteArray);
        }
        if (z) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.putInt(this.k.nextInt());
            byteBufferAllocate.put(byteBufferAllocate2.array());
            while (payloadData.hasRemaining()) {
                byteBufferAllocate.put((byte) (payloadData.get() ^ byteBufferAllocate2.get(i % 4)));
                i++;
            }
        } else {
            byteBufferAllocate.put(payloadData);
            payloadData.flip();
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private byte fromOpcode(qob qobVar) {
        if (qobVar == qob.CONTINUOUS) {
            return (byte) 0;
        }
        if (qobVar == qob.TEXT) {
            return (byte) 1;
        }
        if (qobVar == qob.BINARY) {
            return (byte) 2;
        }
        if (qobVar == qob.CLOSING) {
            return (byte) 8;
        }
        if (qobVar == qob.PING) {
            return (byte) 9;
        }
        if (qobVar == qob.PONG) {
            return (byte) 10;
        }
        throw new IllegalArgumentException("Don't know how to handle " + qobVar.toString());
    }

    private String generateFinalKey(String str) {
        try {
            return do0.encodeBytes(MessageDigest.getInstance("SHA1").digest((str.trim() + WebSocketProtocol.ACCEPT_MAGIC).getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private long getByteBufferListSize() {
        long jLimit;
        synchronized (this.i) {
            try {
                Iterator<ByteBuffer> it = this.i.iterator();
                jLimit = 0;
                while (it.hasNext()) {
                    jLimit += (long) it.next().limit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jLimit;
    }

    private byte getMaskByte(boolean z) {
        return z ? (byte) -128 : (byte) 0;
    }

    private ByteBuffer getPayloadFromByteBufferList() throws ws8 {
        ByteBuffer byteBufferAllocate;
        synchronized (this.i) {
            try {
                Iterator<ByteBuffer> it = this.i.iterator();
                long jLimit = 0;
                while (it.hasNext()) {
                    jLimit += (long) it.next().limit();
                }
                checkBufferLimit();
                byteBufferAllocate = ByteBuffer.allocate((int) jLimit);
                Iterator<ByteBuffer> it2 = this.i.iterator();
                while (it2.hasNext()) {
                    byteBufferAllocate.put(it2.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private byte getRSVByte(int i) {
        if (i == 1) {
            return (byte) 64;
        }
        if (i == 2) {
            return (byte) 32;
        }
        return i == 3 ? (byte) 16 : (byte) 0;
    }

    private String getServerTime() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(calendar.getTime());
    }

    private int getSizeBytes(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 125) {
            return 1;
        }
        return byteBuffer.remaining() <= 65535 ? 2 : 8;
    }

    private void logRuntimeException(nph nphVar, RuntimeException runtimeException) {
        this.c.error("Runtime exception during onWebsocketMessage", (Throwable) runtimeException);
        nphVar.getWebSocketListener().onWebsocketError(nphVar, runtimeException);
    }

    private void processFrameBinary(nph nphVar, jj6 jj6Var) {
        try {
            nphVar.getWebSocketListener().onWebsocketMessage(nphVar, jj6Var.getPayloadData());
        } catch (RuntimeException e) {
            logRuntimeException(nphVar, e);
        }
    }

    private void processFrameClosing(nph nphVar, jj6 jj6Var) {
        int closeCode;
        String message;
        if (jj6Var instanceof x22) {
            x22 x22Var = (x22) jj6Var;
            closeCode = x22Var.getCloseCode();
            message = x22Var.getMessage();
        } else {
            closeCode = 1005;
            message = "";
        }
        if (nphVar.getReadyState() == l9d.CLOSING) {
            nphVar.closeConnection(closeCode, message, true);
        } else if (getCloseHandshakeType() == y22.TWOWAY) {
            nphVar.close(closeCode, message, true);
        } else {
            nphVar.flushAndClose(closeCode, message, false);
        }
    }

    private void processFrameContinuousAndNonFin(nph nphVar, jj6 jj6Var, qob qobVar) throws b18 {
        qob qobVar2 = qob.CONTINUOUS;
        if (qobVar != qobVar2) {
            processFrameIsNotFin(jj6Var);
        } else if (jj6Var.isFin()) {
            processFrameIsFin(nphVar, jj6Var);
        } else if (this.h == null) {
            this.c.error("Protocol error: Continuous frame sequence was not started.");
            throw new b18(1002, "Continuous frame sequence was not started.");
        }
        if (qobVar == qob.TEXT && !su1.isValidUTF8(jj6Var.getPayloadData())) {
            this.c.error("Protocol error: Payload is not UTF8");
            throw new b18(1007);
        }
        if (qobVar != qobVar2 || this.h == null) {
            return;
        }
        addToBufferList(jj6Var.getPayloadData());
    }

    private void processFrameIsFin(nph nphVar, jj6 jj6Var) throws b18 {
        if (this.h == null) {
            this.c.trace("Protocol error: Previous continuous frame sequence not completed.");
            throw new b18(1002, "Continuous frame sequence was not started.");
        }
        addToBufferList(jj6Var.getPayloadData());
        checkBufferLimit();
        if (this.h.getOpcode() == qob.TEXT) {
            ((kj6) this.h).setPayload(getPayloadFromByteBufferList());
            ((kj6) this.h).isValid();
            try {
                nphVar.getWebSocketListener().onWebsocketMessage(nphVar, su1.stringUtf8(this.h.getPayloadData()));
            } catch (RuntimeException e) {
                logRuntimeException(nphVar, e);
            }
        } else if (this.h.getOpcode() == qob.BINARY) {
            ((kj6) this.h).setPayload(getPayloadFromByteBufferList());
            ((kj6) this.h).isValid();
            try {
                nphVar.getWebSocketListener().onWebsocketMessage(nphVar, this.h.getPayloadData());
            } catch (RuntimeException e2) {
                logRuntimeException(nphVar, e2);
            }
        }
        this.h = null;
        clearBufferList();
    }

    private void processFrameIsNotFin(jj6 jj6Var) throws b18 {
        if (this.h != null) {
            this.c.trace("Protocol error: Previous continuous frame sequence not completed.");
            throw new b18(1002, "Previous continuous frame sequence not completed.");
        }
        this.h = jj6Var;
        addToBufferList(jj6Var.getPayloadData());
        checkBufferLimit();
    }

    private void processFrameText(nph nphVar, jj6 jj6Var) throws b18 {
        try {
            nphVar.getWebSocketListener().onWebsocketMessage(nphVar, su1.stringUtf8(jj6Var.getPayloadData()));
        } catch (RuntimeException e) {
            logRuntimeException(nphVar, e);
        }
    }

    private byte[] toByteArray(long j, int i) {
        byte[] bArr = new byte[i];
        int i2 = (i * 8) - 8;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (j >>> (i2 - (i3 * 8)));
        }
        return bArr;
    }

    private qob toOpcode(byte b) throws e18 {
        if (b == 0) {
            return qob.CONTINUOUS;
        }
        if (b == 1) {
            return qob.TEXT;
        }
        if (b == 2) {
            return qob.BINARY;
        }
        switch (b) {
            case 8:
                return qob.CLOSING;
            case 9:
                return qob.PING;
            case 10:
                return qob.PONG;
            default:
                throw new e18("Unknown opcode " + ((int) b));
        }
    }

    private jj6 translateSingleFrame(ByteBuffer byteBuffer) throws b18, um7 {
        if (byteBuffer == null) {
            throw new IllegalArgumentException();
        }
        int iRemaining = byteBuffer.remaining();
        int realPackageSize = 2;
        translateSingleFrameCheckPacketSize(iRemaining, 2);
        byte b = byteBuffer.get();
        boolean z = (b >> 8) != 0;
        boolean z2 = (b & 64) != 0;
        boolean z3 = (b & 32) != 0;
        boolean z4 = (b & 16) != 0;
        byte b2 = byteBuffer.get();
        boolean z5 = (b2 & (-128)) != 0;
        int payloadLength = (byte) (b2 & 127);
        qob opcode = toOpcode((byte) (b & 15));
        if (payloadLength < 0 || payloadLength > 125) {
            a aVarTranslateSingleFramePayloadLength = translateSingleFramePayloadLength(byteBuffer, opcode, payloadLength, iRemaining, 2);
            payloadLength = aVarTranslateSingleFramePayloadLength.getPayloadLength();
            realPackageSize = aVarTranslateSingleFramePayloadLength.getRealPackageSize();
        }
        translateSingleFrameCheckLengthLimit(payloadLength);
        translateSingleFrameCheckPacketSize(iRemaining, realPackageSize + (z5 ? 4 : 0) + payloadLength);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(checkAlloc(payloadLength));
        if (z5) {
            byte[] bArr = new byte[4];
            byteBuffer.get(bArr);
            for (int i = 0; i < payloadLength; i++) {
                byteBufferAllocate.put((byte) (byteBuffer.get() ^ bArr[i % 4]));
            }
        } else {
            byteBufferAllocate.put(byteBuffer.array(), byteBuffer.position(), byteBufferAllocate.limit());
            byteBuffer.position(byteBuffer.position() + byteBufferAllocate.limit());
        }
        kj6 kj6Var = kj6.get(opcode);
        kj6Var.setFin(z);
        kj6Var.setRSV1(z2);
        kj6Var.setRSV2(z3);
        kj6Var.setRSV3(z4);
        byteBufferAllocate.flip();
        kj6Var.setPayload(byteBufferAllocate);
        getExtension().isFrameValid(kj6Var);
        getExtension().decodeFrame(kj6Var);
        if (this.c.isTraceEnabled()) {
            this.c.trace("afterDecoding({}): {}", Integer.valueOf(kj6Var.getPayloadData().remaining()), kj6Var.getPayloadData().remaining() > 1000 ? "too big to display" : new String(kj6Var.getPayloadData().array()));
        }
        kj6Var.isValid();
        return kj6Var;
    }

    private void translateSingleFrameCheckLengthLimit(long j) throws ws8 {
        if (j > 2147483647L) {
            this.c.trace("Limit exedeed: Payloadsize is to big...");
            throw new ws8("Payloadsize is to big...");
        }
        int i = this.l;
        if (j > i) {
            this.c.trace("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(i), Long.valueOf(j));
            throw new ws8("Payload limit reached.", this.l);
        }
        if (j >= 0) {
            return;
        }
        this.c.trace("Limit underflow: Payloadsize is to little...");
        throw new ws8("Payloadsize is to little...");
    }

    private void translateSingleFrameCheckPacketSize(int i, int i2) throws um7 {
        if (i >= i2) {
            return;
        }
        this.c.trace("Incomplete frame: maxpacketsize < realpacketsize");
        throw new um7(i2);
    }

    private a translateSingleFramePayloadLength(ByteBuffer byteBuffer, qob qobVar, int i, int i2, int i3) throws ws8, e18, um7 {
        int i4;
        int iIntValue;
        if (qobVar == qob.PING || qobVar == qob.PONG || qobVar == qob.CLOSING) {
            this.c.trace("Invalid frame: more than 125 octets");
            throw new e18("more than 125 octets");
        }
        if (i == 126) {
            i4 = i3 + 2;
            translateSingleFrameCheckPacketSize(i2, i4);
            iIntValue = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
        } else {
            i4 = i3 + 8;
            translateSingleFrameCheckPacketSize(i2, i4);
            byte[] bArr = new byte[8];
            for (int i5 = 0; i5 < 8; i5++) {
                bArr[i5] = byteBuffer.get();
            }
            long jLongValue = new BigInteger(bArr).longValue();
            translateSingleFrameCheckLengthLimit(jLongValue);
            iIntValue = (int) jLongValue;
        }
        return new a(iIntValue, i4);
    }

    @Override // defpackage.eg4
    public l27 acceptHandshakeAsClient(o12 o12Var, hke hkeVar) throws f18 {
        if (!a(hkeVar)) {
            this.c.trace("acceptHandshakeAsClient - Missing/wrong upgrade or connection in handshake.");
            return l27.NOT_MATCHED;
        }
        if (!o12Var.hasFieldValue("Sec-WebSocket-Key") || !hkeVar.hasFieldValue("Sec-WebSocket-Accept")) {
            this.c.trace("acceptHandshakeAsClient - Missing Sec-WebSocket-Key or Sec-WebSocket-Accept");
            return l27.NOT_MATCHED;
        }
        if (!generateFinalKey(o12Var.getFieldValue("Sec-WebSocket-Key")).equals(hkeVar.getFieldValue("Sec-WebSocket-Accept"))) {
            this.c.trace("acceptHandshakeAsClient - Wrong key for Sec-WebSocket-Key.");
            return l27.NOT_MATCHED;
        }
        l27 l27Var = l27.NOT_MATCHED;
        String fieldValue = hkeVar.getFieldValue("Sec-WebSocket-Extensions");
        for (bd7 bd7Var : this.e) {
            if (bd7Var.acceptProvidedExtensionAsClient(fieldValue)) {
                this.d = bd7Var;
                l27Var = l27.MATCHED;
                this.c.trace("acceptHandshakeAsClient - Matching extension found: {}", bd7Var);
                break;
            }
        }
        l27 l27VarContainsRequestedProtocol = containsRequestedProtocol(hkeVar.getFieldValue("Sec-WebSocket-Protocol"));
        l27 l27Var2 = l27.MATCHED;
        if (l27VarContainsRequestedProtocol == l27Var2 && l27Var == l27Var2) {
            return l27Var2;
        }
        this.c.trace("acceptHandshakeAsClient - No matching extension or protocol found.");
        return l27.NOT_MATCHED;
    }

    @Override // defpackage.eg4
    public l27 acceptHandshakeAsServer(o12 o12Var) throws f18 {
        if (b(o12Var) != 13) {
            this.c.trace("acceptHandshakeAsServer - Wrong websocket version.");
            return l27.NOT_MATCHED;
        }
        l27 l27Var = l27.NOT_MATCHED;
        String fieldValue = o12Var.getFieldValue("Sec-WebSocket-Extensions");
        for (bd7 bd7Var : this.e) {
            if (bd7Var.acceptProvidedExtensionAsServer(fieldValue)) {
                this.d = bd7Var;
                l27Var = l27.MATCHED;
                this.c.trace("acceptHandshakeAsServer - Matching extension found: {}", bd7Var);
                break;
            }
        }
        l27 l27VarContainsRequestedProtocol = containsRequestedProtocol(o12Var.getFieldValue("Sec-WebSocket-Protocol"));
        l27 l27Var2 = l27.MATCHED;
        if (l27VarContainsRequestedProtocol == l27Var2 && l27Var == l27Var2) {
            return l27Var2;
        }
        this.c.trace("acceptHandshakeAsServer - No matching extension or protocol found.");
        return l27.NOT_MATCHED;
    }

    @Override // defpackage.eg4
    public eg4 copyInstance() {
        ArrayList arrayList = new ArrayList();
        Iterator<bd7> it = getKnownExtensions().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().copyInstance());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<md7> it2 = getKnownProtocols().iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().copyInstance());
        }
        return new fg4(arrayList, arrayList2, this.l);
    }

    @Override // defpackage.eg4
    public ByteBuffer createBinaryFrame(jj6 jj6Var) {
        getExtension().encodeFrame(jj6Var);
        if (this.c.isTraceEnabled()) {
            this.c.trace("afterEnconding({}): {}", Integer.valueOf(jj6Var.getPayloadData().remaining()), jj6Var.getPayloadData().remaining() > 1000 ? "too big to display" : new String(jj6Var.getPayloadData().array()));
        }
        return createByteBufferFromFramedata(jj6Var);
    }

    @Override // defpackage.eg4
    public List<jj6> createFrames(ByteBuffer byteBuffer, boolean z) {
        xz0 xz0Var = new xz0();
        xz0Var.setPayload(byteBuffer);
        xz0Var.setTransferemasked(z);
        try {
            xz0Var.isValid();
            return Collections.singletonList(xz0Var);
        } catch (b18 e) {
            throw new iza(e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        fg4 fg4Var = (fg4) obj;
        if (this.l != fg4Var.getMaxFrameSize()) {
            return false;
        }
        bd7 bd7Var = this.d;
        if (bd7Var == null ? fg4Var.getExtension() != null : !bd7Var.equals(fg4Var.getExtension())) {
            return false;
        }
        md7 md7Var = this.f;
        md7 protocol = fg4Var.getProtocol();
        if (md7Var != null) {
            return md7Var.equals(protocol);
        }
        return protocol == null;
    }

    @Override // defpackage.eg4
    public y22 getCloseHandshakeType() {
        return y22.TWOWAY;
    }

    public bd7 getExtension() {
        return this.d;
    }

    public List<bd7> getKnownExtensions() {
        return this.e;
    }

    public List<md7> getKnownProtocols() {
        return this.g;
    }

    public int getMaxFrameSize() {
        return this.l;
    }

    public md7 getProtocol() {
        return this.f;
    }

    public int hashCode() {
        bd7 bd7Var = this.d;
        int iHashCode = (bd7Var != null ? bd7Var.hashCode() : 0) * 31;
        md7 md7Var = this.f;
        int iHashCode2 = (iHashCode + (md7Var != null ? md7Var.hashCode() : 0)) * 31;
        int i = this.l;
        return iHashCode2 + (i ^ (i >>> 32));
    }

    @Override // defpackage.eg4
    public p12 postProcessHandshakeRequestAsClient(p12 p12Var) {
        p12Var.put("Upgrade", "websocket");
        p12Var.put("Connection", "Upgrade");
        byte[] bArr = new byte[16];
        this.k.nextBytes(bArr);
        p12Var.put("Sec-WebSocket-Key", do0.encodeBytes(bArr));
        p12Var.put(mb7.c2, "13");
        StringBuilder sb = new StringBuilder();
        for (bd7 bd7Var : this.e) {
            if (bd7Var.getProvidedExtensionAsClient() != null && bd7Var.getProvidedExtensionAsClient().length() != 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(bd7Var.getProvidedExtensionAsClient());
            }
        }
        if (sb.length() != 0) {
            p12Var.put("Sec-WebSocket-Extensions", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        for (md7 md7Var : this.g) {
            if (md7Var.getProvidedProtocol().length() != 0) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(md7Var.getProvidedProtocol());
            }
        }
        if (sb2.length() != 0) {
            p12Var.put("Sec-WebSocket-Protocol", sb2.toString());
        }
        return p12Var;
    }

    @Override // defpackage.eg4
    public i27 postProcessHandshakeResponseAsServer(o12 o12Var, ike ikeVar) throws f18 {
        ikeVar.put("Upgrade", "websocket");
        ikeVar.put("Connection", o12Var.getFieldValue("Connection"));
        String fieldValue = o12Var.getFieldValue("Sec-WebSocket-Key");
        if (fieldValue == null) {
            throw new f18("missing Sec-WebSocket-Key");
        }
        ikeVar.put("Sec-WebSocket-Accept", generateFinalKey(fieldValue));
        if (getExtension().getProvidedExtensionAsServer().length() != 0) {
            ikeVar.put("Sec-WebSocket-Extensions", getExtension().getProvidedExtensionAsServer());
        }
        if (getProtocol() != null && getProtocol().getProvidedProtocol().length() != 0) {
            ikeVar.put("Sec-WebSocket-Protocol", getProtocol().getProvidedProtocol());
        }
        ikeVar.setHttpStatusMessage("Web Socket Protocol Handshake");
        ikeVar.put(mb7.C0, "TooTallNate Java-WebSocket");
        ikeVar.put(mb7.d, getServerTime());
        return ikeVar;
    }

    @Override // defpackage.eg4
    public void processFrame(nph nphVar, jj6 jj6Var) throws b18 {
        qob opcode = jj6Var.getOpcode();
        if (opcode == qob.CLOSING) {
            processFrameClosing(nphVar, jj6Var);
            return;
        }
        if (opcode == qob.PING) {
            nphVar.getWebSocketListener().onWebsocketPing(nphVar, jj6Var);
            return;
        }
        if (opcode == qob.PONG) {
            nphVar.updateLastPong();
            nphVar.getWebSocketListener().onWebsocketPong(nphVar, jj6Var);
            return;
        }
        if (!jj6Var.isFin() || opcode == qob.CONTINUOUS) {
            processFrameContinuousAndNonFin(nphVar, jj6Var, opcode);
            return;
        }
        if (this.h != null) {
            this.c.error("Protocol error: Continuous frame sequence not completed.");
            throw new b18(1002, "Continuous frame sequence not completed.");
        }
        if (opcode == qob.TEXT) {
            processFrameText(nphVar, jj6Var);
        } else if (opcode == qob.BINARY) {
            processFrameBinary(nphVar, jj6Var);
        } else {
            this.c.error("non control or continious frame expected");
            throw new b18(1002, "non control or continious frame expected");
        }
    }

    @Override // defpackage.eg4
    public void reset() {
        this.j = null;
        bd7 bd7Var = this.d;
        if (bd7Var != null) {
            bd7Var.reset();
        }
        this.d = new mp3();
        this.f = null;
    }

    @Override // defpackage.eg4
    public String toString() {
        String string = super.toString();
        if (getExtension() != null) {
            string = string + " extension: " + getExtension().toString();
        }
        if (getProtocol() != null) {
            string = string + " protocol: " + getProtocol().toString();
        }
        return string + " max frame size: " + this.l;
    }

    @Override // defpackage.eg4
    public List<jj6> translateFrame(ByteBuffer byteBuffer) throws b18 {
        LinkedList linkedList;
        while (true) {
            linkedList = new LinkedList();
            if (this.j == null) {
                break;
            }
            try {
                byteBuffer.mark();
                int iRemaining = byteBuffer.remaining();
                int iRemaining2 = this.j.remaining();
                if (iRemaining2 <= iRemaining) {
                    this.j.put(byteBuffer.array(), byteBuffer.position(), iRemaining2);
                    byteBuffer.position(byteBuffer.position() + iRemaining2);
                    linkedList.add(translateSingleFrame((ByteBuffer) this.j.duplicate().position(0)));
                    this.j = null;
                    break;
                }
                this.j.put(byteBuffer.array(), byteBuffer.position(), iRemaining);
                byteBuffer.position(byteBuffer.position() + iRemaining);
                return Collections.emptyList();
            } catch (um7 e) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(checkAlloc(e.getPreferredSize()));
                this.j.rewind();
                byteBufferAllocate.put(this.j);
                this.j = byteBufferAllocate;
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(translateSingleFrame(byteBuffer));
            } catch (um7 e2) {
                byteBuffer.reset();
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(checkAlloc(e2.getPreferredSize()));
                this.j = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            }
        }
        return linkedList;
    }

    public fg4(bd7 bd7Var) {
        this((List<bd7>) Collections.singletonList(bd7Var));
    }

    public fg4(List<bd7> list) {
        this(list, (List<md7>) Collections.singletonList(new mzc("")));
    }

    public fg4(List<bd7> list, List<md7> list2) {
        this(list, list2, Integer.MAX_VALUE);
    }

    public fg4(List<bd7> list, int i) {
        this(list, Collections.singletonList(new mzc("")), i);
    }

    public fg4(List<bd7> list, List<md7> list2, int i) {
        this.c = c69.getLogger((Class<?>) fg4.class);
        this.d = new mp3();
        this.k = new Random();
        if (list != null && list2 != null && i >= 1) {
            this.e = new ArrayList(list.size());
            this.g = new ArrayList(list2.size());
            this.i = new ArrayList();
            Iterator<bd7> it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (it.next().getClass().equals(mp3.class)) {
                    z = true;
                }
            }
            this.e.addAll(list);
            if (!z) {
                List<bd7> list3 = this.e;
                list3.add(list3.size(), this.d);
            }
            this.g.addAll(list2);
            this.l = i;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.eg4
    public List<jj6> createFrames(String str, boolean z) {
        a4g a4gVar = new a4g();
        a4gVar.setPayload(ByteBuffer.wrap(su1.utf8Bytes(str)));
        a4gVar.setTransferemasked(z);
        try {
            a4gVar.isValid();
            return Collections.singletonList(a4gVar);
        } catch (b18 e) {
            throw new iza(e);
        }
    }
}
