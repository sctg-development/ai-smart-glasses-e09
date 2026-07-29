package defpackage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.impl.StaticLoggerBinder;

/* JADX INFO: loaded from: classes7.dex */
public final class c69 {
    public static final String a = "http://www.slf4j.org/codes.html";
    public static final String b = "http://www.slf4j.org/codes.html#StaticLoggerBinder";
    public static final String c = "http://www.slf4j.org/codes.html#multiple_bindings";
    public static final String d = "http://www.slf4j.org/codes.html#null_LF";
    public static final String e = "http://www.slf4j.org/codes.html#version_mismatch";
    public static final String f = "http://www.slf4j.org/codes.html#substituteLogger";
    public static final String g = "http://www.slf4j.org/codes.html#loggerNameMismatch";
    public static final String h = "http://www.slf4j.org/codes.html#replay";
    public static final String i = "http://www.slf4j.org/codes.html#unsuccessfulInit";
    public static final String j = "org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit";
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 4;
    public static volatile int p = 0;
    public static final String t = "java.vendor.url";
    public static final hpf q = new hpf();
    public static final tra r = new tra();
    public static final String s = "slf4j.detectLoggerNameMismatch";
    public static boolean u = c9h.safeGetBooleanSystemProperty(s);
    public static final String[] v = {"1.6", "1.7"};
    public static String w = "org/slf4j/impl/StaticLoggerBinder.class";

    private c69() {
    }

    public static void a(Throwable th) {
        p = 2;
        c9h.report("Failed to instantiate SLF4J LoggerFactory", th);
    }

    public static Set<URL> b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = c69.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(w) : classLoader.getResources(w);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e2) {
            c9h.report("Error getting resources from path", e2);
        }
        return linkedHashSet;
    }

    private static final void bind() {
        Set<URL> setB;
        try {
            if (isAndroid()) {
                setB = null;
            } else {
                setB = b();
                reportMultipleBindingAmbiguity(setB);
            }
            StaticLoggerBinder.getSingleton();
            p = 3;
            reportActualBinding(setB);
            fixSubstituteLoggers();
            replayEvents();
            q.clear();
        } catch (Exception e2) {
            a(e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        } catch (NoClassDefFoundError e3) {
            if (!messageContainsOrgSlf4jImplStaticLoggerBinder(e3.getMessage())) {
                a(e3);
                throw e3;
            }
            p = 4;
            c9h.report("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            c9h.report("Defaulting to no-operation (NOP) logger implementation");
            c9h.report("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                p = 2;
                c9h.report("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                c9h.report("Your binding is version 1.5.5 or earlier.");
                c9h.report("Upgrade your binding to version 1.6.x.");
            }
            throw e4;
        }
    }

    public static void c() {
        p = 0;
    }

    private static void emitReplayOrSubstituionWarning(ipf ipfVar, int i2) {
        if (ipfVar.getLogger().isDelegateEventAware()) {
            emitReplayWarning(i2);
        } else {
            if (ipfVar.getLogger().isDelegateNOP()) {
                return;
            }
            emitSubstitutionWarning();
        }
    }

    private static void emitReplayWarning(int i2) {
        c9h.report("A number (" + i2 + ") of logging calls during the initialization phase have been intercepted and are");
        c9h.report("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        c9h.report("See also http://www.slf4j.org/codes.html#replay");
    }

    private static void emitSubstitutionWarning() {
        c9h.report("The following set of substitute loggers may have been accessed");
        c9h.report("during the initialization phase. Logging calls during this");
        c9h.report("phase were not honored. However, subsequent logging calls to these");
        c9h.report("loggers will work as normally expected.");
        c9h.report("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    private static void fixSubstituteLoggers() {
        hpf hpfVar = q;
        synchronized (hpfVar) {
            try {
                hpfVar.postInitialization();
                for (gpf gpfVar : hpfVar.getLoggers()) {
                    gpfVar.setDelegate(getLogger(gpfVar.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ILoggerFactory getILoggerFactory() {
        if (p == 0) {
            synchronized (c69.class) {
                try {
                    if (p == 0) {
                        p = 1;
                        performInitialization();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i2 = p;
        if (i2 == 1) {
            return q;
        }
        if (i2 == 2) {
            throw new IllegalStateException(j);
        }
        if (i2 == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i2 == 4) {
            return r;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static b69 getLogger(String str) {
        return getILoggerFactory().getLogger(str);
    }

    private static boolean isAmbiguousStaticLoggerBinderPathSet(Set<URL> set) {
        return set.size() > 1;
    }

    private static boolean isAndroid() {
        String strSafeGetSystemProperty = c9h.safeGetSystemProperty(t);
        if (strSafeGetSystemProperty == null) {
            return false;
        }
        return strSafeGetSystemProperty.toLowerCase().contains("android");
    }

    private static boolean messageContainsOrgSlf4jImplStaticLoggerBinder(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    private static boolean nonMatchingClasses(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    private static final void performInitialization() {
        bind();
        if (p == 3) {
            versionSanityCheck();
        }
    }

    private static void replayEvents() {
        LinkedBlockingQueue<ipf> eventQueue = q.getEventQueue();
        int size = eventQueue.size();
        ArrayList<ipf> arrayList = new ArrayList(128);
        int i2 = 0;
        while (eventQueue.drainTo(arrayList, 128) != 0) {
            for (ipf ipfVar : arrayList) {
                replaySingleEvent(ipfVar);
                int i3 = i2 + 1;
                if (i2 == 0) {
                    emitReplayOrSubstituionWarning(ipfVar, size);
                }
                i2 = i3;
            }
            arrayList.clear();
        }
    }

    private static void replaySingleEvent(ipf ipfVar) {
        if (ipfVar == null) {
            return;
        }
        gpf logger = ipfVar.getLogger();
        String name = logger.getName();
        if (logger.isDelegateNull()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (logger.isDelegateNOP()) {
            return;
        }
        if (logger.isDelegateEventAware()) {
            logger.log(ipfVar);
        } else {
            c9h.report(name);
        }
    }

    private static void reportActualBinding(Set<URL> set) {
        if (set == null || !isAmbiguousStaticLoggerBinderPathSet(set)) {
            return;
        }
        c9h.report("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    private static void reportMultipleBindingAmbiguity(Set<URL> set) {
        if (isAmbiguousStaticLoggerBinderPathSet(set)) {
            c9h.report("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                c9h.report("Found binding in [" + it.next() + "]");
            }
            c9h.report("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    private static final void versionSanityCheck() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z = false;
            for (String str2 : v) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            c9h.report("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(v).toString());
            c9h.report("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            c9h.report("Unexpected problem occured during version sanity check", th);
        }
    }

    public static b69 getLogger(Class<?> cls) {
        Class<?> callingClass;
        b69 logger = getLogger(cls.getName());
        if (u && (callingClass = c9h.getCallingClass()) != null && nonMatchingClasses(cls, callingClass)) {
            c9h.report(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", logger.getName(), callingClass.getName()));
            c9h.report("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return logger;
    }
}
