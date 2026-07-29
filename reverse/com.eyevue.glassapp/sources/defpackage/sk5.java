package defpackage;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public class sk5 implements Closeable {
    public static final String e = "com.google.common.base.internal.Finalizer";
    public final ReferenceQueue<Object> a;
    public final PhantomReference<Object> b;
    public final boolean c;
    public static final Logger d = Logger.getLogger(sk5.class.getName());
    public static final Method f = c(loadFinalizer(new d(), new a(), new b()));

    public static class a implements c {
        public static final String a = "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.";

        public URL a() throws IOException {
            String str = sk5.e.replace(jo7.c, tqh.j) + vy1.d;
            URL resource = getClass().getClassLoader().getResource(str);
            if (resource == null) {
                throw new FileNotFoundException(str);
            }
            String string = resource.toString();
            if (string.endsWith(str)) {
                return new URL(resource, string.substring(0, string.length() - str.length()));
            }
            throw new IOException("Unsupported path style: " + string);
        }

        public URLClassLoader b(URL base) {
            return new URLClassLoader(new URL[]{base}, null);
        }

        @Override // sk5.c
        @tv1
        public Class<?> loadFinalizer() {
            try {
                return b(a()).loadClass(sk5.e);
            } catch (Exception e) {
                sk5.d.log(Level.WARNING, a, (Throwable) e);
                return null;
            }
        }
    }

    public static class b implements c {
        @Override // sk5.c
        public Class<?> loadFinalizer() {
            try {
                return Class.forName("vk5");
            } catch (ClassNotFoundException e) {
                throw new AssertionError(e);
            }
        }
    }

    public interface c {
        @tv1
        Class<?> loadFinalizer();
    }

    public static class d implements c {

        @nkh
        public static boolean a;

        @Override // sk5.c
        @tv1
        public Class<?> loadFinalizer() {
            if (a) {
                return null;
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (systemClassLoader != null) {
                    try {
                        return systemClassLoader.loadClass(sk5.e);
                    } catch (ClassNotFoundException unused) {
                    }
                }
                return null;
            } catch (SecurityException unused2) {
                sk5.d.info("Not allowed to access system class loader.");
                return null;
            }
        }
    }

    public sk5() {
        boolean z;
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.a = referenceQueue;
        PhantomReference<Object> phantomReference = new PhantomReference<>(this, referenceQueue);
        this.b = phantomReference;
        try {
            f.invoke(null, rk5.class, referenceQueue, phantomReference);
            z = true;
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        } catch (Throwable th) {
            d.log(Level.INFO, "Failed to start reference finalizer thread. Reference cleanup will only occur when new references are created.", th);
            z = false;
        }
        this.c = z;
    }

    public static Method c(Class<?> finalizer) {
        try {
            return finalizer.getMethod("startFinalizer", Class.class, ReferenceQueue.class, PhantomReference.class);
        } catch (NoSuchMethodException e2) {
            throw new AssertionError(e2);
        }
    }

    private static Class<?> loadFinalizer(c... loaders) {
        for (c cVar : loaders) {
            Class<?> clsLoadFinalizer = cVar.loadFinalizer();
            if (clsLoadFinalizer != null) {
                return clsLoadFinalizer;
            }
        }
        throw new AssertionError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        if (this.c) {
            return;
        }
        while (true) {
            Reference<? extends Object> referencePoll = this.a.poll();
            if (referencePoll == 0) {
                return;
            }
            referencePoll.clear();
            try {
                ((rk5) referencePoll).finalizeReferent();
            } catch (Throwable th) {
                d.log(Level.SEVERE, "Error cleaning up after reference.", th);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.enqueue();
        b();
    }
}
