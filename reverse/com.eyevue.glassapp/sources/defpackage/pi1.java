package defpackage;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public abstract class pi1 {

    public final class b extends cu1 {
        public final Charset a;

        @Override // defpackage.cu1
        public Writer openStream() throws IOException {
            return new OutputStreamWriter(pi1.this.openStream(), this.a);
        }

        public String toString() {
            return pi1.this.toString() + ".asCharSink(" + this.a + wja.d;
        }

        private b(Charset charset) {
            this.a = (Charset) bqc.checkNotNull(charset);
        }
    }

    public cu1 asCharSink(Charset charset) {
        return new b(charset);
    }

    public OutputStream openBufferedStream() throws IOException {
        OutputStream outputStreamOpenStream = openStream();
        return outputStreamOpenStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStreamOpenStream : new BufferedOutputStream(outputStreamOpenStream);
    }

    public abstract OutputStream openStream() throws IOException;

    public void write(byte[] bytes) throws IOException {
        bqc.checkNotNull(bytes);
        q32 q32VarCreate = q32.create();
        try {
            OutputStream outputStream = (OutputStream) q32VarCreate.register(openStream());
            outputStream.write(bytes);
            outputStream.flush();
            q32VarCreate.close();
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    @vn1
    public long writeFrom(InputStream input) throws IOException {
        bqc.checkNotNull(input);
        q32 q32VarCreate = q32.create();
        try {
            OutputStream outputStream = (OutputStream) q32VarCreate.register(openStream());
            long jCopy = si1.copy(input, outputStream);
            outputStream.flush();
            q32VarCreate.close();
            return jCopy;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }
}
