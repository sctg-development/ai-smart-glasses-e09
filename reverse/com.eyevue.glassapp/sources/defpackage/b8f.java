package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class b8f {
    public static final String a = "time.android.com";
    public static final int b = 1000;
    public static final int c = 10;
    public static final int d = 24;
    public static final int e = 32;
    public static final int f = 40;
    public static final int g = 48;
    public static final int h = 123;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 5;
    public static final int l = 3;
    public static final int m = 3;
    public static final int n = 0;
    public static final int o = 15;
    public static final long p = 2208988800L;
    public static final Object q = new Object();
    public static final Object r = new Object();

    @k07("valueLock")
    public static boolean s = false;

    @k07("valueLock")
    public static long t = 0;

    @k07("valueLock")
    public static String u = "time.android.com";

    @k07("valueLock")
    public static int v = 1000;

    @k07("valueLock")
    public static long w = -9223372036854775807L;

    @k07("valueLock")
    public static long x = -9223372036854775807L;

    public interface b {
        void onInitializationFailed(IOException iOException);

        void onInitialized();
    }

    public static final class c implements pz8.b<pz8.e> {

        @l1b
        public final b a;

        public c(@l1b b bVar) {
            this.a = bVar;
        }

        @Override // pz8.b
        public void onLoadCanceled(pz8.e eVar, long j, long j2, boolean z) {
        }

        @Override // pz8.b
        public void onLoadCompleted(pz8.e eVar, long j, long j2) {
            if (this.a != null) {
                if (b8f.isInitialized()) {
                    this.a.onInitialized();
                } else {
                    this.a.onInitializationFailed(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // pz8.b
        public pz8.c onLoadError(pz8.e eVar, long j, long j2, IOException iOException, int i) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.onInitializationFailed(iOException);
            }
            return pz8.k;
        }
    }

    public static final class d implements pz8.e {
        private d() {
        }

        @Override // pz8.e
        public void cancelLoad() {
        }

        @Override // pz8.e
        public void load() throws IOException {
            synchronized (b8f.q) {
                synchronized (b8f.r) {
                    if (b8f.s) {
                        return;
                    }
                    long jLoadNtpTimeOffsetMs = b8f.loadNtpTimeOffsetMs();
                    synchronized (b8f.r) {
                        long unused = b8f.x = SystemClock.elapsedRealtime();
                        long unused2 = b8f.t = jLoadNtpTimeOffsetMs;
                        boolean unused3 = b8f.s = true;
                    }
                }
            }
        }
    }

    private b8f() {
    }

    private static void checkValidServerReply(byte b2, byte b3, int i2, long j2) throws IOException {
        if (b2 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b3 != 4 && b3 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b3));
        }
        if (i2 != 0 && i2 <= 15) {
            if (j2 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i2);
        }
    }

    public static long getElapsedRealtimeOffsetMs() {
        long j2;
        synchronized (r) {
            try {
                j2 = s ? t : ij1.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    public static long getMaxElapsedTimeUntilUpdateMs() {
        long j2;
        synchronized (r) {
            j2 = w;
        }
        return j2;
    }

    public static String getNtpHost() {
        String str;
        synchronized (r) {
            str = u;
        }
        return str;
    }

    public static int getTimeoutMs() {
        int i2;
        synchronized (r) {
            i2 = v;
        }
        return i2;
    }

    public static void initialize(@l1b pz8 pz8Var, @l1b b bVar) {
        if (isInitialized()) {
            if (bVar != null) {
                bVar.onInitialized();
            }
        } else {
            if (pz8Var == null) {
                pz8Var = new pz8("SntpClient");
            }
            pz8Var.startLoading(new d(), new c(bVar), 1);
        }
    }

    public static boolean isInitialized() {
        boolean z;
        synchronized (r) {
            try {
                if (x != ij1.b && w != ij1.b) {
                    s = s && SystemClock.elapsedRealtime() - x < w;
                }
                z = s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long loadNtpTimeOffsetMs() throws IOException {
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(getTimeoutMs());
            InetAddress[] allByName = InetAddress.getAllByName(getNtpHost());
            int length = allByName.length;
            SocketTimeoutException socketTimeoutException = null;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, allByName[i2], 123);
                bArr[0] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                writeTimestamp(bArr, 40, jCurrentTimeMillis);
                datagramSocket.send(datagramPacket);
                try {
                    datagramSocket.receive(new DatagramPacket(bArr, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j2 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
                    byte b2 = bArr[0];
                    int i4 = bArr[1] & 255;
                    long timestamp = readTimestamp(bArr, 24);
                    long timestamp2 = readTimestamp(bArr, 32);
                    long timestamp3 = readTimestamp(bArr, 40);
                    checkValidServerReply((byte) ((b2 >> 6) & 3), (byte) (b2 & 7), i4, timestamp3);
                    long j3 = (j2 + (((timestamp2 - timestamp) + (timestamp3 - j2)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j3;
                } catch (SocketTimeoutException e2) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e2;
                    } else {
                        socketTimeoutException.addSuppressed(e2);
                    }
                    int i5 = i3 + 1;
                    if (i3 >= 10) {
                        throw ((SocketTimeoutException) r80.checkNotNull(socketTimeoutException));
                    }
                    i2++;
                    i3 = i5;
                }
            }
            throw ((SocketTimeoutException) r80.checkNotNull(socketTimeoutException));
        } catch (Throwable th) {
            try {
                datagramSocket.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private static long read32(byte[] bArr, int i2) {
        int i3 = bArr[i2];
        int i4 = bArr[i2 + 1];
        int i5 = bArr[i2 + 2];
        int i6 = bArr[i2 + 3];
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        if ((i6 & 128) == 128) {
            i6 = (i6 & 127) + 128;
        }
        return (((long) i3) << 24) + (((long) i4) << 16) + (((long) i5) << 8) + ((long) i6);
    }

    private static long readTimestamp(byte[] bArr, int i2) {
        long j2 = read32(bArr, i2);
        long j3 = read32(bArr, i2 + 4);
        if (j2 == 0 && j3 == 0) {
            return 0L;
        }
        return ((j2 - p) * 1000) + ((j3 * 1000) / 4294967296L);
    }

    public static void setMaxElapsedTimeUntilUpdateMs(long j2) {
        synchronized (r) {
            w = j2;
        }
    }

    public static void setNtpHost(String str) {
        synchronized (r) {
            try {
                if (!u.equals(str)) {
                    u = str;
                    s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setTimeoutMs(int i2) {
        synchronized (r) {
            try {
                if (v != i2) {
                    v = i2;
                    s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void writeTimestamp(byte[] bArr, int i2, long j2) {
        if (j2 == 0) {
            Arrays.fill(bArr, i2, i2 + 8, (byte) 0);
            return;
        }
        long j3 = j2 / 1000;
        long j4 = j2 - (j3 * 1000);
        long j5 = j3 + p;
        bArr[i2] = (byte) (j5 >> 24);
        bArr[i2 + 1] = (byte) (j5 >> 16);
        bArr[i2 + 2] = (byte) (j5 >> 8);
        bArr[i2 + 3] = (byte) j5;
        long j6 = (j4 * 4294967296L) / 1000;
        bArr[i2 + 4] = (byte) (j6 >> 24);
        bArr[i2 + 5] = (byte) (j6 >> 16);
        bArr[i2 + 6] = (byte) (j6 >> 8);
        bArr[i2 + 7] = (byte) (Math.random() * 255.0d);
    }
}
