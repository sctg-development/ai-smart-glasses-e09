package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import com.blankj.utilcode.util.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class uzg implements Handler.Callback {
    public static final String f = "UiMessageUtils";
    public static final boolean m = n.p0();
    public final Handler a;
    public final c b;
    public final SparseArray<List<d>> c;
    public final List<d> d;
    public final List<d> e;

    public static final class b {
        public static final uzg a = new uzg();

        private b() {
        }
    }

    public static final class c {
        public Message a;

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(Message message) {
            this.a = message;
        }

        public int getId() {
            return this.a.what;
        }

        public Object getObject() {
            return this.a.obj;
        }

        public String toString() {
            return "{ id=" + getId() + ", obj=" + getObject() + " }";
        }

        private c(Message message) {
            this.a = message;
        }
    }

    public interface d {
        void handleMessage(@kya c cVar);
    }

    public static uzg getInstance() {
        return b.a;
    }

    private void logMessageHandling(@kya c cVar) {
        if (cVar == null) {
            throw new NullPointerException("Argument 'msg' of type UiMessage (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        List<d> list = this.c.get(cVar.getId());
        if ((list == null || list.size() == 0) && this.d.size() == 0) {
            Log.w(f, "Delivering FAILED for message ID " + cVar.getId() + ". No listeners. " + cVar.toString());
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Delivering message ID ");
        sb.append(cVar.getId());
        sb.append(", Specific listeners: ");
        if (list == null || list.size() == 0) {
            sb.append(0);
        } else {
            sb.append(list.size());
            sb.append(" [");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).getClass().getSimpleName());
                if (i < list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
        }
        sb.append(", Universal listeners: ");
        synchronized (this.d) {
            try {
                if (this.d.size() == 0) {
                    sb.append(0);
                } else {
                    sb.append(this.d.size());
                    sb.append(" [");
                    for (int i2 = 0; i2 < this.d.size(); i2++) {
                        sb.append(this.d.get(i2).getClass().getSimpleName());
                        if (i2 < this.d.size() - 1) {
                            sb.append(",");
                        }
                    }
                    sb.append("], Message: ");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append(cVar.toString());
    }

    public void addListener(int i, @kya d dVar) {
        if (dVar == null) {
            throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        synchronized (this.c) {
            try {
                List<d> arrayList = this.c.get(i);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.c.put(i, arrayList);
                }
                if (!arrayList.contains(dVar)) {
                    arrayList.add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        this.b.setMessage(message);
        if (m) {
            logMessageHandling(this.b);
        }
        synchronized (this.c) {
            try {
                List<d> list = this.c.get(message.what);
                if (list != null) {
                    if (list.size() == 0) {
                        this.c.remove(message.what);
                    } else {
                        this.e.addAll(list);
                        Iterator<d> it = this.e.iterator();
                        while (it.hasNext()) {
                            it.next().handleMessage(this.b);
                        }
                        this.e.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            try {
                if (this.d.size() > 0) {
                    this.e.addAll(this.d);
                    Iterator<d> it2 = this.e.iterator();
                    while (it2.hasNext()) {
                        it2.next().handleMessage(this.b);
                    }
                    this.e.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.b.setMessage(null);
        return true;
    }

    public void removeListener(@kya d dVar) {
        if (dVar == null) {
            throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        synchronized (this.d) {
            try {
                if (m && !this.d.contains(dVar)) {
                    Log.w(f, "Trying to remove a listener that is not registered. " + dVar.toString());
                }
                this.d.remove(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeListeners(int i) {
        List<d> list;
        if (m && ((list = this.c.get(i)) == null || list.size() == 0)) {
            Log.w(f, "Trying to remove specific listeners that are not registered. ID " + i);
        }
        synchronized (this.c) {
            this.c.delete(i);
        }
    }

    public final void send(int i) {
        this.a.sendEmptyMessage(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private uzg() {
        this.a = new Handler(Looper.getMainLooper(), this);
        this.b = new c(null);
        this.c = new SparseArray<>();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final void send(int i, @kya Object obj) {
        if (obj == null) {
            throw new NullPointerException("Argument 'obj' of type Object (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        Handler handler = this.a;
        handler.sendMessage(handler.obtainMessage(i, obj));
    }

    public void removeListener(int i, @kya d dVar) {
        if (dVar != null) {
            synchronized (this.c) {
                try {
                    List<d> list = this.c.get(i);
                    if (list != null && !list.isEmpty()) {
                        if (m && !list.contains(dVar)) {
                            Log.w(f, "Trying to remove specific listener that is not registered. ID " + i + ", " + dVar);
                            return;
                        }
                        list.remove(dVar);
                    } else if (m) {
                        Log.w(f, "Trying to remove specific listener that is not registered. ID " + i + ", " + dVar);
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void addListener(@kya d dVar) {
        if (dVar != null) {
            synchronized (this.d) {
                try {
                    if (!this.d.contains(dVar)) {
                        this.d.add(dVar);
                    } else if (m) {
                        Log.w(f, "Listener is already added. " + dVar.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
