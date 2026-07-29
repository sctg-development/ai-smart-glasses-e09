package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;

/* JADX INFO: loaded from: classes7.dex */
public class hpf implements ILoggerFactory {
    public boolean a = false;
    public final Map<String, gpf> b = new HashMap();
    public final LinkedBlockingQueue<ipf> c = new LinkedBlockingQueue<>();

    public void clear() {
        this.b.clear();
        this.c.clear();
    }

    public LinkedBlockingQueue<ipf> getEventQueue() {
        return this.c;
    }

    @Override // org.slf4j.ILoggerFactory
    public synchronized b69 getLogger(String str) {
        gpf gpfVar;
        gpfVar = this.b.get(str);
        if (gpfVar == null) {
            gpfVar = new gpf(str, this.c, this.a);
            this.b.put(str, gpfVar);
        }
        return gpfVar;
    }

    public List<String> getLoggerNames() {
        return new ArrayList(this.b.keySet());
    }

    public List<gpf> getLoggers() {
        return new ArrayList(this.b.values());
    }

    public void postInitialization() {
        this.a = true;
    }
}
