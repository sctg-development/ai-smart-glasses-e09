package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class he4 {
    public static final String f = "DownloadContext";
    public static final Executor g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), u8h.threadFactory("OkDownload Serial", false));
    public final rf4[] a;
    public volatile boolean b;

    @l1b
    public final ie4 c;
    public final f d;
    public Handler e;

    public class a implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ ye4 b;

        public a(List list, ye4 ye4Var) {
            this.a = list;
            this.b = ye4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (rf4 rf4Var : this.a) {
                if (!he4.this.isStarted()) {
                    he4.this.callbackQueueEndOnSerialLoop(rf4Var.isAutoCallbackToUIThread());
                    return;
                }
                rf4Var.execute(this.b);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            he4 he4Var = he4.this;
            he4Var.c.queueEnd(he4Var);
        }
    }

    public static class c {
        public final he4 a;

        public c(he4 he4Var) {
            this.a = he4Var;
        }

        public c replaceTask(rf4 rf4Var, rf4 rf4Var2) {
            rf4[] rf4VarArr = this.a.a;
            for (int i = 0; i < rf4VarArr.length; i++) {
                if (rf4VarArr[i] == rf4Var) {
                    rf4VarArr[i] = rf4Var2;
                }
            }
            return this;
        }
    }

    public static class d {
        public final ArrayList<rf4> a;
        public final f b;
        public ie4 c;

        public d() {
            this(new f());
        }

        public rf4 bind(@kya String str) {
            if (this.b.b != null) {
                return bind(new rf4.a(str, this.b.b).setFilenameFromResponse(Boolean.TRUE));
            }
            throw new IllegalArgumentException("If you want to bind only with url, you have to provide parentPath on QueueSet!");
        }

        public d bindSetTask(@kya rf4 rf4Var) {
            int iIndexOf = this.a.indexOf(rf4Var);
            if (iIndexOf >= 0) {
                this.a.set(iIndexOf, rf4Var);
            } else {
                this.a.add(rf4Var);
            }
            return this;
        }

        public he4 build() {
            return new he4((rf4[]) this.a.toArray(new rf4[this.a.size()]), this.c, this.b);
        }

        public d setListener(ie4 ie4Var) {
            this.c = ie4Var;
            return this;
        }

        public void unbind(@kya rf4 rf4Var) {
            this.a.remove(rf4Var);
        }

        public d(f fVar) {
            this(fVar, new ArrayList());
        }

        public void unbind(int i) {
            for (rf4 rf4Var : (List) this.a.clone()) {
                if (rf4Var.getId() == i) {
                    this.a.remove(rf4Var);
                }
            }
        }

        public d(f fVar, ArrayList<rf4> arrayList) {
            this.b = fVar;
            this.a = arrayList;
        }

        public rf4 bind(@kya rf4.a aVar) {
            if (this.b.a != null) {
                aVar.setHeaderMapFields(this.b.a);
            }
            if (this.b.c != null) {
                aVar.setReadBufferSize(this.b.c.intValue());
            }
            if (this.b.d != null) {
                aVar.setFlushBufferSize(this.b.d.intValue());
            }
            if (this.b.e != null) {
                aVar.setSyncBufferSize(this.b.e.intValue());
            }
            if (this.b.j != null) {
                aVar.setWifiRequired(this.b.j.booleanValue());
            }
            if (this.b.f != null) {
                aVar.setSyncBufferIntervalMillis(this.b.f.intValue());
            }
            if (this.b.g != null) {
                aVar.setAutoCallbackToUIThread(this.b.g.booleanValue());
            }
            if (this.b.h != null) {
                aVar.setMinIntervalMillisCallbackProcess(this.b.h.intValue());
            }
            if (this.b.i != null) {
                aVar.setPassIfAlreadyCompleted(this.b.i.booleanValue());
            }
            rf4 rf4VarBuild = aVar.build();
            if (this.b.k != null) {
                rf4VarBuild.setTag(this.b.k);
            }
            this.a.add(rf4VarBuild);
            return rf4VarBuild;
        }
    }

    public static class e extends ue4 {
        public final AtomicInteger a;

        @kya
        public final ie4 b;

        @kya
        public final he4 c;

        public e(@kya he4 he4Var, @kya ie4 ie4Var, int i) {
            this.a = new AtomicInteger(i);
            this.b = ie4Var;
            this.c = he4Var;
        }

        @Override // defpackage.ye4
        public void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc) {
            int iDecrementAndGet = this.a.decrementAndGet();
            this.b.taskEnd(this.c, rf4Var, pt4Var, exc, iDecrementAndGet);
            if (iDecrementAndGet <= 0) {
                this.b.queueEnd(this.c);
                u8h.d(he4.f, "taskEnd and remainCount " + iDecrementAndGet);
            }
        }

        @Override // defpackage.ye4
        public void taskStart(@kya rf4 rf4Var) {
        }
    }

    public static class f {
        public Map<String, List<String>> a;
        public Uri b;
        public Integer c;
        public Integer d;
        public Integer e;
        public Integer f;
        public Boolean g;
        public Integer h;
        public Boolean i;
        public Boolean j;
        public Object k;

        public d commit() {
            return new d(this);
        }

        public Uri getDirUri() {
            return this.b;
        }

        public int getFlushBufferSize() {
            Integer num = this.d;
            if (num == null) {
                return 16384;
            }
            return num.intValue();
        }

        public Map<String, List<String>> getHeaderMapFields() {
            return this.a;
        }

        public int getMinIntervalMillisCallbackProcess() {
            Integer num = this.h;
            if (num == null) {
                return 3000;
            }
            return num.intValue();
        }

        public int getReadBufferSize() {
            Integer num = this.c;
            if (num == null) {
                return 4096;
            }
            return num.intValue();
        }

        public int getSyncBufferIntervalMillis() {
            Integer num = this.f;
            if (num == null) {
                return 2000;
            }
            return num.intValue();
        }

        public int getSyncBufferSize() {
            Integer num = this.e;
            if (num == null) {
                return 65536;
            }
            return num.intValue();
        }

        public Object getTag() {
            return this.k;
        }

        public boolean isAutoCallbackToUIThread() {
            Boolean bool = this.g;
            if (bool == null) {
                return true;
            }
            return bool.booleanValue();
        }

        public boolean isPassIfAlreadyCompleted() {
            Boolean bool = this.i;
            if (bool == null) {
                return true;
            }
            return bool.booleanValue();
        }

        public boolean isWifiRequired() {
            Boolean bool = this.j;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }

        public f setAutoCallbackToUIThread(Boolean bool) {
            this.g = bool;
            return this;
        }

        public f setFlushBufferSize(int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        public void setHeaderMapFields(Map<String, List<String>> map) {
            this.a = map;
        }

        public f setMinIntervalMillisCallbackProcess(Integer num) {
            this.h = num;
            return this;
        }

        public f setParentPath(@kya String str) {
            return setParentPathFile(new File(str));
        }

        public f setParentPathFile(@kya File file) {
            if (file.isFile()) {
                throw new IllegalArgumentException("parent path only accept directory path");
            }
            this.b = Uri.fromFile(file);
            return this;
        }

        public f setParentPathUri(@kya Uri uri) {
            this.b = uri;
            return this;
        }

        public f setPassIfAlreadyCompleted(boolean z) {
            this.i = Boolean.valueOf(z);
            return this;
        }

        public f setReadBufferSize(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        public f setSyncBufferIntervalMillis(int i) {
            this.f = Integer.valueOf(i);
            return this;
        }

        public f setSyncBufferSize(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        public f setTag(Object obj) {
            this.k = obj;
            return this;
        }

        public f setWifiRequired(Boolean bool) {
            this.j = bool;
            return this;
        }
    }

    public he4(@kya rf4[] rf4VarArr, @l1b ie4 ie4Var, @kya f fVar, @kya Handler handler) {
        this(rf4VarArr, ie4Var, fVar);
        this.e = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackQueueEndOnSerialLoop(boolean z) {
        ie4 ie4Var = this.c;
        if (ie4Var == null) {
            return;
        }
        if (!z) {
            ie4Var.queueEnd(this);
            return;
        }
        if (this.e == null) {
            this.e = new Handler(Looper.getMainLooper());
        }
        this.e.post(new b());
    }

    public c alter() {
        return new c(this);
    }

    public void c(Runnable runnable) {
        g.execute(runnable);
    }

    @SuppressFBWarnings(justification = "user must know change this array will effect internal job", value = {"EI"})
    public rf4[] getTasks() {
        return this.a;
    }

    public boolean isStarted() {
        return this.b;
    }

    public void start(@l1b ye4 ye4Var, boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        u8h.d(f, "start " + z);
        this.b = true;
        if (this.c != null) {
            ye4Var = new ze4.a().append(ye4Var).append(new e(this, this.c, this.a.length)).build();
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, this.a);
            Collections.sort(arrayList);
            c(new a(arrayList, ye4Var));
        } else {
            rf4.enqueue(this.a, ye4Var);
        }
        u8h.d(f, "start finish " + z + com.blankj.utilcode.util.f.z + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
    }

    public void startOnParallel(ye4 ye4Var) {
        start(ye4Var, false);
    }

    public void startOnSerial(ye4 ye4Var) {
        start(ye4Var, true);
    }

    public void stop() {
        if (this.b) {
            ajb.with().downloadDispatcher().cancel(this.a);
        }
        this.b = false;
    }

    public d toBuilder() {
        return new d(this.d, new ArrayList(Arrays.asList(this.a))).setListener(this.c);
    }

    public he4(@kya rf4[] rf4VarArr, @l1b ie4 ie4Var, @kya f fVar) {
        this.b = false;
        this.a = rf4VarArr;
        this.c = ie4Var;
        this.d = fVar;
    }
}
