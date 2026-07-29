package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class rf4 extends oe7 implements Comparable<rf4> {
    public final int C;
    public final int F;
    public final int H;
    public final int L;
    public final int M;

    @l1b
    public final Integer N;

    @l1b
    public final Boolean Q;
    public final boolean X;
    public final boolean Y;
    public final int Z;
    public final int c;

    @kya
    public final String d;
    public final Uri e;
    public final Map<String, List<String>> f;
    public volatile ye4 g1;
    public volatile SparseArray<Object> h1;
    public Object i1;
    public final boolean j1;
    public final AtomicLong k1 = new AtomicLong();
    public final boolean l1;

    @l1b
    public kb1 m;

    @kya
    public final qf4.a m1;

    @kya
    public final File n1;

    @kya
    public final File o1;

    @l1b
    public File p1;

    @l1b
    public String q1;

    public static class c {
        public static long getLastCallbackProcessTs(rf4 rf4Var) {
            return rf4Var.d();
        }

        public static void setBreakpointInfo(@kya rf4 rf4Var, @kya kb1 kb1Var) {
            rf4Var.e(kb1Var);
        }

        public static void setLastCallbackProcessTs(rf4 rf4Var, long j) {
            rf4Var.f(j);
        }
    }

    public rf4(String str, Uri uri, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Map<String, List<String>> map, @l1b String str2, boolean z2, boolean z3, Boolean bool, @l1b Integer num, @l1b Boolean bool2) {
        Boolean bool3;
        String name = str2;
        this.d = str;
        this.e = uri;
        this.C = i;
        this.F = i2;
        this.H = i3;
        this.L = i4;
        this.M = i5;
        this.Y = z;
        this.Z = i6;
        this.f = map;
        this.X = z2;
        this.j1 = z3;
        this.N = num;
        this.Q = bool2;
        if (u8h.isUriFileScheme(uri)) {
            File file = new File(uri.getPath());
            if (bool != null) {
                if (bool.booleanValue()) {
                    if (file.exists() && file.isFile()) {
                        throw new IllegalArgumentException("If you want filename from response please make sure you provide path is directory " + file.getPath());
                    }
                    if (!u8h.isEmpty(str2)) {
                        u8h.w("DownloadTask", "Discard filename[" + name + "] because you set filenameFromResponse=true");
                        name = null;
                    }
                    this.o1 = file;
                } else {
                    if (file.exists() && file.isDirectory() && u8h.isEmpty(str2)) {
                        throw new IllegalArgumentException("If you don't want filename from response please make sure you have already provided valid filename or not directory path " + file.getPath());
                    }
                    if (u8h.isEmpty(str2)) {
                        name = file.getName();
                        this.o1 = u8h.getParentFile(file);
                    } else {
                        this.o1 = file;
                    }
                }
                bool3 = bool;
            } else if (file.exists() && file.isDirectory()) {
                bool3 = Boolean.TRUE;
                this.o1 = file;
            } else {
                bool3 = Boolean.FALSE;
                if (file.exists()) {
                    if (!u8h.isEmpty(str2) && !file.getName().equals(name)) {
                        throw new IllegalArgumentException("Uri already provided filename!");
                    }
                    name = file.getName();
                    this.o1 = u8h.getParentFile(file);
                } else if (u8h.isEmpty(str2)) {
                    name = file.getName();
                    this.o1 = u8h.getParentFile(file);
                } else {
                    this.o1 = file;
                }
            }
            this.l1 = bool3.booleanValue();
        } else {
            this.l1 = false;
            this.o1 = new File(uri.getPath());
        }
        if (u8h.isEmpty(name)) {
            this.m1 = new qf4.a();
            this.n1 = this.o1;
        } else {
            this.m1 = new qf4.a(name);
            File file2 = new File(this.o1, name);
            this.p1 = file2;
            this.n1 = file2;
        }
        this.c = ajb.with().breakpointStore().findOrCreateId(this);
    }

    public static void enqueue(rf4[] rf4VarArr, ye4 ye4Var) {
        for (rf4 rf4Var : rf4VarArr) {
            rf4Var.g1 = ye4Var;
        }
        ajb.with().downloadDispatcher().enqueue(rf4VarArr);
    }

    public static b mockTaskForCompare(int i) {
        return new b(i);
    }

    @Override // defpackage.oe7
    @kya
    public File a() {
        return this.n1;
    }

    public synchronized rf4 addTag(int i, Object obj) {
        try {
            if (this.h1 == null) {
                synchronized (this) {
                    try {
                        if (this.h1 == null) {
                            this.h1 = new SparseArray<>();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.h1.put(i, obj);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public void cancel() {
        ajb.with().downloadDispatcher().cancel(this);
    }

    public long d() {
        return this.k1.get();
    }

    public void e(@kya kb1 kb1Var) {
        this.m = kb1Var;
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof rf4)) {
            return false;
        }
        rf4 rf4Var = (rf4) obj;
        if (rf4Var.c == this.c) {
            return true;
        }
        return compareIgnoreId(rf4Var);
    }

    public void execute(ye4 ye4Var) {
        this.g1 = ye4Var;
        ajb.with().downloadDispatcher().execute(this);
    }

    public void f(long j) {
        this.k1.set(j);
    }

    public int getConnectionCount() {
        kb1 kb1Var = this.m;
        if (kb1Var == null) {
            return 0;
        }
        return kb1Var.getBlockCount();
    }

    @l1b
    public File getFile() {
        String str = this.m1.get();
        if (str == null) {
            return null;
        }
        if (this.p1 == null) {
            this.p1 = new File(this.o1, str);
        }
        return this.p1;
    }

    @Override // defpackage.oe7
    @l1b
    public String getFilename() {
        return this.m1.get();
    }

    public qf4.a getFilenameHolder() {
        return this.m1;
    }

    public int getFlushBufferSize() {
        return this.H;
    }

    @l1b
    public Map<String, List<String>> getHeaderMapFields() {
        return this.f;
    }

    @Override // defpackage.oe7
    public int getId() {
        return this.c;
    }

    @l1b
    public kb1 getInfo() {
        if (this.m == null) {
            this.m = ajb.with().breakpointStore().get(this.c);
        }
        return this.m;
    }

    public ye4 getListener() {
        return this.g1;
    }

    public int getMinIntervalMillisCallbackProcess() {
        return this.Z;
    }

    @Override // defpackage.oe7
    @kya
    public File getParentFile() {
        return this.o1;
    }

    public int getPriority() {
        return this.C;
    }

    public int getReadBufferSize() {
        return this.F;
    }

    @l1b
    public String getRedirectLocation() {
        return this.q1;
    }

    @l1b
    public Integer getSetConnectionCount() {
        return this.N;
    }

    @l1b
    public Boolean getSetPreAllocateLength() {
        return this.Q;
    }

    public int getSyncBufferIntervalMills() {
        return this.M;
    }

    public int getSyncBufferSize() {
        return this.L;
    }

    public Object getTag(int i) {
        if (this.h1 == null) {
            return null;
        }
        return this.h1.get(i);
    }

    public Uri getUri() {
        return this.e;
    }

    @Override // defpackage.oe7
    @kya
    public String getUrl() {
        return this.d;
    }

    public int hashCode() {
        return (this.d + this.n1.toString() + this.m1.get()).hashCode();
    }

    public boolean isAutoCallbackToUIThread() {
        return this.Y;
    }

    public boolean isFilenameFromResponse() {
        return this.l1;
    }

    public boolean isPassIfAlreadyCompleted() {
        return this.X;
    }

    public boolean isWifiRequired() {
        return this.j1;
    }

    @kya
    public b mock(int i) {
        return new b(i, this);
    }

    public synchronized void removeTag(int i) {
        if (this.h1 != null) {
            this.h1.remove(i);
        }
    }

    public void replaceListener(@kya ye4 ye4Var) {
        this.g1 = ye4Var;
    }

    public void setRedirectLocation(@l1b String str) {
        this.q1 = str;
    }

    public void setTag(Object obj) {
        this.i1 = obj;
    }

    public void setTags(rf4 rf4Var) {
        this.i1 = rf4Var.i1;
        this.h1 = rf4Var.h1;
    }

    public a toBuilder(String str, Uri uri) {
        a passIfAlreadyCompleted = new a(str, uri).setPriority(this.C).setReadBufferSize(this.F).setFlushBufferSize(this.H).setSyncBufferSize(this.L).setSyncBufferIntervalMillis(this.M).setAutoCallbackToUIThread(this.Y).setMinIntervalMillisCallbackProcess(this.Z).setHeaderMapFields(this.f).setPassIfAlreadyCompleted(this.X);
        if (u8h.isUriFileScheme(uri) && !new File(uri.getPath()).isFile() && u8h.isUriFileScheme(this.e) && this.m1.get() != null && !new File(this.e.getPath()).getName().equals(this.m1.get())) {
            passIfAlreadyCompleted.setFilename(this.m1.get());
        }
        return passIfAlreadyCompleted;
    }

    public String toString() {
        return super.toString() + "@" + this.c + "@" + this.d + "@" + this.o1.toString() + rc4.b + this.m1.get();
    }

    public static void cancel(rf4[] rf4VarArr) {
        ajb.with().downloadDispatcher().cancel(rf4VarArr);
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya rf4 rf4Var) {
        return rf4Var.getPriority() - getPriority();
    }

    public Object getTag() {
        return this.i1;
    }

    public synchronized void removeTag() {
        this.i1 = null;
    }

    public static class a {
        public static final int q = 4096;
        public static final int r = 16384;
        public static final int s = 65536;
        public static final int t = 2000;
        public static final boolean u = true;
        public static final int v = 3000;
        public static final boolean w = true;
        public static final boolean x = false;

        @kya
        public final String a;

        @kya
        public final Uri b;
        public volatile Map<String, List<String>> c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public boolean i;
        public int j;
        public String k;
        public boolean l;
        public boolean m;
        public Boolean n;
        public Integer o;
        public Boolean p;

        public a(@kya String str, @kya String str2, @l1b String str3) {
            this(str, Uri.fromFile(new File(str2)));
            if (u8h.isEmpty(str3)) {
                this.n = Boolean.TRUE;
            } else {
                this.k = str3;
            }
        }

        public synchronized void addHeader(String str, String str2) {
            try {
                if (this.c == null) {
                    this.c = new HashMap();
                }
                List<String> arrayList = this.c.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.c.put(str, arrayList);
                }
                arrayList.add(str2);
            } catch (Throwable th) {
                throw th;
            }
        }

        public rf4 build() {
            return new rf4(this.a, this.b, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.c, this.k, this.l, this.m, this.n, this.o, this.p);
        }

        public a setAutoCallbackToUIThread(boolean z) {
            this.i = z;
            return this;
        }

        public a setConnectionCount(@nu7(from = 1) int i) {
            this.o = Integer.valueOf(i);
            return this;
        }

        public a setFilename(String str) {
            this.k = str;
            return this;
        }

        public a setFilenameFromResponse(@l1b Boolean bool) {
            if (!u8h.isUriFileScheme(this.b)) {
                throw new IllegalArgumentException("Uri isn't file scheme we can't let filename from response");
            }
            this.n = bool;
            return this;
        }

        public a setFlushBufferSize(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.f = i;
            return this;
        }

        public a setHeaderMapFields(Map<String, List<String>> map) {
            this.c = map;
            return this;
        }

        public a setMinIntervalMillisCallbackProcess(int i) {
            this.j = i;
            return this;
        }

        public a setPassIfAlreadyCompleted(boolean z) {
            this.l = z;
            return this;
        }

        public a setPreAllocateLength(boolean z) {
            this.p = Boolean.valueOf(z);
            return this;
        }

        public a setPriority(int i) {
            this.d = i;
            return this;
        }

        public a setReadBufferSize(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.e = i;
            return this;
        }

        public a setSyncBufferIntervalMillis(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.h = i;
            return this;
        }

        public a setSyncBufferSize(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.g = i;
            return this;
        }

        public a setWifiRequired(boolean z) {
            this.m = z;
            return this;
        }

        public a(@kya String str, @kya File file) {
            this.e = 4096;
            this.f = 16384;
            this.g = 65536;
            this.h = 2000;
            this.i = true;
            this.j = 3000;
            this.l = true;
            this.m = false;
            this.a = str;
            this.b = Uri.fromFile(file);
        }

        public a(@kya String str, @kya Uri uri) {
            this.e = 4096;
            this.f = 16384;
            this.g = 65536;
            this.h = 2000;
            this.i = true;
            this.j = 3000;
            this.l = true;
            this.m = false;
            this.a = str;
            this.b = uri;
            if (u8h.isUriContentScheme(uri)) {
                this.k = u8h.getFilenameFromContentUri(uri);
            }
        }
    }

    public void enqueue(ye4 ye4Var) {
        this.g1 = ye4Var;
        ajb.with().downloadDispatcher().enqueue(this);
    }

    public static class b extends oe7 {
        public final int c;

        @kya
        public final String d;

        @kya
        public final File e;

        @l1b
        public final String f;

        @kya
        public final File m;

        public b(int i) {
            this.c = i;
            this.d = "";
            File file = oe7.b;
            this.e = file;
            this.f = null;
            this.m = file;
        }

        @Override // defpackage.oe7
        @kya
        public File a() {
            return this.e;
        }

        @Override // defpackage.oe7
        @l1b
        public String getFilename() {
            return this.f;
        }

        @Override // defpackage.oe7
        public int getId() {
            return this.c;
        }

        @Override // defpackage.oe7
        @kya
        public File getParentFile() {
            return this.m;
        }

        @Override // defpackage.oe7
        @kya
        public String getUrl() {
            return this.d;
        }

        public b(int i, @kya rf4 rf4Var) {
            this.c = i;
            this.d = rf4Var.d;
            this.m = rf4Var.getParentFile();
            this.e = rf4Var.n1;
            this.f = rf4Var.getFilename();
        }
    }

    public a toBuilder() {
        return toBuilder(this.d, this.e);
    }
}
