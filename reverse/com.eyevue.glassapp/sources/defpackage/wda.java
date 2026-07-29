package defpackage;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
@c00
@smd(19)
@fpd({fpd.a.LIBRARY})
public class wda {
    public static final int a = 1164798569;
    public static final int b = 1701669481;
    public static final int c = 1835365473;

    public static class a implements d {

        @kya
        public final ByteBuffer c;

        public a(@kya ByteBuffer byteBuffer) {
            this.c = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // wda.d
        public long getPosition() {
            return this.c.position();
        }

        @Override // wda.d
        public int readTag() throws IOException {
            return this.c.getInt();
        }

        @Override // wda.d
        public long readUnsignedInt() throws IOException {
            return wda.d(this.c.getInt());
        }

        @Override // wda.d
        public int readUnsignedShort() throws IOException {
            return wda.e(this.c.getShort());
        }

        @Override // wda.d
        public void skip(int i) throws IOException {
            ByteBuffer byteBuffer = this.c;
            byteBuffer.position(byteBuffer.position() + i);
        }
    }

    public static class b implements d {

        @kya
        public final byte[] c;

        @kya
        public final ByteBuffer d;

        @kya
        public final InputStream e;
        public long f = 0;

        public b(@kya InputStream inputStream) {
            this.e = inputStream;
            byte[] bArr = new byte[4];
            this.c = bArr;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.d = byteBufferWrap;
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        }

        private void read(@nu7(from = 0, to = 4) int i) throws IOException {
            if (this.e.read(this.c, 0, i) != i) {
                throw new IOException("read failed");
            }
            this.f += (long) i;
        }

        @Override // wda.d
        public long getPosition() {
            return this.f;
        }

        @Override // wda.d
        public int readTag() throws IOException {
            this.d.position(0);
            read(4);
            return this.d.getInt();
        }

        @Override // wda.d
        public long readUnsignedInt() throws IOException {
            this.d.position(0);
            read(4);
            return wda.d(this.d.getInt());
        }

        @Override // wda.d
        public int readUnsignedShort() throws IOException {
            this.d.position(0);
            read(2);
            return wda.e(this.d.getShort());
        }

        @Override // wda.d
        public void skip(int i) throws IOException {
            while (i > 0) {
                int iSkip = (int) this.e.skip(i);
                if (iSkip < 1) {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
                i -= iSkip;
                this.f += (long) iSkip;
            }
        }
    }

    public static class c {
        public final long a;
        public final long b;

        public c(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public long a() {
            return this.b;
        }

        public long b() {
            return this.a;
        }
    }

    public interface d {
        public static final int a = 2;
        public static final int b = 4;

        long getPosition();

        int readTag() throws IOException;

        long readUnsignedInt() throws IOException;

        int readUnsignedShort() throws IOException;

        void skip(int i) throws IOException;
    }

    private wda() {
    }

    public static vda a(AssetManager assetManager, String str) throws IOException {
        InputStream inputStreamOpen = assetManager.open(str);
        try {
            vda vdaVarB = b(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return vdaVarB;
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static vda b(InputStream inputStream) throws IOException {
        b bVar = new b(inputStream);
        c cVarFindOffsetInfo = findOffsetInfo(bVar);
        bVar.skip((int) (cVarFindOffsetInfo.b() - bVar.getPosition()));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) cVarFindOffsetInfo.a());
        int i = inputStream.read(byteBufferAllocate.array());
        if (i == cVarFindOffsetInfo.a()) {
            return vda.getRootAsMetadataList(byteBufferAllocate);
        }
        throw new IOException("Needed " + cVarFindOffsetInfo.a() + " bytes, got " + i);
    }

    public static vda c(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) findOffsetInfo(new a(byteBufferDuplicate)).b());
        return vda.getRootAsMetadataList(byteBufferDuplicate);
    }

    public static long d(int i) {
        return ((long) i) & 4294967295L;
    }

    public static int e(short s) {
        return s & czg.d;
    }

    private static c findOffsetInfo(d dVar) throws IOException {
        long unsignedInt;
        dVar.skip(4);
        int unsignedShort = dVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        dVar.skip(6);
        int i = 0;
        while (true) {
            if (i >= unsignedShort) {
                unsignedInt = -1;
                break;
            }
            int tag = dVar.readTag();
            dVar.skip(4);
            unsignedInt = dVar.readUnsignedInt();
            dVar.skip(4);
            if (1835365473 == tag) {
                break;
            }
            i++;
        }
        if (unsignedInt != -1) {
            dVar.skip((int) (unsignedInt - dVar.getPosition()));
            dVar.skip(12);
            long unsignedInt2 = dVar.readUnsignedInt();
            for (int i2 = 0; i2 < unsignedInt2; i2++) {
                int tag2 = dVar.readTag();
                long unsignedInt3 = dVar.readUnsignedInt();
                long unsignedInt4 = dVar.readUnsignedInt();
                if (1164798569 == tag2 || 1701669481 == tag2) {
                    return new c(unsignedInt3 + unsignedInt, unsignedInt4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }
}
