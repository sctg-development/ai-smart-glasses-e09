package okio.internal;

import defpackage.dza;
import defpackage.fb8;
import defpackage.p9f;
import defpackage.svg;
import defpackage.t08;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: renamed from: okio.internal.-RealBufferedSink, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n1#1,219:1\n1#2:220\n51#3:221\n51#3:222\n51#3:223\n51#3:224\n51#3:225\n51#3:226\n51#3:227\n51#3:228\n51#3:229\n51#3:230\n51#3:231\n51#3:232\n51#3:233\n51#3:234\n51#3:235\n51#3:236\n51#3:237\n51#3:238\n51#3:239\n51#3:240\n51#3:241\n51#3:242\n51#3:243\n51#3:244\n51#3:245\n51#3:246\n51#3:247\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n*L\n35#1:221\n41#1:222\n51#1:223\n57#1:224\n67#1:225\n73#1:226\n79#1:227\n89#1:228\n96#1:229\n107#1:230\n117#1:231\n123#1:232\n129#1:233\n135#1:234\n141#1:235\n147#1:236\n153#1:237\n159#1:238\n165#1:239\n171#1:240\n172#1:241\n178#1:242\n179#1:243\n185#1:244\n186#1:245\n198#1:246\n199#1:247\n*E\n"})
@fb8(name = "-RealBufferedSink")
public final class RealBufferedSink {
    public static final void commonClose(@dza okio.RealBufferedSink realBufferedSink) throws Throwable {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            return;
        }
        if (realBufferedSink.bufferField.size() > 0) {
            Sink sink = realBufferedSink.sink;
            Buffer buffer = realBufferedSink.bufferField;
            sink.write(buffer, buffer.size());
        }
        th = null;
        try {
            realBufferedSink.sink.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        realBufferedSink.closed = true;
        if (th != null) {
            throw th;
        }
    }

    @dza
    public static final BufferedSink commonEmit(@dza okio.RealBufferedSink realBufferedSink) throws IOException {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        long size = realBufferedSink.bufferField.size();
        if (size > 0) {
            realBufferedSink.sink.write(realBufferedSink.bufferField, size);
        }
        return realBufferedSink;
    }

    @dza
    public static final BufferedSink commonEmitCompleteSegments(@dza okio.RealBufferedSink realBufferedSink) throws IOException {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        long jCompleteSegmentByteCount = realBufferedSink.bufferField.completeSegmentByteCount();
        if (jCompleteSegmentByteCount > 0) {
            realBufferedSink.sink.write(realBufferedSink.bufferField, jCompleteSegmentByteCount);
        }
        return realBufferedSink;
    }

    public static final void commonFlush(@dza okio.RealBufferedSink realBufferedSink) throws IOException {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        if (realBufferedSink.bufferField.size() > 0) {
            Sink sink = realBufferedSink.sink;
            Buffer buffer = realBufferedSink.bufferField;
            sink.write(buffer, buffer.size());
        }
        realBufferedSink.sink.flush();
    }

    @dza
    public static final Timeout commonTimeout(@dza okio.RealBufferedSink realBufferedSink) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        return realBufferedSink.sink.timeout();
    }

    @dza
    public static final String commonToString(@dza okio.RealBufferedSink realBufferedSink) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        return "buffer(" + realBufferedSink.sink + ')';
    }

    public static final void commonWrite(@dza okio.RealBufferedSink realBufferedSink, @dza Buffer buffer, long j) throws IOException {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(buffer, "source");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.write(buffer, j);
        realBufferedSink.emitCompleteSegments();
    }

    public static final long commonWriteAll(@dza okio.RealBufferedSink realBufferedSink, @dza Source source) throws IOException {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(source, "source");
        long j = 0;
        while (true) {
            long j2 = source.read(realBufferedSink.bufferField, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            realBufferedSink.emitCompleteSegments();
        }
    }

    @dza
    public static final BufferedSink commonWriteByte(@dza okio.RealBufferedSink realBufferedSink, int i) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeByte(i);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteDecimalLong(@dza okio.RealBufferedSink realBufferedSink, long j) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeDecimalLong(j);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteHexadecimalUnsignedLong(@dza okio.RealBufferedSink realBufferedSink, long j) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeHexadecimalUnsignedLong(j);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteInt(@dza okio.RealBufferedSink realBufferedSink, int i) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeInt(i);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteIntLe(@dza okio.RealBufferedSink realBufferedSink, int i) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeIntLe(i);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteLong(@dza okio.RealBufferedSink realBufferedSink, long j) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeLong(j);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteLongLe(@dza okio.RealBufferedSink realBufferedSink, long j) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeLongLe(j);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteShort(@dza okio.RealBufferedSink realBufferedSink, int i) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeShort(i);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteShortLe(@dza okio.RealBufferedSink realBufferedSink, int i) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeShortLe(i);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteUtf8(@dza okio.RealBufferedSink realBufferedSink, @dza String str) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(str, svg.b.e);
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeUtf8(str);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWriteUtf8CodePoint(@dza okio.RealBufferedSink realBufferedSink, int i) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.closed) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.bufferField.writeUtf8CodePoint(i);
        return realBufferedSink.emitCompleteSegments();
    }

    @dza
    public static final BufferedSink commonWrite(@dza okio.RealBufferedSink realBufferedSink, @dza ByteString byteString) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(byteString, "byteString");
        if (!realBufferedSink.closed) {
            realBufferedSink.bufferField.write(byteString);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @dza
    public static final BufferedSink commonWriteUtf8(@dza okio.RealBufferedSink realBufferedSink, @dza String str, int i, int i2) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(str, svg.b.e);
        if (!realBufferedSink.closed) {
            realBufferedSink.bufferField.writeUtf8(str, i, i2);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @dza
    public static final BufferedSink commonWrite(@dza okio.RealBufferedSink realBufferedSink, @dza ByteString byteString, int i, int i2) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(byteString, "byteString");
        if (!realBufferedSink.closed) {
            realBufferedSink.bufferField.write(byteString, i, i2);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @dza
    public static final BufferedSink commonWrite(@dza okio.RealBufferedSink realBufferedSink, @dza byte[] bArr) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(bArr, "source");
        if (!realBufferedSink.closed) {
            realBufferedSink.bufferField.write(bArr);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @dza
    public static final BufferedSink commonWrite(@dza okio.RealBufferedSink realBufferedSink, @dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(bArr, "source");
        if (!realBufferedSink.closed) {
            realBufferedSink.bufferField.write(bArr, i, i2);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @dza
    public static final BufferedSink commonWrite(@dza okio.RealBufferedSink realBufferedSink, @dza Source source, long j) throws IOException {
        t08.checkNotNullParameter(realBufferedSink, "<this>");
        t08.checkNotNullParameter(source, "source");
        while (j > 0) {
            long j2 = source.read(realBufferedSink.bufferField, j);
            if (j2 != -1) {
                j -= j2;
                realBufferedSink.emitCompleteSegments();
            } else {
                throw new EOFException();
            }
        }
        return realBufferedSink;
    }
}
