package defpackage;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class ypb<T> {
    public static final b<Object> e = new a();
    public final T a;
    public final b<T> b;
    public final String c;
    public volatile byte[] d;

    public class a implements b<Object> {
        @Override // ypb.b
        public void update(@kya byte[] bArr, @kya Object obj, @kya MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void update(@kya byte[] bArr, @kya T t, @kya MessageDigest messageDigest);
    }

    private ypb(@kya String str, @l1b T t, @kya b<T> bVar) {
        this.c = zpc.checkNotEmpty(str);
        this.a = t;
        this.b = (b) zpc.checkNotNull(bVar);
    }

    @kya
    public static <T> ypb<T> disk(@kya String str, @kya b<T> bVar) {
        return new ypb<>(str, null, bVar);
    }

    @kya
    private static <T> b<T> emptyUpdater() {
        return (b<T>) e;
    }

    @kya
    private byte[] getKeyBytes() {
        if (this.d == null) {
            this.d = this.c.getBytes(md8.b);
        }
        return this.d;
    }

    @kya
    public static <T> ypb<T> memory(@kya String str) {
        return new ypb<>(str, null, emptyUpdater());
    }

    public boolean equals(Object obj) {
        if (obj instanceof ypb) {
            return this.c.equals(((ypb) obj).c);
        }
        return false;
    }

    @l1b
    public T getDefaultValue() {
        return this.a;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.c + "'}";
    }

    public void update(@kya T t, @kya MessageDigest messageDigest) {
        this.b.update(getKeyBytes(), t, messageDigest);
    }

    @kya
    public static <T> ypb<T> disk(@kya String str, @l1b T t, @kya b<T> bVar) {
        return new ypb<>(str, t, bVar);
    }

    @kya
    public static <T> ypb<T> memory(@kya String str, @kya T t) {
        return new ypb<>(str, t, emptyUpdater());
    }
}
