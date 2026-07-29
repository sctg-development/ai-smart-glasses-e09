package defpackage;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class hmd {
    public static final String d = "RequestTracker";
    public final Set<jld> a = Collections.newSetFromMap(new WeakHashMap());
    public final Set<jld> b = new HashSet();
    public boolean c;

    @mkh
    public void a(jld jldVar) {
        this.a.add(jldVar);
    }

    public boolean clearAndRemove(@l1b jld jldVar) {
        boolean z = true;
        if (jldVar == null) {
            return true;
        }
        boolean zRemove = this.a.remove(jldVar);
        if (!this.b.remove(jldVar) && !zRemove) {
            z = false;
        }
        if (z) {
            jldVar.clear();
        }
        return z;
    }

    public void clearRequests() {
        Iterator it = z8h.getSnapshot(this.a).iterator();
        while (it.hasNext()) {
            clearAndRemove((jld) it.next());
        }
        this.b.clear();
    }

    public boolean isPaused() {
        return this.c;
    }

    public void pauseAllRequests() {
        this.c = true;
        for (jld jldVar : z8h.getSnapshot(this.a)) {
            if (jldVar.isRunning() || jldVar.isComplete()) {
                jldVar.clear();
                this.b.add(jldVar);
            }
        }
    }

    public void pauseRequests() {
        this.c = true;
        for (jld jldVar : z8h.getSnapshot(this.a)) {
            if (jldVar.isRunning()) {
                jldVar.pause();
                this.b.add(jldVar);
            }
        }
    }

    public void restartRequests() {
        for (jld jldVar : z8h.getSnapshot(this.a)) {
            if (!jldVar.isComplete() && !jldVar.isCleared()) {
                jldVar.clear();
                if (this.c) {
                    this.b.add(jldVar);
                } else {
                    jldVar.begin();
                }
            }
        }
    }

    public void resumeRequests() {
        this.c = false;
        for (jld jldVar : z8h.getSnapshot(this.a)) {
            if (!jldVar.isComplete() && !jldVar.isRunning()) {
                jldVar.begin();
            }
        }
        this.b.clear();
    }

    public void runRequest(@kya jld jldVar) {
        this.a.add(jldVar);
        if (!this.c) {
            jldVar.begin();
            return;
        }
        jldVar.clear();
        Log.isLoggable(d, 2);
        this.b.add(jldVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + qqh.e;
    }
}
