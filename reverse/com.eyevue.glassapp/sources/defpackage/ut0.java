package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.IMarkerFactory;

/* JADX INFO: loaded from: classes7.dex */
public class ut0 implements IMarkerFactory {
    public final ConcurrentMap<String, vg9> a = new ConcurrentHashMap();

    @Override // org.slf4j.IMarkerFactory
    public boolean detachMarker(String str) {
        return (str == null || this.a.remove(str) == null) ? false : true;
    }

    @Override // org.slf4j.IMarkerFactory
    public boolean exists(String str) {
        if (str == null) {
            return false;
        }
        return this.a.containsKey(str);
    }

    @Override // org.slf4j.IMarkerFactory
    public vg9 getDetachedMarker(String str) {
        return new tt0(str);
    }

    @Override // org.slf4j.IMarkerFactory
    public vg9 getMarker(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Marker name cannot be null");
        }
        vg9 vg9Var = this.a.get(str);
        if (vg9Var != null) {
            return vg9Var;
        }
        tt0 tt0Var = new tt0(str);
        vg9 vg9VarPutIfAbsent = this.a.putIfAbsent(str, tt0Var);
        return vg9VarPutIfAbsent != null ? vg9VarPutIfAbsent : tt0Var;
    }
}
