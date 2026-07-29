package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes4.dex */
public class cq4 implements Closeable, zp4 {
    public final int a = 1179403647;
    public final FileChannel b;

    public cq4(final File file) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.b = new FileInputStream(file).getChannel();
    }

    private long offsetFromVma(final zp4.b header, final long numEntries, final long vma) throws IOException {
        for (long j = 0; j < numEntries; j++) {
            zp4.c programHeader = header.getProgramHeader(j);
            if (programHeader.a == 1) {
                long j2 = programHeader.c;
                if (j2 <= vma && vma <= programHeader.d + j2) {
                    return (vma - j2) + programHeader.b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public void a(final ByteBuffer buffer, long offset, final int length) throws IOException {
        buffer.position(0);
        buffer.limit(length);
        long j = 0;
        while (j < length) {
            int i = this.b.read(buffer, offset + j);
            if (i == -1) {
                throw new EOFException();
            }
            j += (long) i;
        }
        buffer.position(0);
    }

    public short b(final ByteBuffer buffer, final long offset) throws IOException {
        a(buffer, offset, 1);
        return (short) (buffer.get() & 255);
    }

    public int c(final ByteBuffer buffer, final long offset) throws IOException {
        a(buffer, offset, 2);
        return buffer.getShort() & czg.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    public long d(final ByteBuffer buffer, final long offset) throws IOException {
        a(buffer, offset, 8);
        return buffer.getLong();
    }

    public String e(final ByteBuffer buffer, long offset) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j = 1 + offset;
            short sB = b(buffer, offset);
            if (sB == 0) {
                return sb.toString();
            }
            sb.append((char) sB);
            offset = j;
        }
    }

    public long f(final ByteBuffer buffer, final long offset) throws IOException {
        a(buffer, offset, 4);
        return ((long) buffer.getInt()) & 4294967295L;
    }

    public zp4.b parseHeader() throws IOException {
        this.b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (f(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sB = b(byteBufferAllocate, 4L);
        boolean z = b(byteBufferAllocate, 5L) == 2;
        if (sB == 1) {
            return new aq4(z, this);
        }
        if (sB == 2) {
            return new bq4(z, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    public List<String> parseNeededDependencies() throws IOException {
        long j;
        zp4.a dynamicStructure;
        this.b.position(0L);
        ArrayList arrayList = new ArrayList();
        zp4.b header = parseHeader();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(header.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = header.f;
        int i = 0;
        if (j2 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j2 = header.getSectionHeader(0).a;
        }
        long j3 = 0;
        while (true) {
            if (j3 >= j2) {
                j = 0;
                break;
            }
            zp4.c programHeader = header.getProgramHeader(j3);
            if (programHeader.a == 2) {
                j = programHeader.b;
                break;
            }
            j3++;
        }
        if (j == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j4 = 0;
        do {
            dynamicStructure = header.getDynamicStructure(j, i);
            long j5 = dynamicStructure.a;
            if (j5 == 1) {
                arrayList2.add(Long.valueOf(dynamicStructure.b));
            } else if (j5 == 5) {
                j4 = dynamicStructure.b;
            }
            i++;
        } while (dynamicStructure.a != 0);
        if (j4 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jOffsetFromVma = offsetFromVma(header, j2, j4);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(e(byteBufferAllocate, ((Long) it.next()).longValue() + jOffsetFromVma));
        }
        return arrayList;
    }
}
