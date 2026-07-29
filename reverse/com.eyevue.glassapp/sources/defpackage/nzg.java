package defpackage;

import android.net.LocalSocketAddress;
import java.lang.reflect.InvocationTargetException;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes6.dex */
@h55("A stopgap. Not intended to be stabilized")
public final class nzg {

    @i1b
    public static final Class<? extends ie9> a = findOkHttp();

    private nzg() {
    }

    private static Class<? extends ie9> findOkHttp() {
        try {
            return Class.forName("cjb").asSubclass(ie9.class);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static ie9<?> forPath(String str, LocalSocketAddress.Namespace namespace) {
        Class<? extends ie9> cls = a;
        if (cls == null) {
            throw new UnsupportedOperationException("OkHttpChannelBuilder not found on the classpath");
        }
        try {
            ie9<?> ie9VarCast = cls.cast(cls.getMethod("forTarget", String.class, ds1.class).invoke(null, "dns:///localhost", ur7.create()));
            cls.getMethod("socketFactory", SocketFactory.class).invoke(ie9VarCast, new pzg(str, namespace));
            return ie9VarCast;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to create OkHttpChannelBuilder", e);
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException("Failed to create OkHttpChannelBuilder", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("Failed to create OkHttpChannelBuilder", e3);
        }
    }
}
