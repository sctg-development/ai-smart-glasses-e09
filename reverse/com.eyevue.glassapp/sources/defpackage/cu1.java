package defpackage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public abstract class cu1 {
    public Writer openBufferedStream() throws IOException {
        Writer writerOpenStream = openStream();
        return writerOpenStream instanceof BufferedWriter ? (BufferedWriter) writerOpenStream : new BufferedWriter(writerOpenStream);
    }

    public abstract Writer openStream() throws IOException;

    public void write(CharSequence charSequence) throws IOException {
        bqc.checkNotNull(charSequence);
        q32 q32VarCreate = q32.create();
        try {
            Writer writer = (Writer) q32VarCreate.register(openStream());
            writer.append(charSequence);
            writer.flush();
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
    public long writeFrom(Readable readable) throws IOException {
        bqc.checkNotNull(readable);
        q32 q32VarCreate = q32.create();
        try {
            Writer writer = (Writer) q32VarCreate.register(openStream());
            long jCopy = fu1.copy(readable, writer);
            writer.flush();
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

    public void writeLines(Iterable<? extends CharSequence> lines) throws IOException {
        writeLines(lines, System.getProperty("line.separator"));
    }

    public void writeLines(Iterable<? extends CharSequence> lines, String lineSeparator) throws IOException {
        bqc.checkNotNull(lines);
        bqc.checkNotNull(lineSeparator);
        q32 q32VarCreate = q32.create();
        try {
            Writer writer = (Writer) q32VarCreate.register(openBufferedStream());
            Iterator<? extends CharSequence> it = lines.iterator();
            while (it.hasNext()) {
                writer.append(it.next()).append((CharSequence) lineSeparator);
            }
            writer.flush();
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
}
