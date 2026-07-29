package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nFastServiceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastServiceLoader.kt\nkotlinx/coroutines/internal/FastServiceLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,169:1\n85#1,5:170\n85#1,5:175\n139#1,13:191\n1#2:180\n1368#3:181\n1454#3,5:182\n1557#3:187\n1628#3,3:188\n1069#4,2:204\n*S KotlinDebug\n*F\n+ 1 FastServiceLoader.kt\nkotlinx/coroutines/internal/FastServiceLoader\n*L\n62#1:170,5\n69#1:175,5\n125#1:191,13\n107#1:181\n107#1:182,5\n109#1:187\n109#1:188,3\n161#1:204,2\n*E\n"})
public final class re5 {

    @dza
    public static final re5 a = new re5();

    @dza
    public static final String b = "META-INF/services/";

    private re5() {
    }

    private final xd9 createInstanceOf(Class<xd9> cls, String str) {
        try {
            return cls.cast(Class.forName(str, true, cls.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private final <S> S getProviderInstance(String str, ClassLoader classLoader, Class<S> cls) throws ClassNotFoundException {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(null).newInstance(null));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    private final <S> List<S> load(Class<S> cls, ClassLoader classLoader) {
        try {
            return loadProviders$kotlinx_coroutines_core(cls, classLoader);
        } catch (Throwable unused) {
            return d92.toList(ServiceLoader.load(cls, classLoader));
        }
    }

    private final List<String> parse(URL url) throws IllegalAccessException, IOException, InvocationTargetException {
        String string = url.toString();
        if (!ulf.startsWith$default(string, ArchiveStreamFactory.JAR, false, 2, null)) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List<String> file = a.parseFile(bufferedReader);
                g32.closeFinally(bufferedReader, null);
                return file;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
        String strSubstringBefore$default = zlf.substringBefore$default(zlf.substringAfter$default(string, "jar:file:", (String) null, 2, (Object) null), '!', (String) null, 2, (Object) null);
        String strSubstringAfter$default = zlf.substringAfter$default(string, "!/", (String) null, 2, (Object) null);
        JarFile jarFile = new JarFile(strSubstringBefore$default, false);
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strSubstringAfter$default)), "UTF-8"));
            try {
                List<String> file2 = a.parseFile(bufferedReader2);
                g32.closeFinally(bufferedReader2, null);
                jarFile.close();
                return file2;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    g32.closeFinally(bufferedReader2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                try {
                    jarFile.close();
                    throw th6;
                } catch (Throwable th7) {
                    rz4.addSuppressed(th5, th7);
                    throw th5;
                }
            }
        }
    }

    private final List<String> parseFile(BufferedReader bufferedReader) throws IOException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return d92.toList(linkedHashSet);
            }
            String string = zlf.trim((CharSequence) zlf.substringBefore$default(line, "#", (String) null, 2, (Object) null)).toString();
            for (int i = 0; i < string.length(); i++) {
                char cCharAt = string.charAt(i);
                if (cCharAt != '.' && !Character.isJavaIdentifierPart(cCharAt)) {
                    throw new IllegalArgumentException(("Illegal service provider class name: " + string).toString());
                }
            }
            if (string.length() > 0) {
                linkedHashSet.add(string);
            }
        }
    }

    private final <R> R use(JarFile jarFile, gm6<? super JarFile, ? extends R> gm6Var) throws IllegalAccessException, IOException, InvocationTargetException {
        try {
            R rInvoke = gm6Var.invoke(jarFile);
            wp7.finallyStart(1);
            jarFile.close();
            wp7.finallyEnd(1);
            return rInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                try {
                    jarFile.close();
                    wp7.finallyEnd(1);
                    throw th2;
                } catch (Throwable th3) {
                    rz4.addSuppressed(th, th3);
                    throw th;
                }
            }
        }
    }

    @dza
    public final List<xd9> loadMainDispatcherFactory$kotlinx_coroutines_core() {
        xd9 xd9Var;
        if (!se5.getANDROID_DETECTED()) {
            return load(xd9.class, xd9.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            xd9 xd9Var2 = null;
            try {
                xd9Var = (xd9) xd9.class.cast(Class.forName("as", true, xd9.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
            } catch (ClassNotFoundException unused) {
                xd9Var = null;
            }
            if (xd9Var == null) {
                return load(xd9.class, xd9.class.getClassLoader());
            }
            arrayList.add(xd9Var);
            try {
                xd9Var2 = (xd9) xd9.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, xd9.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
            } catch (ClassNotFoundException unused2) {
            }
            if (xd9Var2 == null) {
                return arrayList;
            }
            arrayList.add(xd9Var2);
            return arrayList;
        } catch (Throwable unused3) {
            return load(xd9.class, xd9.class.getClassLoader());
        }
    }

    @dza
    public final <S> List<S> loadProviders$kotlinx_coroutines_core(@dza Class<S> cls, @dza ClassLoader classLoader) {
        ArrayList list = Collections.list(classLoader.getResources(b + cls.getName()));
        t08.checkNotNullExpressionValue(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y82.addAll(arrayList, a.parse((URL) it.next()));
        }
        Set set = d92.toSet(arrayList);
        if (set.isEmpty()) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader");
        }
        Set set2 = set;
        ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(set2, 10));
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(a.getProviderInstance((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }
}
