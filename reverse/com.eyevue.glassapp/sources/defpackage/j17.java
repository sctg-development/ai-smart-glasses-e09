package defpackage;

import java.io.Closeable;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes6.dex */
@kza
public class j17 implements Closeable {
    public static final int Y = 512;
    public static final int Z = 2;
    public static final int g1 = 35615;
    public static final int h1 = 10;
    public static final int i1 = 8;
    public static final int j1 = 2;
    public static final int k1 = 4;
    public static final int l1 = 8;
    public static final int m1 = 16;
    public int H;
    public int L;
    public long M;
    public int e;
    public int f;
    public Inflater m;
    public final en2 a = new en2();
    public final CRC32 b = new CRC32();
    public final b c = new b(this, null);
    public final byte[] d = new byte[512];
    public c C = c.HEADER;
    public boolean F = false;
    public int N = 0;
    public int Q = 0;
    public boolean X = true;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.HEADER_EXTRA_LEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.HEADER_EXTRA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.HEADER_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.HEADER_COMMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[c.HEADER_CRC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[c.INITIALIZE_INFLATER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[c.INFLATING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[c.INFLATER_NEEDS_INPUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[c.TRAILER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean readBytesUntilZero() {
            while (readableBytes() > 0) {
                if (readUnsignedByte() == 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int readUnsignedByte() {
            int unsignedByte;
            if (j17.this.f - j17.this.e > 0) {
                unsignedByte = j17.this.d[j17.this.e] & 255;
                j17.c(j17.this, 1);
            } else {
                unsignedByte = j17.this.a.readUnsignedByte();
            }
            j17.this.b.update(unsignedByte);
            j17.g(j17.this, 1);
            return unsignedByte;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long readUnsignedInt() {
            return ((long) readUnsignedShort()) | (((long) readUnsignedShort()) << 16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int readUnsignedShort() {
            return readUnsignedByte() | (readUnsignedByte() << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int readableBytes() {
            return (j17.this.f - j17.this.e) + j17.this.a.readableBytes();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void skipBytes(int i) {
            int i2;
            int i3 = j17.this.f - j17.this.e;
            if (i3 > 0) {
                int iMin = Math.min(i3, i);
                j17.this.b.update(j17.this.d, j17.this.e, iMin);
                j17.c(j17.this, iMin);
                i2 = i - iMin;
            } else {
                i2 = i;
            }
            if (i2 > 0) {
                byte[] bArr = new byte[512];
                int i4 = 0;
                while (i4 < i2) {
                    int iMin2 = Math.min(i2 - i4, 512);
                    j17.this.a.readBytes(bArr, 0, iMin2);
                    j17.this.b.update(bArr, 0, iMin2);
                    i4 += iMin2;
                }
            }
            j17.g(j17.this, i);
        }

        public /* synthetic */ b(j17 j17Var, a aVar) {
            this();
        }
    }

    public enum c {
        HEADER,
        HEADER_EXTRA_LEN,
        HEADER_EXTRA,
        HEADER_NAME,
        HEADER_COMMENT,
        HEADER_CRC,
        INITIALIZE_INFLATER,
        INFLATING,
        INFLATER_NEEDS_INPUT,
        TRAILER
    }

    public static /* synthetic */ int c(j17 j17Var, int i) {
        int i2 = j17Var.e + i;
        j17Var.e = i2;
        return i2;
    }

    private boolean fill() {
        bqc.checkState(this.m != null, "inflater is null");
        bqc.checkState(this.e == this.f, "inflaterInput has unconsumed bytes");
        int iMin = Math.min(this.a.readableBytes(), 512);
        if (iMin == 0) {
            return false;
        }
        this.e = 0;
        this.f = iMin;
        this.a.readBytes(this.d, 0, iMin);
        this.m.setInput(this.d, this.e, iMin);
        this.C = c.INFLATING;
        return true;
    }

    public static /* synthetic */ int g(j17 j17Var, int i) {
        int i2 = j17Var.N + i;
        j17Var.N = i2;
        return i2;
    }

    private int inflate(byte[] bArr, int i, int i2) throws ZipException, DataFormatException {
        bqc.checkState(this.m != null, "inflater is null");
        try {
            int totalIn = this.m.getTotalIn();
            int iInflate = this.m.inflate(bArr, i, i2);
            int totalIn2 = this.m.getTotalIn() - totalIn;
            this.N += totalIn2;
            this.Q += totalIn2;
            this.e += totalIn2;
            this.b.update(bArr, i, iInflate);
            if (this.m.finished()) {
                this.M = this.m.getBytesWritten() & 4294967295L;
                this.C = c.TRAILER;
            } else if (this.m.needsInput()) {
                this.C = c.INFLATER_NEEDS_INPUT;
            }
            return iInflate;
        } catch (DataFormatException e) {
            throw new DataFormatException("Inflater data format exception: " + e.getMessage());
        }
    }

    private boolean initializeInflater() {
        Inflater inflater = this.m;
        if (inflater == null) {
            this.m = new Inflater(true);
        } else {
            inflater.reset();
        }
        this.b.reset();
        int i = this.f;
        int i2 = this.e;
        int i3 = i - i2;
        if (i3 > 0) {
            this.m.setInput(this.d, i2, i3);
            this.C = c.INFLATING;
        } else {
            this.C = c.INFLATER_NEEDS_INPUT;
        }
        return true;
    }

    private boolean processHeader() throws ZipException {
        if (this.c.readableBytes() < 10) {
            return false;
        }
        if (this.c.readUnsignedShort() != 35615) {
            throw new ZipException("Not in GZIP format");
        }
        if (this.c.readUnsignedByte() != 8) {
            throw new ZipException("Unsupported compression method");
        }
        this.H = this.c.readUnsignedByte();
        this.c.skipBytes(6);
        this.C = c.HEADER_EXTRA_LEN;
        return true;
    }

    private boolean processHeaderComment() {
        if ((this.H & 16) != 16) {
            this.C = c.HEADER_CRC;
            return true;
        }
        if (!this.c.readBytesUntilZero()) {
            return false;
        }
        this.C = c.HEADER_CRC;
        return true;
    }

    private boolean processHeaderCrc() throws ZipException {
        if ((this.H & 2) != 2) {
            this.C = c.INITIALIZE_INFLATER;
            return true;
        }
        if (this.c.readableBytes() < 2) {
            return false;
        }
        if ((((int) this.b.getValue()) & 65535) != this.c.readUnsignedShort()) {
            throw new ZipException("Corrupt GZIP header");
        }
        this.C = c.INITIALIZE_INFLATER;
        return true;
    }

    private boolean processHeaderExtra() {
        int i = this.c.readableBytes();
        int i2 = this.L;
        if (i < i2) {
            return false;
        }
        this.c.skipBytes(i2);
        this.C = c.HEADER_NAME;
        return true;
    }

    private boolean processHeaderExtraLen() {
        if ((this.H & 4) != 4) {
            this.C = c.HEADER_NAME;
            return true;
        }
        if (this.c.readableBytes() < 2) {
            return false;
        }
        this.L = this.c.readUnsignedShort();
        this.C = c.HEADER_EXTRA;
        return true;
    }

    private boolean processHeaderName() {
        if ((this.H & 8) != 8) {
            this.C = c.HEADER_COMMENT;
            return true;
        }
        if (!this.c.readBytesUntilZero()) {
            return false;
        }
        this.C = c.HEADER_COMMENT;
        return true;
    }

    private boolean processTrailer() throws ZipException {
        if (this.m != null && this.c.readableBytes() <= 18) {
            this.m.end();
            this.m = null;
        }
        if (this.c.readableBytes() < 8) {
            return false;
        }
        if (this.b.getValue() != this.c.readUnsignedInt() || this.M != this.c.readUnsignedInt()) {
            throw new ZipException("Corrupt GZIP trailer");
        }
        this.b.reset();
        this.C = c.HEADER;
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.F) {
            return;
        }
        this.F = true;
        this.a.close();
        Inflater inflater = this.m;
        if (inflater != null) {
            inflater.end();
            this.m = null;
        }
    }

    public void h(z8d z8dVar) {
        bqc.checkState(!this.F, "GzipInflatingBuffer is closed");
        this.a.addBuffer(z8dVar);
        this.X = false;
    }

    public int i() {
        int i = this.N;
        this.N = 0;
        return i;
    }

    public int j() {
        int i = this.Q;
        this.Q = 0;
        return i;
    }

    public boolean k() {
        bqc.checkState(!this.F, "GzipInflatingBuffer is closed");
        return (this.c.readableBytes() == 0 && this.C == c.HEADER) ? false : true;
    }

    public int l(byte[] bArr, int i, int i2) throws ZipException, DataFormatException {
        boolean zProcessTrailer;
        boolean z = true;
        bqc.checkState(!this.F, "GzipInflatingBuffer is closed");
        int iInflate = 0;
        while (true) {
            zProcessTrailer = true;
            while (true) {
                if (zProcessTrailer) {
                    int i3 = i2 - iInflate;
                    if (i3 > 0) {
                        switch (a.a[this.C.ordinal()]) {
                            case 1:
                                zProcessTrailer = processHeader();
                                break;
                            case 2:
                                zProcessTrailer = processHeaderExtraLen();
                                break;
                            case 3:
                                zProcessTrailer = processHeaderExtra();
                                break;
                            case 4:
                                zProcessTrailer = processHeaderName();
                                break;
                            case 5:
                                zProcessTrailer = processHeaderComment();
                                break;
                            case 6:
                                zProcessTrailer = processHeaderCrc();
                                break;
                            case 7:
                                zProcessTrailer = initializeInflater();
                                break;
                            case 8:
                                iInflate += inflate(bArr, i + iInflate, i3);
                                if (this.C == c.TRAILER) {
                                    zProcessTrailer = processTrailer();
                                }
                                break;
                            case 9:
                                zProcessTrailer = fill();
                                break;
                            case 10:
                                zProcessTrailer = processTrailer();
                                break;
                            default:
                                throw new AssertionError("Invalid state: " + this.C);
                        }
                    }
                }
            }
        }
        if (zProcessTrailer && (this.C != c.HEADER || this.c.readableBytes() >= 10)) {
            z = false;
        }
        this.X = z;
        return iInflate;
    }

    public boolean m() {
        bqc.checkState(!this.F, "GzipInflatingBuffer is closed");
        return this.X;
    }
}
