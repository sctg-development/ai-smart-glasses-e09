package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes6.dex */
public final class ca7 implements zah {
    public static final Logger a = Logger.getLogger(b.class.getName());
    public static final ByteString b = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final int c = 16384;
    public static final byte d = 0;
    public static final byte e = 1;
    public static final byte f = 2;
    public static final byte g = 3;
    public static final byte h = 4;
    public static final byte i = 5;
    public static final byte j = 6;
    public static final byte k = 7;
    public static final byte l = 8;
    public static final byte m = 9;
    public static final byte n = 0;
    public static final byte o = 1;
    public static final byte p = 1;
    public static final byte q = 4;
    public static final byte r = 4;
    public static final byte s = 8;
    public static final byte t = 32;
    public static final byte u = 32;

    public static final class a implements Source {
        public final BufferedSource a;
        public int b;
        public byte c;
        public int d;
        public int e;
        public short f;

        public a(BufferedSource bufferedSource) {
            this.a = bufferedSource;
        }

        private void readContinuationHeader() throws IOException {
            int i = this.d;
            int medium = ca7.readMedium(this.a);
            this.e = medium;
            this.b = medium;
            byte b = (byte) (this.a.readByte() & 255);
            this.c = (byte) (this.a.readByte() & 255);
            if (ca7.a.isLoggable(Level.FINE)) {
                ca7.a.fine(b.b(true, this.d, this.b, b, this.c));
            }
            int i2 = this.a.readInt() & Integer.MAX_VALUE;
            this.d = i2;
            if (b != 9) {
                throw ca7.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(b));
            }
            if (i2 != i) {
                throw ca7.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            while (true) {
                int i = this.e;
                if (i != 0) {
                    long j2 = this.a.read(buffer, Math.min(j, i));
                    if (j2 == -1) {
                        return -1L;
                    }
                    this.e -= (int) j2;
                    return j2;
                }
                this.a.skip(this.f);
                this.f = (short) 0;
                if ((this.c & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.a.timeout();
        }
    }

    public static final class b {
        public static final String[] a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        public static final String[] b = new String[64];
        public static final String[] c = new String[256];

        static {
            int i = 0;
            int i2 = 0;
            while (true) {
                String[] strArr = c;
                if (i2 >= strArr.length) {
                    break;
                }
                strArr[i2] = String.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
                i2++;
            }
            String[] strArr2 = b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            int i3 = iArr[0];
            strArr2[i3 | 8] = strArr2[i3] + "|PADDED";
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i4 = 0; i4 < 3; i4++) {
                int i5 = iArr2[i4];
                int i6 = iArr[0];
                String[] strArr3 = b;
                int i7 = i6 | i5;
                strArr3[i7] = strArr3[i6] + '|' + strArr3[i5];
                strArr3[i7 | 8] = strArr3[i6] + '|' + strArr3[i5] + "|PADDED";
            }
            while (true) {
                String[] strArr4 = b;
                if (i >= strArr4.length) {
                    return;
                }
                if (strArr4[i] == null) {
                    strArr4[i] = c[i];
                }
                i++;
            }
        }

        public static String a(byte b2, byte b3) {
            if (b3 == 0) {
                return "";
            }
            if (b2 != 2 && b2 != 3) {
                if (b2 == 4 || b2 == 6) {
                    return b3 == 1 ? "ACK" : c[b3];
                }
                if (b2 != 7 && b2 != 8) {
                    String[] strArr = b;
                    String str = b3 < strArr.length ? strArr[b3] : c[b3];
                    if (b2 != 5 || (b3 & 4) == 0) {
                        return (b2 != 0 || (b3 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                    }
                    return str.replace("HEADERS", "PUSH_PROMISE");
                }
            }
            return c[b3];
        }

        public static String b(boolean z, int i, int i2, byte b2, byte b3) {
            String[] strArr = a;
            return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), b2 < strArr.length ? strArr[b2] : String.format("0x%02x", Byte.valueOf(b2)), a(b2, b3));
        }
    }

    public static final class d implements gj6 {
        public final BufferedSink a;
        public final boolean b;
        public final Buffer c;
        public final j97.b d;
        public int e;
        public boolean f;

        public d(BufferedSink bufferedSink, boolean z) {
            this.a = bufferedSink;
            this.b = z;
            Buffer buffer = new Buffer();
            this.c = buffer;
            this.d = new j97.b(buffer);
            this.e = 16384;
        }

        private void writeContinuationFrames(int i, long j) throws IOException {
            while (j > 0) {
                int iMin = (int) Math.min(this.e, j);
                long j2 = iMin;
                j -= j2;
                b(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
                this.a.write(this.c, j2);
            }
        }

        public void a(int i, byte b, Buffer buffer, int i2) throws IOException {
            b(i, i2, (byte) 0, b);
            if (i2 > 0) {
                this.a.write(buffer, i2);
            }
        }

        @Override // defpackage.gj6
        public synchronized void ackSettings(aoe aoeVar) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            this.e = aoeVar.k(this.e);
            b(0, 0, (byte) 4, (byte) 1);
            this.a.flush();
        }

        public void b(int i, int i2, byte b, byte b2) throws IOException {
            if (ca7.a.isLoggable(Level.FINE)) {
                ca7.a.fine(b.b(false, i, i2, b, b2));
            }
            int i3 = this.e;
            if (i2 > i3) {
                throw ca7.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            if ((Integer.MIN_VALUE & i) != 0) {
                throw ca7.illegalArgument("reserved bit set: %s", Integer.valueOf(i));
            }
            ca7.writeMedium(this.a, i2);
            this.a.writeByte(b & 255);
            this.a.writeByte(b2 & 255);
            this.a.writeInt(i & Integer.MAX_VALUE);
        }

        public void c(boolean z, int i, List<w57> list) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            this.d.d(list);
            long size = this.c.size();
            int iMin = (int) Math.min(this.e, size);
            long j = iMin;
            byte b = size == j ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            b(i, iMin, (byte) 1, b);
            this.a.write(this.c, j);
            if (size > j) {
                writeContinuationFrames(i, size - j);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f = true;
            this.a.close();
        }

        @Override // defpackage.gj6
        public synchronized void connectionPreface() throws IOException {
            try {
                if (this.f) {
                    throw new IOException("closed");
                }
                if (this.b) {
                    if (ca7.a.isLoggable(Level.FINE)) {
                        ca7.a.fine(String.format(">> CONNECTION %s", ca7.b.hex()));
                    }
                    this.a.write(ca7.b.toByteArray());
                    this.a.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // defpackage.gj6
        public synchronized void data(boolean z, int i, Buffer buffer, int i2) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            a(i, z ? (byte) 1 : (byte) 0, buffer, i2);
        }

        @Override // defpackage.gj6
        public synchronized void flush() throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            this.a.flush();
        }

        @Override // defpackage.gj6
        public synchronized void goAway(int i, rw4 rw4Var, byte[] bArr) throws IOException {
            try {
                if (this.f) {
                    throw new IOException("closed");
                }
                if (rw4Var.a == -1) {
                    throw ca7.illegalArgument("errorCode.httpCode == -1", new Object[0]);
                }
                b(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.a.writeInt(i);
                this.a.writeInt(rw4Var.a);
                if (bArr.length > 0) {
                    this.a.write(bArr);
                }
                this.a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // defpackage.gj6
        public synchronized void headers(int i, List<w57> list) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            c(false, i, list);
        }

        @Override // defpackage.gj6
        public int maxDataLength() {
            return this.e;
        }

        @Override // defpackage.gj6
        public synchronized void ping(boolean z, int i, int i2) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            b(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.a.writeInt(i);
            this.a.writeInt(i2);
            this.a.flush();
        }

        @Override // defpackage.gj6
        public synchronized void pushPromise(int i, int i2, List<w57> list) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            this.d.d(list);
            long size = this.c.size();
            int iMin = (int) Math.min(this.e - 4, size);
            long j = iMin;
            b(i, iMin + 4, (byte) 5, size == j ? (byte) 4 : (byte) 0);
            this.a.writeInt(i2 & Integer.MAX_VALUE);
            this.a.write(this.c, j);
            if (size > j) {
                writeContinuationFrames(i, size - j);
            }
        }

        @Override // defpackage.gj6
        public synchronized void rstStream(int i, rw4 rw4Var) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            if (rw4Var.a == -1) {
                throw new IllegalArgumentException();
            }
            b(i, 4, (byte) 3, (byte) 0);
            this.a.writeInt(rw4Var.a);
            this.a.flush();
        }

        @Override // defpackage.gj6
        public synchronized void settings(aoe aoeVar) throws IOException {
            int i;
            try {
                if (this.f) {
                    throw new IOException("closed");
                }
                int i2 = 0;
                b(0, aoeVar.s() * 6, (byte) 4, (byte) 0);
                while (i2 < 10) {
                    if (aoeVar.isSet(i2)) {
                        if (i2 == 4) {
                            i = 3;
                        } else {
                            i = i2 == 7 ? 4 : i2;
                        }
                        this.a.writeShort(i);
                        this.a.writeInt(aoeVar.get(i2));
                    }
                    i2++;
                }
                this.a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // defpackage.gj6
        public synchronized void synReply(boolean z, int i, List<w57> list) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            c(z, i, list);
        }

        @Override // defpackage.gj6
        public synchronized void synStream(boolean z, boolean z2, int i, int i2, List<w57> list) throws IOException {
            try {
                if (z2) {
                    throw new UnsupportedOperationException();
                }
                if (this.f) {
                    throw new IOException("closed");
                }
                c(z, i, list);
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // defpackage.gj6
        public synchronized void windowUpdate(int i, long j) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw ca7.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            }
            b(i, 4, (byte) 8, (byte) 0);
            this.a.writeInt((int) j);
            this.a.flush();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @we6
    public static IllegalArgumentException illegalArgument(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @we6
    public static IOException ioException(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lengthWithoutPadding(int i2, byte b2, short s2) throws IOException {
        if ((b2 & 8) != 0) {
            i2--;
        }
        if (s2 <= i2) {
            return (short) (i2 - s2);
        }
        throw ioException("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s2), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int readMedium(BufferedSource bufferedSource) throws IOException {
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeMedium(BufferedSink bufferedSink, int i2) throws IOException {
        bufferedSink.writeByte((i2 >>> 16) & 255);
        bufferedSink.writeByte((i2 >>> 8) & 255);
        bufferedSink.writeByte(i2 & 255);
    }

    @Override // defpackage.zah
    public nzc getProtocol() {
        return nzc.HTTP_2;
    }

    @Override // defpackage.zah
    public dj6 newReader(BufferedSource bufferedSource, boolean z) {
        return new c(bufferedSource, 4096, z);
    }

    @Override // defpackage.zah
    public gj6 newWriter(BufferedSink bufferedSink, boolean z) {
        return new d(bufferedSink, z);
    }

    public static final class c implements dj6 {
        public final BufferedSource a;
        public final a b;
        public final boolean c;
        public final j97.a d;

        public c(BufferedSource bufferedSource, int i, boolean z) {
            this.a = bufferedSource;
            this.c = z;
            a aVar = new a(bufferedSource);
            this.b = aVar;
            this.d = new j97.a(i, aVar);
        }

        private void readData(dj6.a aVar, int i, byte b, int i2) throws IOException {
            boolean z = (b & 1) != 0;
            if ((b & 32) != 0) {
                throw ca7.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            }
            short s = (b & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
            aVar.data(z, i2, this.a, ca7.lengthWithoutPadding(i, b, s), i);
            this.a.skip(s);
        }

        private void readGoAway(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i < 8) {
                throw ca7.ioException("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
            }
            if (i2 != 0) {
                throw ca7.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
            int i3 = this.a.readInt();
            int i4 = this.a.readInt();
            int i5 = i - 8;
            rw4 rw4VarFromHttp2 = rw4.fromHttp2(i4);
            if (rw4VarFromHttp2 == null) {
                throw ca7.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
            }
            ByteString byteString = ByteString.EMPTY;
            if (i5 > 0) {
                byteString = this.a.readByteString(i5);
            }
            aVar.goAway(i3, rw4VarFromHttp2, byteString);
        }

        private List<w57> readHeaderBlock(int i, short s, byte b, int i2) throws IOException {
            a aVar = this.b;
            aVar.e = i;
            aVar.b = i;
            aVar.f = s;
            aVar.c = b;
            aVar.d = i2;
            this.d.d();
            return this.d.getAndResetHeaderList();
        }

        private void readHeaders(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i2 == 0) {
                throw ca7.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            }
            boolean z = (b & 1) != 0;
            short s = (b & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
            if ((b & 32) != 0) {
                readPriority(aVar, i2);
                i -= 5;
            }
            aVar.headers(false, z, i2, -1, readHeaderBlock(ca7.lengthWithoutPadding(i, b, s), s, b, i2), d67.HTTP_20_HEADERS);
        }

        private void readPing(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i != 8) {
                throw ca7.ioException("TYPE_PING length != 8: %s", Integer.valueOf(i));
            }
            if (i2 != 0) {
                throw ca7.ioException("TYPE_PING streamId != 0", new Object[0]);
            }
            aVar.ping((b & 1) != 0, this.a.readInt(), this.a.readInt());
        }

        private void readPriority(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i != 5) {
                throw ca7.ioException("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
            }
            if (i2 == 0) {
                throw ca7.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
            readPriority(aVar, i2);
        }

        private void readPushPromise(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i2 == 0) {
                throw ca7.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            }
            short s = (b & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
            aVar.pushPromise(i2, this.a.readInt() & Integer.MAX_VALUE, readHeaderBlock(ca7.lengthWithoutPadding(i - 4, b, s), s, b, i2));
        }

        private void readRstStream(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i != 4) {
                throw ca7.ioException("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            }
            if (i2 == 0) {
                throw ca7.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
            int i3 = this.a.readInt();
            rw4 rw4VarFromHttp2 = rw4.fromHttp2(i3);
            if (rw4VarFromHttp2 == null) {
                throw ca7.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
            }
            aVar.rstStream(i2, rw4VarFromHttp2);
        }

        private void readSettings(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i2 != 0) {
                throw ca7.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
            }
            if ((b & 1) != 0) {
                if (i != 0) {
                    throw ca7.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                }
                aVar.ackSettings();
                return;
            }
            if (i % 6 != 0) {
                throw ca7.ioException("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
            }
            aoe aoeVar = new aoe();
            for (int i3 = 0; i3 < i; i3 += 6) {
                short s = this.a.readShort();
                int i4 = this.a.readInt();
                switch (s) {
                    case 1:
                    case 6:
                        break;
                    case 2:
                        if (i4 != 0 && i4 != 1) {
                            throw ca7.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        break;
                    case 3:
                        s = 4;
                        break;
                    case 4:
                        if (i4 < 0) {
                            throw ca7.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                        s = 7;
                        break;
                        break;
                    case 5:
                        if (i4 < 16384 || i4 > 16777215) {
                            throw ca7.ioException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i4));
                        }
                        break;
                    default:
                        continue;
                        break;
                }
                aoeVar.set(s, 0, i4);
            }
            aVar.settings(false, aoeVar);
            if (aoeVar.h() >= 0) {
                this.d.a(aoeVar.h());
            }
        }

        private void readWindowUpdate(dj6.a aVar, int i, byte b, int i2) throws IOException {
            if (i != 4) {
                throw ca7.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
            }
            long j = ((long) this.a.readInt()) & 2147483647L;
            if (j == 0) {
                throw ca7.ioException("windowSizeIncrement was 0", new Object[0]);
            }
            aVar.windowUpdate(i2, j);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // defpackage.dj6
        public boolean nextFrame(dj6.a aVar) throws IOException {
            try {
                this.a.require(9L);
                int medium = ca7.readMedium(this.a);
                if (medium < 0 || medium > 16384) {
                    throw ca7.ioException("FRAME_SIZE_ERROR: %s", Integer.valueOf(medium));
                }
                byte b = (byte) (this.a.readByte() & 255);
                byte b2 = (byte) (this.a.readByte() & 255);
                int i = this.a.readInt() & Integer.MAX_VALUE;
                if (ca7.a.isLoggable(Level.FINE)) {
                    ca7.a.fine(b.b(true, i, medium, b, b2));
                }
                switch (b) {
                    case 0:
                        readData(aVar, medium, b2, i);
                        return true;
                    case 1:
                        readHeaders(aVar, medium, b2, i);
                        return true;
                    case 2:
                        readPriority(aVar, medium, b2, i);
                        return true;
                    case 3:
                        readRstStream(aVar, medium, b2, i);
                        return true;
                    case 4:
                        readSettings(aVar, medium, b2, i);
                        return true;
                    case 5:
                        readPushPromise(aVar, medium, b2, i);
                        return true;
                    case 6:
                        readPing(aVar, medium, b2, i);
                        return true;
                    case 7:
                        readGoAway(aVar, medium, b2, i);
                        return true;
                    case 8:
                        readWindowUpdate(aVar, medium, b2, i);
                        return true;
                    default:
                        this.a.skip(medium);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // defpackage.dj6
        public void readConnectionPreface() throws IOException {
            if (this.c) {
                return;
            }
            ByteString byteString = this.a.readByteString(ca7.b.size());
            if (ca7.a.isLoggable(Level.FINE)) {
                ca7.a.fine(String.format("<< CONNECTION %s", byteString.hex()));
            }
            if (!ca7.b.equals(byteString)) {
                throw ca7.ioException("Expected a connection header but was %s", byteString.utf8());
            }
        }

        private void readPriority(dj6.a aVar, int i) throws IOException {
            int i2 = this.a.readInt();
            aVar.priority(i, i2 & Integer.MAX_VALUE, (this.a.readByte() & 255) + 1, (Integer.MIN_VALUE & i2) != 0);
        }
    }
}
