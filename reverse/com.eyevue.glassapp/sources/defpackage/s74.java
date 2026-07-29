package defpackage;

import android.os.StrictMode;
import com.blankj.utilcode.util.f;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class s74 implements Closeable {
    public static final String X = "journal";
    public static final String Y = "journal.tmp";
    public static final String Z = "journal.bkp";
    public static final String g1 = "libcore.io.DiskLruCache";
    public static final String h1 = "1";
    public static final long i1 = -1;
    public static final String j1 = "CLEAN";
    public static final String k1 = "DIRTY";
    public static final String l1 = "REMOVE";
    public static final String m1 = "READ";
    public Writer F;
    public int L;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public long f;
    public final int m;
    public long C = 0;
    public final LinkedHashMap<String, d> H = new LinkedHashMap<>(0, 0.75f, true);
    public long M = 0;
    public final ThreadPoolExecutor N = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    public final Callable<Void> Q = new a();

    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (s74.this) {
                try {
                    if (s74.this.F == null) {
                        return null;
                    }
                    s74.this.trimToSize();
                    if (s74.this.journalRebuildRequired()) {
                        s74.this.rebuildJournal();
                        s74.this.L = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public final class c {
        public final d a;
        public final boolean[] b;
        public boolean c;

        public /* synthetic */ c(s74 s74Var, d dVar, a aVar) {
            this(dVar);
        }

        private InputStream newInputStream(int i) throws IOException {
            synchronized (s74.this) {
                if (this.a.f != this) {
                    throw new IllegalStateException();
                }
                if (!this.a.e) {
                    return null;
                }
                try {
                    return new FileInputStream(this.a.getCleanFile(i));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        public void abort() throws IOException {
            s74.this.completeEdit(this, false);
        }

        public void abortUnlessCommitted() {
            if (this.c) {
                return;
            }
            try {
                abort();
            } catch (IOException unused) {
            }
        }

        public void commit() throws IOException {
            s74.this.completeEdit(this, true);
            this.c = true;
        }

        public File getFile(int i) throws IOException {
            File dirtyFile;
            synchronized (s74.this) {
                try {
                    if (this.a.f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.a.e) {
                        this.b[i] = true;
                    }
                    dirtyFile = this.a.getDirtyFile(i);
                    s74.this.a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dirtyFile;
        }

        public String getString(int i) throws IOException {
            InputStream inputStreamNewInputStream = newInputStream(i);
            if (inputStreamNewInputStream != null) {
                return s74.inputStreamToString(inputStreamNewInputStream);
            }
            return null;
        }

        public void set(int i, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(getFile(i)), y8h.b);
                try {
                    outputStreamWriter2.write(str);
                    y8h.a(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    y8h.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private c(d dVar) {
            this.a = dVar;
            this.b = dVar.e ? null : new boolean[s74.this.m];
        }
    }

    public final class d {
        public final String a;
        public final long[] b;
        public File[] c;
        public File[] d;
        public boolean e;
        public c f;
        public long g;

        public /* synthetic */ d(s74 s74Var, String str, a aVar) {
            this(str);
        }

        private IOException invalidLengths(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLengths(String[] strArr) throws IOException {
            if (strArr.length != s74.this.m) {
                throw invalidLengths(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw invalidLengths(strArr);
                }
            }
        }

        public File getCleanFile(int i) {
            return this.c[i];
        }

        public File getDirtyFile(int i) {
            return this.d[i];
        }

        public String getLengths() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        private d(String str) {
            this.a = str;
            this.b = new long[s74.this.m];
            this.c = new File[s74.this.m];
            this.d = new File[s74.this.m];
            StringBuilder sb = new StringBuilder(str);
            sb.append(jo7.c);
            int length = sb.length();
            for (int i = 0; i < s74.this.m; i++) {
                sb.append(i);
                this.c[i] = new File(s74.this.a, sb.toString());
                sb.append(".tmp");
                this.d[i] = new File(s74.this.a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    public final class e {
        public final String a;
        public final long b;
        public final long[] c;
        public final File[] d;

        public /* synthetic */ e(s74 s74Var, String str, long j, File[] fileArr, long[] jArr, a aVar) {
            this(str, j, fileArr, jArr);
        }

        public c edit() throws IOException {
            return s74.this.edit(this.a, this.b);
        }

        public File getFile(int i) {
            return this.d[i];
        }

        public long getLength(int i) {
            return this.c[i];
        }

        public String getString(int i) throws IOException {
            return s74.inputStreamToString(new FileInputStream(this.d[i]));
        }

        private e(String str, long j, File[] fileArr, long[] jArr) {
            this.a = str;
            this.b = j;
            this.d = fileArr;
            this.c = jArr;
        }
    }

    private s74(File file, int i, int i2, long j) {
        this.a = file;
        this.e = i;
        this.b = new File(file, X);
        this.c = new File(file, Y);
        this.d = new File(file, Z);
        this.m = i2;
        this.f = j;
    }

    private void checkNotClosed() {
        if (this.F == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @pxf(26)
    private static void closeWriter(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void completeEdit(c cVar, boolean z) throws IOException {
        d dVar = cVar.a;
        if (dVar.f != cVar) {
            throw new IllegalStateException();
        }
        if (z && !dVar.e) {
            for (int i = 0; i < this.m; i++) {
                if (!cVar.b[i]) {
                    cVar.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!dVar.getDirtyFile(i).exists()) {
                    cVar.abort();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.m; i2++) {
            File dirtyFile = dVar.getDirtyFile(i2);
            if (!z) {
                deleteIfExists(dirtyFile);
            } else if (dirtyFile.exists()) {
                File cleanFile = dVar.getCleanFile(i2);
                dirtyFile.renameTo(cleanFile);
                long j = dVar.b[i2];
                long length = cleanFile.length();
                dVar.b[i2] = length;
                this.C = (this.C - j) + length;
            }
        }
        this.L++;
        dVar.f = null;
        if (dVar.e || z) {
            dVar.e = true;
            this.F.append((CharSequence) j1);
            this.F.append(' ');
            this.F.append((CharSequence) dVar.a);
            this.F.append((CharSequence) dVar.getLengths());
            this.F.append('\n');
            if (z) {
                long j2 = this.M;
                this.M = 1 + j2;
                dVar.g = j2;
            }
        } else {
            this.H.remove(dVar.a);
            this.F.append((CharSequence) l1);
            this.F.append(' ');
            this.F.append((CharSequence) dVar.a);
            this.F.append('\n');
        }
        flushWriter(this.F);
        if (this.C > this.f || journalRebuildRequired()) {
            this.N.submit(this.Q);
        }
    }

    private static void deleteIfExists(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @pxf(26)
    private static void flushWriter(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String inputStreamToString(InputStream inputStream) throws IOException {
        return y8h.c(new InputStreamReader(inputStream, y8h.b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean journalRebuildRequired() {
        int i = this.L;
        return i >= 2000 && i >= this.H.size();
    }

    public static s74 open(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, Z);
        if (file2.exists()) {
            File file3 = new File(file, X);
            if (file3.exists()) {
                file2.delete();
            } else {
                renameTo(file2, file3, false);
            }
        }
        s74 s74Var = new s74(file, i, i2, j);
        if (s74Var.b.exists()) {
            try {
                s74Var.readJournal();
                s74Var.processJournal();
                return s74Var;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                s74Var.delete();
            }
        }
        file.mkdirs();
        s74 s74Var2 = new s74(file, i, i2, j);
        s74Var2.rebuildJournal();
        return s74Var2;
    }

    private void processJournal() throws IOException {
        deleteIfExists(this.c);
        Iterator<d> it = this.H.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.m) {
                    this.C += next.b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.m) {
                    deleteIfExists(next.getCleanFile(i));
                    deleteIfExists(next.getDirtyFile(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void readJournal() throws IOException {
        rjf rjfVar = new rjf(new FileInputStream(this.b), y8h.a);
        try {
            String line = rjfVar.readLine();
            String line2 = rjfVar.readLine();
            String line3 = rjfVar.readLine();
            String line4 = rjfVar.readLine();
            String line5 = rjfVar.readLine();
            if (!g1.equals(line) || !"1".equals(line2) || !Integer.toString(this.e).equals(line3) || !Integer.toString(this.m).equals(line4) || !"".equals(line5)) {
                throw new IOException("unexpected journal header: [" + line + ", " + line2 + ", " + line4 + ", " + line5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    readJournalLine(rjfVar.readLine());
                    i++;
                } catch (EOFException unused) {
                    this.L = i - this.H.size();
                    if (rjfVar.hasUnterminatedLine()) {
                        rebuildJournal();
                    } else {
                        this.F = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), y8h.a));
                    }
                    y8h.a(rjfVar);
                    return;
                }
            }
        } catch (Throwable th) {
            y8h.a(rjfVar);
            throw th;
        }
    }

    private void readJournalLine(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith(l1)) {
                this.H.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        d dVar = this.H.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.H.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(j1)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(f.z);
            dVar.e = true;
            dVar.f = null;
            dVar.setLengths(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(k1)) {
            dVar.f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith(m1)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void rebuildJournal() throws IOException {
        try {
            Writer writer = this.F;
            if (writer != null) {
                closeWriter(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), y8h.a));
            try {
                bufferedWriter.write(g1);
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.m));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.H.values()) {
                    if (dVar.f != null) {
                        bufferedWriter.write("DIRTY " + dVar.a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.a + dVar.getLengths() + '\n');
                    }
                }
                closeWriter(bufferedWriter);
                if (this.b.exists()) {
                    renameTo(this.b, this.d, true);
                }
                renameTo(this.c, this.b, false);
                this.d.delete();
                this.F = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), y8h.a));
            } catch (Throwable th) {
                closeWriter(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void renameTo(File file, File file2, boolean z) throws IOException {
        if (z) {
            deleteIfExists(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trimToSize() throws IOException {
        while (this.C > this.f) {
            remove(this.H.entrySet().iterator().next().getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.F == null) {
                return;
            }
            for (d dVar : new ArrayList(this.H.values())) {
                if (dVar.f != null) {
                    dVar.f.abort();
                }
            }
            trimToSize();
            closeWriter(this.F);
            this.F = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void delete() throws IOException {
        close();
        y8h.b(this.a);
    }

    public c edit(String str) throws IOException {
        return edit(str, -1L);
    }

    public synchronized void flush() throws IOException {
        checkNotClosed();
        trimToSize();
        flushWriter(this.F);
    }

    public synchronized e get(String str) throws IOException {
        checkNotClosed();
        d dVar = this.H.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.e) {
            return null;
        }
        for (File file : dVar.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.L++;
        this.F.append((CharSequence) m1);
        this.F.append(' ');
        this.F.append((CharSequence) str);
        this.F.append('\n');
        if (journalRebuildRequired()) {
            this.N.submit(this.Q);
        }
        return new e(this, str, dVar.g, dVar.c, dVar.b, null);
    }

    public File getDirectory() {
        return this.a;
    }

    public synchronized long getMaxSize() {
        return this.f;
    }

    public synchronized boolean isClosed() {
        return this.F == null;
    }

    public synchronized boolean remove(String str) throws IOException {
        try {
            checkNotClosed();
            d dVar = this.H.get(str);
            if (dVar != null && dVar.f == null) {
                for (int i = 0; i < this.m; i++) {
                    File cleanFile = dVar.getCleanFile(i);
                    if (cleanFile.exists() && !cleanFile.delete()) {
                        throw new IOException("failed to delete " + cleanFile);
                    }
                    this.C -= dVar.b[i];
                    dVar.b[i] = 0;
                }
                this.L++;
                this.F.append((CharSequence) l1);
                this.F.append(' ');
                this.F.append((CharSequence) str);
                this.F.append('\n');
                this.H.remove(str);
                if (journalRebuildRequired()) {
                    this.N.submit(this.Q);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setMaxSize(long j) {
        this.f = j;
        this.N.submit(this.Q);
    }

    public synchronized long size() {
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized c edit(String str, long j) throws IOException {
        checkNotClosed();
        d dVar = this.H.get(str);
        a aVar = null;
        if (j != -1 && (dVar == null || dVar.g != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.H.put(str, dVar);
        } else if (dVar.f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f = cVar;
        this.F.append((CharSequence) k1);
        this.F.append(' ');
        this.F.append((CharSequence) str);
        this.F.append('\n');
        flushWriter(this.F);
        return cVar;
    }
}
