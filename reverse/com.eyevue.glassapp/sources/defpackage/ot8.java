package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class ot8 {
    public final Readable a;

    @tv1
    public final Reader b;
    public final CharBuffer c;
    public final char[] d;
    public final Queue<String> e;
    public final it8 f;

    public class a extends it8 {
        public a() {
        }

        @Override // defpackage.it8
        public void c(String line, String end) {
            ot8.this.e.add(line);
        }
    }

    public ot8(Readable readable) {
        CharBuffer charBufferC = fu1.c();
        this.c = charBufferC;
        this.d = charBufferC.array();
        this.e = new ArrayDeque();
        this.f = new a();
        this.a = (Readable) bqc.checkNotNull(readable);
        this.b = readable instanceof Reader ? (Reader) readable : null;
    }

    @vn1
    @tv1
    public String readLine() throws IOException {
        int i;
        while (this.e.peek() == null) {
            u58.a(this.c);
            Reader reader = this.b;
            if (reader != null) {
                char[] cArr = this.d;
                i = reader.read(cArr, 0, cArr.length);
            } else {
                i = this.a.read(this.c);
            }
            if (i == -1) {
                this.f.b();
                break;
            }
            this.f.a(this.d, 0, i);
        }
        return this.e.poll();
    }
}
