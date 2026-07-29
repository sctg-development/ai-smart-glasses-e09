package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class k9g {
    public static final int d = 0;
    public static final int e = 1;
    public final long a;
    public final String b;
    public int c;

    public k9g(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public long getId() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public int getState() {
        return this.c;
    }

    public k9g setState(int i) {
        this.c = i;
        return this;
    }

    public String toString() {
        return "ThreadState{id=" + this.a + ", name='" + this.b + "', state=" + this.c + '}';
    }
}
