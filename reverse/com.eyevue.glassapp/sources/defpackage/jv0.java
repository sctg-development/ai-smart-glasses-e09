package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jv0 implements iie {
    public static final ThreadLocal<z48> a = new ThreadLocal<>();
    public static final ThreadLocal<Character> b = new ThreadLocal<>();
    public static final Character c = Character.valueOf(g2.g);

    public final char a(z48 z48Var, Object obj, char c2) {
        ThreadLocal<z48> threadLocal = a;
        threadLocal.set(z48Var);
        ThreadLocal<Character> threadLocal2 = b;
        threadLocal2.set(Character.valueOf(c2));
        writeBefore(obj);
        threadLocal.set(null);
        return threadLocal2.get().charValue();
    }

    public final void b(String str, Object obj) {
        z48 z48Var = a.get();
        ThreadLocal<Character> threadLocal = b;
        char cCharValue = threadLocal.get().charValue();
        z48Var.a(cCharValue, str, obj);
        if (cCharValue != ',') {
            threadLocal.set(c);
        }
    }

    public abstract void writeBefore(Object obj);
}
