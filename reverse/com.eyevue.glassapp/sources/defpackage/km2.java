package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class km2 {

    @dza
    @cb8
    public final hy7 a;
    public boolean b;

    public km2(@dza hy7 hy7Var) {
        t08.checkNotNullParameter(hy7Var, "writer");
        this.a = hy7Var;
        this.b = true;
    }

    public final void a(boolean z) {
        this.b = z;
    }

    public final boolean getWritingFirst() {
        return this.b;
    }

    public void indent() {
        this.b = true;
    }

    public void nextItem() {
        this.b = false;
    }

    public void nextItemIfNotFirst() {
        this.b = false;
    }

    public final void print(char c) {
        this.a.writeChar(c);
    }

    public void printQuoted(@dza String str) {
        t08.checkNotNullParameter(str, "value");
        this.a.writeQuoted(str);
    }

    public void space() {
    }

    public void unIndent() {
    }

    public final void print(@dza String str) {
        t08.checkNotNullParameter(str, "v");
        this.a.write(str);
    }

    public void print(float f) {
        this.a.write(String.valueOf(f));
    }

    public void print(double d) {
        this.a.write(String.valueOf(d));
    }

    public void print(byte b) {
        this.a.writeLong(b);
    }

    public void print(short s) {
        this.a.writeLong(s);
    }

    public void print(int i) {
        this.a.writeLong(i);
    }

    public void print(long j) {
        this.a.writeLong(j);
    }

    public void print(boolean z) {
        this.a.write(String.valueOf(z));
    }
}
