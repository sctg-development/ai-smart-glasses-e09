package defpackage;

import com.blankj.utilcode.util.f;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public final class vy1 {
    public static final Logger b = Logger.getLogger(vy1.class.getName());
    public static final dcf c = dcf.on(f.z).omitEmptyStrings();
    public static final String d = ".class";
    public final ml7<c> a;

    public static final class a extends c {
        public final String d;

        public a(File file, String resourceName, ClassLoader loader) {
            super(file, resourceName, loader);
            this.d = vy1.b(resourceName);
        }

        public String getName() {
            return this.d;
        }

        public String getPackageName() {
            return tdd.getPackageName(this.d);
        }

        public String getSimpleName() {
            int iLastIndexOf = this.d.lastIndexOf(36);
            if (iLastIndexOf != -1) {
                return ut1.inRange('0', '9').trimLeadingFrom(this.d.substring(iLastIndexOf + 1));
            }
            String packageName = getPackageName();
            return packageName.isEmpty() ? this.d : this.d.substring(packageName.length() + 1);
        }

        public boolean isTopLevel() {
            return this.d.indexOf(36) == -1;
        }

        public Class<?> load() {
            try {
                return this.c.loadClass(this.d);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // vy1.c
        public String toString() {
            return this.d;
        }
    }

    public static final class b {
        public final File a;
        public final ClassLoader b;

        public b(File home, ClassLoader classloader) {
            this.a = (File) bqc.checkNotNull(home);
            this.b = (ClassLoader) bqc.checkNotNull(classloader);
        }

        private void scan(File file, Set<File> scannedUris, ml7.a<c> builder) throws IOException {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        scanDirectory(file, builder);
                    } else {
                        scanJar(file, scannedUris, builder);
                    }
                }
            } catch (SecurityException e) {
                vy1.b.warning("Cannot access " + file + ": " + e);
            }
        }

        private void scanDirectory(File directory, ml7.a<c> builder) throws IOException {
            HashSet hashSet = new HashSet();
            hashSet.add(directory.getCanonicalFile());
            scanDirectory(directory, "", hashSet, builder);
        }

        private void scanJar(File file, Set<File> scannedUris, ml7.a<c> builder) throws IOException {
            try {
                JarFile jarFile = new JarFile(file);
                try {
                    i3h<File> it = vy1.e(file, jarFile.getManifest()).iterator();
                    while (it.hasNext()) {
                        File next = it.next();
                        if (scannedUris.add(next.getCanonicalFile())) {
                            scan(next, scannedUris, builder);
                        }
                    }
                    scanJarFile(jarFile, builder);
                } finally {
                    try {
                        jarFile.close();
                    } catch (IOException unused) {
                    }
                }
            } catch (IOException unused2) {
            }
        }

        private void scanJarFile(JarFile file, ml7.a<c> builder) {
            Enumeration<JarEntry> enumerationEntries = file.entries();
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                if (!jarEntryNextElement.isDirectory() && !jarEntryNextElement.getName().equals("META-INF/MANIFEST.MF")) {
                    builder.add(c.b(new File(file.getName()), jarEntryNextElement.getName(), this.b));
                }
            }
        }

        public boolean equals(@tv1 Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && this.b.equals(bVar.b);
        }

        public final File file() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public ml7<c> scanResources() throws IOException {
            return scanResources(new HashSet());
        }

        public String toString() {
            return this.a.toString();
        }

        public ml7<c> scanResources(Set<File> scannedFiles) throws IOException {
            ml7.a<c> aVarBuilder = ml7.builder();
            scannedFiles.add(this.a);
            scan(this.a, scannedFiles, aVarBuilder);
            return aVarBuilder.build();
        }

        private void scanDirectory(File directory, String packagePrefix, Set<File> currentPath, ml7.a<c> builder) throws IOException {
            File[] fileArrListFiles = directory.listFiles();
            if (fileArrListFiles == null) {
                vy1.b.warning("Cannot read directory " + directory);
                return;
            }
            for (File file : fileArrListFiles) {
                String name = file.getName();
                if (file.isDirectory()) {
                    File canonicalFile = file.getCanonicalFile();
                    if (currentPath.add(canonicalFile)) {
                        scanDirectory(canonicalFile, packagePrefix + name + rc4.b, currentPath, builder);
                        currentPath.remove(canonicalFile);
                    }
                } else {
                    String str = packagePrefix + name;
                    if (!str.equals("META-INF/MANIFEST.MF")) {
                        builder.add(c.b(file, str, this.b));
                    }
                }
            }
        }
    }

    public static class c {
        public final File a;
        public final String b;
        public final ClassLoader c;

        public c(File file, String resourceName, ClassLoader loader) {
            this.a = (File) bqc.checkNotNull(file);
            this.b = (String) bqc.checkNotNull(resourceName);
            this.c = (ClassLoader) bqc.checkNotNull(loader);
        }

        public static c b(File file, String resourceName, ClassLoader loader) {
            return resourceName.endsWith(vy1.d) ? new a(file, resourceName, loader) : new c(file, resourceName, loader);
        }

        public final File a() {
            return this.a;
        }

        public final qi1 asByteSource() {
            return uod.asByteSource(url());
        }

        public final du1 asCharSource(Charset charset) {
            return uod.asCharSource(url(), charset);
        }

        public boolean equals(@tv1 Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.b.equals(cVar.b) && this.c == cVar.c;
        }

        public final String getResourceName() {
            return this.b;
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        public String toString() {
            return this.b;
        }

        public final URL url() {
            URL resource = this.c.getResource(this.b);
            if (resource != null) {
                return resource;
            }
            throw new NoSuchElementException(this.b);
        }
    }

    private vy1(ml7<c> resources) {
        this.a = resources;
    }

    @nkh
    public static String b(String filename) {
        return filename.substring(0, filename.length() - 6).replace(tqh.j, jo7.c);
    }

    @nkh
    public static uk7<File, ClassLoader> c(ClassLoader classloader) {
        LinkedHashMap linkedHashMapNewLinkedHashMap = lg9.newLinkedHashMap();
        ClassLoader parent = classloader.getParent();
        if (parent != null) {
            linkedHashMapNewLinkedHashMap.putAll(c(parent));
        }
        i3h<URL> it = getClassLoaderUrls(classloader).iterator();
        while (it.hasNext()) {
            URL next = it.next();
            if (next.getProtocol().equals("file")) {
                File fileH = h(next);
                if (!linkedHashMapNewLinkedHashMap.containsKey(fileH)) {
                    linkedHashMapNewLinkedHashMap.put(fileH, classloader);
                }
            }
        }
        return uk7.copyOf((Map) linkedHashMapNewLinkedHashMap);
    }

    @nkh
    public static URL d(File jarFile, String path) throws MalformedURLException {
        return new URL(jarFile.toURI().toURL(), path);
    }

    @nkh
    public static ml7<File> e(File jarFile, @tv1 Manifest manifest) {
        if (manifest == null) {
            return ml7.of();
        }
        ml7.a aVarBuilder = ml7.builder();
        String value = manifest.getMainAttributes().getValue(Attributes.Name.CLASS_PATH.toString());
        if (value != null) {
            for (String str : c.split(value)) {
                try {
                    URL urlD = d(jarFile, str);
                    if (urlD.getProtocol().equals("file")) {
                        aVarBuilder.add(h(urlD));
                    }
                } catch (MalformedURLException unused) {
                    b.warning("Invalid Class-Path entry: " + str);
                }
            }
        }
        return aVarBuilder.build();
    }

    public static ml7<b> f(ClassLoader classloader) {
        ml7.a aVarBuilder = ml7.builder();
        i3h<Map.Entry<File, ClassLoader>> it = c(classloader).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<File, ClassLoader> next = it.next();
            aVarBuilder.add(new b(next.getKey(), next.getValue()));
        }
        return aVarBuilder.build();
    }

    public static vy1 from(ClassLoader classloader) throws IOException {
        ml7<b> ml7VarF = f(classloader);
        HashSet hashSet = new HashSet();
        i3h<b> it = ml7VarF.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().file());
        }
        ml7.a aVarBuilder = ml7.builder();
        i3h<b> it2 = ml7VarF.iterator();
        while (it2.hasNext()) {
            aVarBuilder.addAll((Iterable) it2.next().scanResources(hashSet));
        }
        return new vy1(aVarBuilder.build());
    }

    @nkh
    public static qk7<URL> g() {
        qk7.a aVarBuilder = qk7.builder();
        for (String str : dcf.on(eef.PATH_SEPARATOR.value()).split(eef.JAVA_CLASS_PATH.value())) {
            try {
                try {
                    aVarBuilder.add(new File(str).toURI().toURL());
                } catch (SecurityException unused) {
                    aVarBuilder.add(new URL("file", (String) null, new File(str).getAbsolutePath()));
                }
            } catch (MalformedURLException e) {
                b.log(Level.WARNING, "malformed classpath entry: " + str, (Throwable) e);
            }
        }
        return aVarBuilder.build();
    }

    private static qk7<URL> getClassLoaderUrls(ClassLoader classloader) {
        if (classloader instanceof URLClassLoader) {
            return qk7.copyOf(((URLClassLoader) classloader).getURLs());
        }
        return classloader.equals(ClassLoader.getSystemClassLoader()) ? g() : qk7.of();
    }

    @nkh
    public static File h(URL url) {
        bqc.checkArgument(url.getProtocol().equals("file"));
        try {
            return new File(url.toURI());
        } catch (URISyntaxException unused) {
            return new File(url.getPath());
        }
    }

    public ml7<a> getAllClasses() {
        return oa6.from(this.a).filter(a.class).toSet();
    }

    public ml7<c> getResources() {
        return this.a;
    }

    public ml7<a> getTopLevelClasses() {
        return oa6.from(this.a).filter(a.class).filter(new rqc() { // from class: uy1
            @Override // defpackage.rqc
            public final boolean apply(Object obj) {
                return ((vy1.a) obj).isTopLevel();
            }
        }).toSet();
    }

    public ml7<a> getTopLevelClassesRecursive(String packageName) {
        bqc.checkNotNull(packageName);
        String str = packageName + jo7.c;
        ml7.a aVarBuilder = ml7.builder();
        i3h<a> it = getTopLevelClasses().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.getName().startsWith(str)) {
                aVarBuilder.add(next);
            }
        }
        return aVarBuilder.build();
    }

    public ml7<a> getTopLevelClasses(String packageName) {
        bqc.checkNotNull(packageName);
        ml7.a aVarBuilder = ml7.builder();
        i3h<a> it = getTopLevelClasses().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.getPackageName().equals(packageName)) {
                aVarBuilder.add(next);
            }
        }
        return aVarBuilder.build();
    }
}
