package defpackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class gj5 {
    public static final gqf<File> a = new b();

    public class a implements nt8<List<String>> {
        public final List<String> a = dy8.newArrayList();

        @Override // defpackage.nt8
        public boolean processLine(String line) {
            this.a.add(line);
            return true;
        }

        @Override // defpackage.nt8
        public List<String> getResult() {
            return this.a;
        }
    }

    public class b implements gqf<File> {
        @Override // defpackage.gqf
        public Iterable<File> successors(File file) {
            File[] fileArrListFiles;
            return (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) ? qk7.of() : Collections.unmodifiableList(Arrays.asList(fileArrListFiles));
        }
    }

    public static final class c extends pi1 {
        public final File a;
        public final ml7<ej5> b;

        public /* synthetic */ c(File file, ej5[] ej5VarArr, a aVar) {
            this(file, ej5VarArr);
        }

        public String toString() {
            return "Files.asByteSink(" + this.a + ", " + this.b + wja.d;
        }

        private c(File file, ej5... modes) {
            this.a = (File) bqc.checkNotNull(file);
            this.b = ml7.copyOf(modes);
        }

        @Override // defpackage.pi1
        public FileOutputStream openStream() throws IOException {
            return new FileOutputStream(this.a, this.b.contains(ej5.APPEND));
        }
    }

    public static final class d extends qi1 {
        public final File a;

        public /* synthetic */ d(File file, a aVar) {
            this(file);
        }

        @Override // defpackage.qi1
        public byte[] read() throws IOException {
            q32 q32VarCreate = q32.create();
            try {
                FileInputStream fileInputStream = (FileInputStream) q32VarCreate.register(openStream());
                byte[] bArrC = si1.c(fileInputStream, fileInputStream.getChannel().size());
                q32VarCreate.close();
                return bArrC;
            } catch (Throwable th) {
                try {
                    throw q32VarCreate.rethrow(th);
                } catch (Throwable th2) {
                    q32VarCreate.close();
                    throw th2;
                }
            }
        }

        @Override // defpackage.qi1
        public long size() throws IOException {
            if (this.a.isFile()) {
                return this.a.length();
            }
            throw new FileNotFoundException(this.a.toString());
        }

        @Override // defpackage.qi1
        public cqb<Long> sizeIfKnown() {
            return this.a.isFile() ? cqb.of(Long.valueOf(this.a.length())) : cqb.absent();
        }

        public String toString() {
            return "Files.asByteSource(" + this.a + wja.d;
        }

        private d(File file) {
            this.a = (File) bqc.checkNotNull(file);
        }

        @Override // defpackage.qi1
        public FileInputStream openStream() throws IOException {
            return new FileInputStream(this.a);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class e implements rqc<File> {
        public static final e a = new a("IS_DIRECTORY", 0);
        public static final e b = new b("IS_FILE", 1);
        public static final /* synthetic */ e[] c = $values();

        public final enum a extends e {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isDirectory()";
            }

            @Override // defpackage.rqc
            public boolean apply(File file) {
                return file.isDirectory();
            }
        }

        public final enum b extends e {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isFile()";
            }

            @Override // defpackage.rqc
            public boolean apply(File file) {
                return file.isFile();
            }
        }

        private static /* synthetic */ e[] $values() {
            return new e[]{a, b};
        }

        private e(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static e valueOf(String name) {
            return (e) Enum.valueOf(e.class, name);
        }

        public static e[] values() {
            return (e[]) c.clone();
        }

        public /* synthetic */ e(String str, int i, a aVar) {
            this(str, i);
        }
    }

    private gj5() {
    }

    @Deprecated
    @xp7(imports = {"com.google.common.io.FileWriteMode", "com.google.common.io.Files"}, replacement = "Files.asCharSink(to, charset, FileWriteMode.APPEND).write(from)")
    public static void append(CharSequence from, File to, Charset charset) throws IOException {
        asCharSink(to, charset, ej5.APPEND).write(from);
    }

    public static pi1 asByteSink(File file, ej5... modes) {
        return new c(file, modes, null);
    }

    public static qi1 asByteSource(File file) {
        return new d(file, null);
    }

    public static cu1 asCharSink(File file, Charset charset, ej5... modes) {
        return asByteSink(file, modes).asCharSink(charset);
    }

    public static du1 asCharSource(File file, Charset charset) {
        return asByteSource(file).asCharSource(charset);
    }

    public static void copy(File from, OutputStream to) throws IOException {
        asByteSource(from).copyTo(to);
    }

    public static void createParentDirs(File file) throws IOException {
        bqc.checkNotNull(file);
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        throw new IOException("Unable to create parent directories of " + file);
    }

    @sy0
    @Deprecated
    public static File createTempDir() {
        return azf.a.a();
    }

    public static boolean equal(File file1, File file2) throws IOException {
        bqc.checkNotNull(file1);
        bqc.checkNotNull(file2);
        if (file1 == file2 || file1.equals(file2)) {
            return true;
        }
        long length = file1.length();
        long length2 = file2.length();
        if (length == 0 || length2 == 0 || length == length2) {
            return asByteSource(file1).contentEquals(asByteSource(file2));
        }
        return false;
    }

    public static frg<File> fileTraverser() {
        return frg.forTree(a);
    }

    public static String getFileExtension(String fullName) {
        bqc.checkNotNull(fullName);
        String name = new File(fullName).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public static String getNameWithoutExtension(String file) {
        bqc.checkNotNull(file);
        String name = new File(file).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : name.substring(0, iLastIndexOf);
    }

    @Deprecated
    @xp7(imports = {"com.google.common.io.Files"}, replacement = "Files.asByteSource(file).hash(hashFunction)")
    public static b57 hash(File file, d57 hashFunction) throws IOException {
        return asByteSource(file).hash(hashFunction);
    }

    public static rqc<File> isDirectory() {
        return e.a;
    }

    public static rqc<File> isFile() {
        return e.b;
    }

    public static MappedByteBuffer map(File file) throws IOException {
        bqc.checkNotNull(file);
        return map(file, FileChannel.MapMode.READ_ONLY);
    }

    private static MappedByteBuffer mapInternal(File file, FileChannel.MapMode mode, long size) throws IOException {
        bqc.checkNotNull(file);
        bqc.checkNotNull(mode);
        q32 q32VarCreate = q32.create();
        try {
            FileChannel fileChannel = (FileChannel) q32VarCreate.register(((RandomAccessFile) q32VarCreate.register(new RandomAccessFile(file, mode == FileChannel.MapMode.READ_ONLY ? "r" : "rw"))).getChannel());
            if (size == -1) {
                size = fileChannel.size();
            }
            MappedByteBuffer map = fileChannel.map(mode, 0L, size);
            q32VarCreate.close();
            return map;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    public static void move(File from, File to) throws IOException {
        bqc.checkNotNull(from);
        bqc.checkNotNull(to);
        bqc.checkArgument(!from.equals(to), "Source %s and destination %s must be different", from, to);
        if (from.renameTo(to)) {
            return;
        }
        copy(from, to);
        if (from.delete()) {
            return;
        }
        if (to.delete()) {
            throw new IOException("Unable to delete " + from);
        }
        throw new IOException("Unable to delete " + to);
    }

    public static BufferedReader newReader(File file, Charset charset) throws FileNotFoundException {
        bqc.checkNotNull(file);
        bqc.checkNotNull(charset);
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
    }

    public static BufferedWriter newWriter(File file, Charset charset) throws FileNotFoundException {
        bqc.checkNotNull(file);
        bqc.checkNotNull(charset);
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset));
    }

    @vn1
    @qzb
    @Deprecated
    @xp7(imports = {"com.google.common.io.Files"}, replacement = "Files.asByteSource(file).read(processor)")
    public static <T> T readBytes(File file, ni1<T> ni1Var) throws IOException {
        return (T) asByteSource(file).read(ni1Var);
    }

    @Deprecated
    @tv1
    @xp7(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(file, charset).readFirstLine()")
    public static String readFirstLine(File file, Charset charset) throws IOException {
        return asCharSource(file, charset).readFirstLine();
    }

    public static List<String> readLines(File file, Charset charset) throws IOException {
        return (List) asCharSource(file, charset).readLines(new a());
    }

    public static String simplifyPath(String pathname) {
        bqc.checkNotNull(pathname);
        if (pathname.length() == 0) {
            return ".";
        }
        Iterable<String> iterableSplit = dcf.on(tqh.j).omitEmptyStrings().split(pathname);
        ArrayList arrayList = new ArrayList();
        for (String str : iterableSplit) {
            str.hashCode();
            if (!str.equals(".")) {
                if (!str.equals("..")) {
                    arrayList.add(str);
                } else if (arrayList.size() <= 0 || ((String) arrayList.get(arrayList.size() - 1)).equals("..")) {
                    arrayList.add("..");
                } else {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        String strJoin = g78.on(tqh.j).join(arrayList);
        if (pathname.charAt(0) == '/') {
            strJoin = rc4.b + strJoin;
        }
        while (strJoin.startsWith("/../")) {
            strJoin = strJoin.substring(3);
        }
        if (strJoin.equals("/..")) {
            return rc4.b;
        }
        return "".equals(strJoin) ? "." : strJoin;
    }

    public static byte[] toByteArray(File file) throws IOException {
        return asByteSource(file).read();
    }

    @Deprecated
    @xp7(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(file, charset).read()")
    public static String toString(File file, Charset charset) throws IOException {
        return asCharSource(file, charset).read();
    }

    public static void touch(File file) throws IOException {
        bqc.checkNotNull(file);
        if (file.createNewFile() || file.setLastModified(System.currentTimeMillis())) {
            return;
        }
        throw new IOException("Unable to update modification time of " + file);
    }

    public static void write(byte[] from, File to) throws IOException {
        asByteSink(to, new ej5[0]).write(from);
    }

    public static void copy(File from, File to) throws IOException {
        bqc.checkArgument(!from.equals(to), "Source %s and destination %s must be different", from, to);
        asByteSource(from).copyTo(asByteSink(to, new ej5[0]));
    }

    @Deprecated
    @xp7(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSink(to, charset).write(from)")
    public static void write(CharSequence from, File to, Charset charset) throws IOException {
        asCharSink(to, charset, new ej5[0]).write(from);
    }

    public static MappedByteBuffer map(File file, FileChannel.MapMode mode) throws IOException {
        return mapInternal(file, mode, -1L);
    }

    @vn1
    @qzb
    @Deprecated
    @xp7(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(file, charset).readLines(callback)")
    public static <T> T readLines(File file, Charset charset, nt8<T> nt8Var) throws IOException {
        return (T) asCharSource(file, charset).readLines(nt8Var);
    }

    @Deprecated
    @xp7(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(from, charset).copyTo(to)")
    public static void copy(File from, Charset charset, Appendable to) throws IOException {
        asCharSource(from, charset).copyTo(to);
    }

    public static MappedByteBuffer map(File file, FileChannel.MapMode mode, long size) throws IOException {
        bqc.checkArgument(size >= 0, "size (%s) may not be negative", size);
        return mapInternal(file, mode, size);
    }
}
