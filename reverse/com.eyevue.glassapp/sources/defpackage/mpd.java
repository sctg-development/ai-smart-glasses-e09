package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public class mpd implements Serializable {
    private static final ObjectStreamField[] serialPersistentFields = ObjectStreamClass.lookup(c.class).getFields();
    private static final long serialVersionUID = 1;
    public final AtomicInteger a;
    public final AtomicInteger b;
    public final CopyOnWriteArrayList<he5> c;
    public final AtomicLong d;
    public final AtomicLong e;
    public c f;

    @qud.a
    public class b extends qud {
        private b() {
        }

        @Override // defpackage.qud
        public void testAssumptionFailure(he5 he5Var) {
        }

        @Override // defpackage.qud
        public void testFailure(he5 he5Var) throws Exception {
            mpd.this.c.add(he5Var);
        }

        @Override // defpackage.qud
        public void testFinished(j04 j04Var) throws Exception {
            mpd.this.a.getAndIncrement();
        }

        @Override // defpackage.qud
        public void testIgnored(j04 j04Var) throws Exception {
            mpd.this.b.getAndIncrement();
        }

        @Override // defpackage.qud
        public void testRunFinished(mpd mpdVar) throws Exception {
            mpd.this.d.addAndGet(System.currentTimeMillis() - mpd.this.e.get());
        }

        @Override // defpackage.qud
        public void testRunStarted(j04 j04Var) throws Exception {
            mpd.this.e.set(System.currentTimeMillis());
        }
    }

    public mpd() {
        this.a = new AtomicInteger();
        this.b = new AtomicInteger();
        this.c = new CopyOnWriteArrayList<>();
        this.d = new AtomicLong();
        this.e = new AtomicLong();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.f = c.deserialize(objectInputStream);
    }

    private Object readResolve() {
        return new mpd(this.f);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        new c(this).serialize(objectOutputStream);
    }

    public qud createListener() {
        return new b();
    }

    public int getFailureCount() {
        return this.c.size();
    }

    public List<he5> getFailures() {
        return this.c;
    }

    public int getIgnoreCount() {
        return this.b.get();
    }

    public int getRunCount() {
        return this.a.get();
    }

    public long getRunTime() {
        return this.d.get();
    }

    public boolean wasSuccessful() {
        return getFailureCount() == 0;
    }

    public static class c implements Serializable {
        private static final long serialVersionUID = 1;
        public final AtomicInteger a;
        public final AtomicInteger b;
        public final List<he5> c;
        public final long d;
        public final long e;

        public c(mpd mpdVar) {
            this.a = mpdVar.a;
            this.b = mpdVar.b;
            this.c = Collections.synchronizedList(new ArrayList(mpdVar.c));
            this.d = mpdVar.d.longValue();
            this.e = mpdVar.e.longValue();
        }

        public static c deserialize(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            return new c(objectInputStream.readFields());
        }

        public void serialize(ObjectOutputStream objectOutputStream) throws IOException {
            ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
            putFieldPutFields.put("fCount", this.a);
            putFieldPutFields.put("fIgnoreCount", this.b);
            putFieldPutFields.put("fFailures", this.c);
            putFieldPutFields.put("fRunTime", this.d);
            putFieldPutFields.put("fStartTime", this.e);
            objectOutputStream.writeFields();
        }

        private c(ObjectInputStream.GetField getField) throws IOException {
            this.a = (AtomicInteger) getField.get("fCount", (Object) null);
            this.b = (AtomicInteger) getField.get("fIgnoreCount", (Object) null);
            this.c = (List) getField.get("fFailures", (Object) null);
            this.d = getField.get("fRunTime", 0L);
            this.e = getField.get("fStartTime", 0L);
        }
    }

    private mpd(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = new CopyOnWriteArrayList<>(cVar.c);
        this.d = new AtomicLong(cVar.d);
        this.e = new AtomicLong(cVar.e);
    }
}
