package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class bu8 implements yfe<String> {

    @dza
    public final BufferedReader a;

    public static final class a implements Iterator<String>, cc8 {
        public String a;
        public boolean b;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.a == null && !this.b) {
                String line = bu8.this.a.readLine();
                this.a = line;
                if (line == null) {
                    this.b = true;
                }
            }
            return this.a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.a;
            this.a = null;
            t08.checkNotNull(str);
            return str;
        }
    }

    public bu8(@dza BufferedReader bufferedReader) {
        t08.checkNotNullParameter(bufferedReader, "reader");
        this.a = bufferedReader;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<String> iterator() {
        return new a();
    }
}
