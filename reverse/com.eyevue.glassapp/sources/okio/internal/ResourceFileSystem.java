package okio.internal;

import defpackage.d92;
import defpackage.dza;
import defpackage.k1b;
import defpackage.kk8;
import defpackage.mm8;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.rc4;
import defpackage.rtg;
import defpackage.t08;
import defpackage.tqh;
import defpackage.u82;
import defpackage.ulf;
import defpackage.vy1;
import defpackage.y82;
import defpackage.zlf;
import defpackage.zvb;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Path;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n766#2:213\n857#2,2:214\n1549#2:216\n1620#2,3:217\n766#2:220\n857#2,2:221\n1549#2:223\n1620#2,3:224\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n*L\n72#1:213\n72#1:214,2\n73#1:216\n73#1:217,3\n88#1:220\n88#1:221,2\n89#1:223\n89#1:224,3\n*E\n"})
public final class ResourceFileSystem extends FileSystem {

    @dza
    private static final Companion Companion = new Companion(null);

    @dza
    @Deprecated
    private static final Path ROOT = Path.Companion.get$default(Path.Companion, rc4.b, false, 1, (Object) null);

    @dza
    private final kk8 roots$delegate;

    @p9f({"SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1603#2,9:213\n1855#2:222\n1856#2:224\n1612#2:225\n1603#2,9:226\n1855#2:235\n1856#2:237\n1612#2:238\n1#3:223\n1#3:236\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem$Companion\n*L\n183#1:213,9\n183#1:222\n183#1:224\n183#1:225\n184#1:226,9\n184#1:235\n184#1:237\n184#1:238\n183#1:223\n184#1:236\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean keepPath(Path path) {
            return !ulf.endsWith(path.name(), vy1.d, true);
        }

        @dza
        public final Path getROOT() {
            return ResourceFileSystem.ROOT;
        }

        @dza
        public final Path removeBase(@dza Path path, @dza Path path2) {
            t08.checkNotNullParameter(path, "<this>");
            t08.checkNotNullParameter(path2, "base");
            return getROOT().resolve(ulf.replace$default(zlf.removePrefix(path.toString(), (CharSequence) path2.toString()), '\\', tqh.j, false, 4, (Object) null));
        }

        @dza
        public final List<zvb<FileSystem, Path>> toClasspathRoots(@dza ClassLoader classLoader) throws IOException {
            t08.checkNotNullParameter(classLoader, "<this>");
            Enumeration<URL> resources = classLoader.getResources("");
            t08.checkNotNullExpressionValue(resources, "getResources(\"\")");
            ArrayList<URL> list = Collections.list(resources);
            t08.checkNotNullExpressionValue(list, "list(this)");
            ArrayList arrayList = new ArrayList();
            for (URL url : list) {
                Companion companion = ResourceFileSystem.Companion;
                t08.checkNotNullExpressionValue(url, "it");
                zvb<FileSystem, Path> fileRoot = companion.toFileRoot(url);
                if (fileRoot != null) {
                    arrayList.add(fileRoot);
                }
            }
            Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
            t08.checkNotNullExpressionValue(resources2, "getResources(\"META-INF/MANIFEST.MF\")");
            ArrayList<URL> list2 = Collections.list(resources2);
            t08.checkNotNullExpressionValue(list2, "list(this)");
            ArrayList arrayList2 = new ArrayList();
            for (URL url2 : list2) {
                Companion companion2 = ResourceFileSystem.Companion;
                t08.checkNotNullExpressionValue(url2, "it");
                zvb<FileSystem, Path> jarRoot = companion2.toJarRoot(url2);
                if (jarRoot != null) {
                    arrayList2.add(jarRoot);
                }
            }
            return d92.plus((Collection) arrayList, (Iterable) arrayList2);
        }

        @k1b
        public final zvb<FileSystem, Path> toFileRoot(@dza URL url) {
            t08.checkNotNullParameter(url, "<this>");
            if (t08.areEqual(url.getProtocol(), "file")) {
                return rtg.to(FileSystem.SYSTEM, Path.Companion.get$default(Path.Companion, new File(url.toURI()), false, 1, (Object) null));
            }
            return null;
        }

        @k1b
        public final zvb<FileSystem, Path> toJarRoot(@dza URL url) {
            int iLastIndexOf$default;
            t08.checkNotNullParameter(url, "<this>");
            String string = url.toString();
            t08.checkNotNullExpressionValue(string, "toString()");
            if (!ulf.startsWith$default(string, "jar:file:", false, 2, null) || (iLastIndexOf$default = zlf.lastIndexOf$default((CharSequence) string, "!", 0, false, 6, (Object) null)) == -1) {
                return null;
            }
            Path.Companion companion = Path.Companion;
            String strSubstring = string.substring(4, iLastIndexOf$default);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return rtg.to(ZipFilesKt.openZip(Path.Companion.get$default(companion, new File(URI.create(strSubstring)), false, 1, (Object) null), FileSystem.SYSTEM, ResourceFileSystem$Companion$toJarRoot$zip$1.INSTANCE), getROOT());
        }

        private Companion() {
        }
    }

    public ResourceFileSystem(@dza ClassLoader classLoader, boolean z) {
        t08.checkNotNullParameter(classLoader, "classLoader");
        this.roots$delegate = mm8.lazy(new ResourceFileSystem$roots$2(classLoader));
        if (z) {
            getRoots().size();
        }
    }

    private final Path canonicalizeInternal(Path path) {
        return ROOT.resolve(path, true);
    }

    private final List<zvb<FileSystem, Path>> getRoots() {
        return (List) this.roots$delegate.getValue();
    }

    private final String toRelativePath(Path path) {
        return canonicalizeInternal(path).relativeTo(ROOT).toString();
    }

    @Override // okio.FileSystem
    @dza
    public Sink appendingSink(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(@dza Path path, @dza Path path2) throws IOException {
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    @dza
    public Path canonicalize(@dza Path path) {
        t08.checkNotNullParameter(path, "path");
        return canonicalizeInternal(path);
    }

    @Override // okio.FileSystem
    public void createDirectory(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(@dza Path path, @dza Path path2) throws IOException {
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void delete(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    @dza
    public List<Path> list(@dza Path path) throws FileNotFoundException {
        t08.checkNotNullParameter(path, "dir");
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (zvb<FileSystem, Path> zvbVar : getRoots()) {
            FileSystem fileSystemComponent1 = zvbVar.component1();
            Path pathComponent2 = zvbVar.component2();
            try {
                List<Path> list = fileSystemComponent1.list(pathComponent2.resolve(relativePath));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Companion.keepPath((Path) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Companion.removeBase((Path) it.next(), pathComponent2));
                }
                y82.addAll(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return d92.toList(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + path);
    }

    @Override // okio.FileSystem
    @k1b
    public List<Path> listOrNull(@dza Path path) {
        t08.checkNotNullParameter(path, "dir");
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<zvb<FileSystem, Path>> it = getRoots().iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            zvb<FileSystem, Path> next = it.next();
            FileSystem fileSystemComponent1 = next.component1();
            Path pathComponent2 = next.component2();
            List<Path> listListOrNull = fileSystemComponent1.listOrNull(pathComponent2.resolve(relativePath));
            if (listListOrNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOrNull) {
                    if (Companion.keepPath((Path) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(u82.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Companion.removeBase((Path) it2.next(), pathComponent2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                y82.addAll(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return d92.toList(linkedHashSet);
        }
        return null;
    }

    @Override // okio.FileSystem
    @k1b
    public FileMetadata metadataOrNull(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "path");
        if (!Companion.keepPath(path)) {
            return null;
        }
        String relativePath = toRelativePath(path);
        for (zvb<FileSystem, Path> zvbVar : getRoots()) {
            FileMetadata fileMetadataMetadataOrNull = zvbVar.component1().metadataOrNull(zvbVar.component2().resolve(relativePath));
            if (fileMetadataMetadataOrNull != null) {
                return fileMetadataMetadataOrNull;
            }
        }
        return null;
    }

    @Override // okio.FileSystem
    @dza
    public FileHandle openReadOnly(@dza Path path) throws FileNotFoundException {
        t08.checkNotNullParameter(path, "file");
        if (!Companion.keepPath(path)) {
            throw new FileNotFoundException("file not found: " + path);
        }
        String relativePath = toRelativePath(path);
        for (zvb<FileSystem, Path> zvbVar : getRoots()) {
            try {
                return zvbVar.component1().openReadOnly(zvbVar.component2().resolve(relativePath));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + path);
    }

    @Override // okio.FileSystem
    @dza
    public FileHandle openReadWrite(@dza Path path, boolean z, boolean z2) throws IOException {
        t08.checkNotNullParameter(path, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.FileSystem
    @dza
    public Sink sink(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    @dza
    public Source source(@dza Path path) throws FileNotFoundException {
        t08.checkNotNullParameter(path, "file");
        if (!Companion.keepPath(path)) {
            throw new FileNotFoundException("file not found: " + path);
        }
        String relativePath = toRelativePath(path);
        for (zvb<FileSystem, Path> zvbVar : getRoots()) {
            try {
                return zvbVar.component1().source(zvbVar.component2().resolve(relativePath));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + path);
    }
}
