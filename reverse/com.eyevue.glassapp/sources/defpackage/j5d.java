package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class j5d implements Closeable {
    public static final int C = 4096;
    public static final int F = 16;
    public static final Logger m = Logger.getLogger(j5d.class.getName());
    public final RandomAccessFile a;
    public int b;
    public int c;
    public b d;
    public b e;
    public final byte[] f;

    public class a implements d {
        public boolean a = true;
        public final /* synthetic */ StringBuilder b;

        public a(StringBuilder sb) {
            this.b = sb;
        }

        @Override // j5d.d
        public void read(InputStream inputStream, int i) throws IOException {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(", ");
            }
            this.b.append(i);
        }
    }

    public static class b {
        public static final int c = 4;
        public static final b d = new b(0, 0);
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.a + ", length = " + this.b + "]";
        }
    }

    public final class c extends InputStream {
        public int a;
        public int b;

        public /* synthetic */ c(j5d j5dVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            j5d.nonNull(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.b;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            j5d.this.ringRead(this.a, bArr, i, i2);
            this.a = j5d.this.wrapPosition(this.a + i2);
            this.b -= i2;
            return i2;
        }

        private c(b bVar) {
            this.a = j5d.this.wrapPosition(bVar.a + 4);
            this.b = bVar.b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.b == 0) {
                return -1;
            }
            j5d.this.a.seek(this.a);
            int i = j5d.this.a.read();
            this.a = j5d.this.wrapPosition(this.a + 1);
            this.b--;
            return i;
        }
    }

    public interface d {
        void read(InputStream inputStream, int i) throws IOException;
    }

    public j5d(File file) throws IOException {
        this.f = new byte[16];
        if (!file.exists()) {
            initialize(file);
        }
        this.a = open(file);
        readHeader();
    }

    private void expandIfNecessary(int i) throws IOException {
        int i2 = i + 4;
        int iRemainingBytes = remainingBytes();
        if (iRemainingBytes >= i2) {
            return;
        }
        int i3 = this.b;
        do {
            iRemainingBytes += i3;
            i3 <<= 1;
        } while (iRemainingBytes < i2);
        setLength(i3);
        b bVar = this.e;
        int iWrapPosition = wrapPosition(bVar.a + 4 + bVar.b);
        if (iWrapPosition < this.d.a) {
            FileChannel channel = this.a.getChannel();
            channel.position(this.b);
            long j = iWrapPosition - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.e.a;
        int i5 = this.d.a;
        if (i4 < i5) {
            int i6 = (this.b + i4) - 16;
            writeHeader(i3, this.c, i5, i6);
            this.e = new b(i6, this.e.b);
        } else {
            writeHeader(i3, this.c, i5, i4);
        }
        this.b = i3;
    }

    private static void initialize(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileOpen = open(file2);
        try {
            randomAccessFileOpen.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            randomAccessFileOpen.seek(0L);
            byte[] bArr = new byte[16];
            writeInts(bArr, 4096, 0, 0, 0);
            randomAccessFileOpen.write(bArr);
            randomAccessFileOpen.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileOpen.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T nonNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile open(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private b readElement(int i) throws IOException {
        if (i == 0) {
            return b.d;
        }
        this.a.seek(i);
        return new b(i, this.a.readInt());
    }

    private void readHeader() throws IOException {
        this.a.seek(0L);
        this.a.readFully(this.f);
        int i = readInt(this.f, 0);
        this.b = i;
        if (i <= this.a.length()) {
            this.c = readInt(this.f, 4);
            int i2 = readInt(this.f, 8);
            int i3 = readInt(this.f, 12);
            this.d = readElement(i2);
            this.e = readElement(i3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.b + ", Actual length: " + this.a.length());
    }

    private static int readInt(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    private int remainingBytes() {
        return this.b - usedBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ringRead(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iWrapPosition = wrapPosition(i);
        int i4 = iWrapPosition + i3;
        int i5 = this.b;
        if (i4 <= i5) {
            this.a.seek(iWrapPosition);
            this.a.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iWrapPosition;
        this.a.seek(iWrapPosition);
        this.a.readFully(bArr, i2, i6);
        this.a.seek(16L);
        this.a.readFully(bArr, i2 + i6, i3 - i6);
    }

    private void ringWrite(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iWrapPosition = wrapPosition(i);
        int i4 = iWrapPosition + i3;
        int i5 = this.b;
        if (i4 <= i5) {
            this.a.seek(iWrapPosition);
            this.a.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iWrapPosition;
        this.a.seek(iWrapPosition);
        this.a.write(bArr, i2, i6);
        this.a.seek(16L);
        this.a.write(bArr, i2 + i6, i3 - i6);
    }

    private void setLength(int i) throws IOException {
        this.a.setLength(i);
        this.a.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int wrapPosition(int i) {
        int i2 = this.b;
        return i < i2 ? i : (i + 16) - i2;
    }

    private void writeHeader(int i, int i2, int i3, int i4) throws IOException {
        writeInts(this.f, i, i2, i3, i4);
        this.a.seek(0L);
        this.a.write(this.f);
    }

    private static void writeInt(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private static void writeInts(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            writeInt(bArr, i, i2);
            i += 4;
        }
    }

    public void add(byte[] bArr) throws IOException {
        add(bArr, 0, bArr.length);
    }

    public synchronized void clear() throws IOException {
        try {
            writeHeader(4096, 0, 0, 0);
            this.c = 0;
            b bVar = b.d;
            this.d = bVar;
            this.e = bVar;
            if (this.b > 4096) {
                setLength(4096);
            }
            this.b = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.a.close();
    }

    public synchronized void forEach(d dVar) throws IOException {
        int iWrapPosition = this.d.a;
        for (int i = 0; i < this.c; i++) {
            b element = readElement(iWrapPosition);
            dVar.read(new c(this, element, null), element.b);
            iWrapPosition = wrapPosition(element.a + 4 + element.b);
        }
    }

    public boolean hasSpaceFor(int i, int i2) {
        return (usedBytes() + 4) + i <= i2;
    }

    public synchronized boolean isEmpty() {
        return this.c == 0;
    }

    public synchronized byte[] peek() throws IOException {
        if (isEmpty()) {
            return null;
        }
        b bVar = this.d;
        int i = bVar.b;
        byte[] bArr = new byte[i];
        ringRead(bVar.a + 4, bArr, 0, i);
        return bArr;
    }

    public synchronized void remove() throws IOException {
        try {
            if (isEmpty()) {
                throw new NoSuchElementException();
            }
            if (this.c == 1) {
                clear();
            } else {
                b bVar = this.d;
                int iWrapPosition = wrapPosition(bVar.a + 4 + bVar.b);
                ringRead(iWrapPosition, this.f, 0, 4);
                int i = readInt(this.f, 0);
                writeHeader(this.b, this.c - 1, iWrapPosition, this.e.a);
                this.c--;
                this.d = new b(iWrapPosition, i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int size() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(g2.k);
        sb.append("fileLength=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", first=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", element lengths=[");
        try {
            forEach(new a(sb));
        } catch (IOException e) {
            m.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public int usedBytes() {
        if (this.c == 0) {
            return 16;
        }
        b bVar = this.e;
        int i = bVar.a;
        int i2 = this.d.a;
        return i >= i2 ? (i - i2) + 4 + bVar.b + 16 : (((i + 4) + bVar.b) + this.b) - i2;
    }

    public synchronized void add(byte[] bArr, int i, int i2) throws IOException {
        int iWrapPosition;
        try {
            nonNull(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            expandIfNecessary(i2);
            boolean zIsEmpty = isEmpty();
            if (zIsEmpty) {
                iWrapPosition = 16;
            } else {
                b bVar = this.e;
                iWrapPosition = wrapPosition(bVar.a + 4 + bVar.b);
            }
            b bVar2 = new b(iWrapPosition, i2);
            writeInt(this.f, 0, i2);
            ringWrite(bVar2.a, this.f, 0, 4);
            ringWrite(bVar2.a + 4, bArr, i, i2);
            writeHeader(this.b, this.c + 1, zIsEmpty ? bVar2.a : this.d.a, bVar2.a);
            this.e = bVar2;
            this.c++;
            if (zIsEmpty) {
                this.d = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public j5d(RandomAccessFile randomAccessFile) throws IOException {
        this.f = new byte[16];
        this.a = randomAccessFile;
        readHeader();
    }

    public synchronized void peek(d dVar) throws IOException {
        if (this.c > 0) {
            dVar.read(new c(this, this.d, null), this.d.b);
        }
    }
}
