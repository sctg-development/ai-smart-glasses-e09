package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class qxc<T> {
    public final String a;

    public qxc(@kya String str) {
        this.a = str;
    }

    @kya
    public static <T> qxc<T> of(@kya Class<T> cls, @kya String str) {
        return new qxc<>(str);
    }

    public void clear(@kya jjd jjdVar) {
        jjdVar.clear(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qxc) obj).a);
    }

    @l1b
    public T get(@kya jjd jjdVar) {
        return (T) jjdVar.get(this);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @kya
    public String name() {
        return this.a;
    }

    @kya
    public T require(@kya jjd jjdVar) {
        T t = get(jjdVar);
        if (t != null) {
            return t;
        }
        throw new NullPointerException(this.a);
    }

    public void set(@kya jjd jjdVar, @l1b T t) {
        jjdVar.set(this, t);
    }

    public String toString() {
        return "Prop{name='" + this.a + "'}";
    }

    @kya
    public static <T> qxc<T> of(@kya String str) {
        return new qxc<>(str);
    }

    @kya
    public T get(@kya jjd jjdVar, @kya T t) {
        return (T) jjdVar.get(this, t);
    }
}
