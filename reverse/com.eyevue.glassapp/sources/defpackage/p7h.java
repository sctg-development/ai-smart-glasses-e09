package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class p7h {
    public static final String h = "user-data";
    public static final String i = "keys";
    public static final String j = "internal-keys";
    public static final String k = "rollouts-state";

    @mkh
    public static final int l = 64;

    @mkh
    public static final int m = 1024;

    @mkh
    public static final int n = 8192;

    @mkh
    public static final int o = 128;
    public final xca a;
    public final a53 b;
    public String c;
    public final a d = new a(false);
    public final a e = new a(true);
    public final gsd f = new gsd(128);
    public final AtomicMarkableReference<String> g = new AtomicMarkableReference<>(null, false);

    public class a {
        public final AtomicMarkableReference<yf8> a;
        public final AtomicReference<Runnable> b = new AtomicReference<>(null);
        public final boolean c;

        public a(boolean z) {
            this.c = z;
            this.a = new AtomicMarkableReference<>(new yf8(64, z ? 8192 : 1024), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$scheduleSerializationTaskIfNeeded$0() throws Throwable {
            this.b.set(null);
            serializeIfMarked();
        }

        private void scheduleSerializationTaskIfNeeded() {
            Runnable runnable = new Runnable() { // from class: o7h
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.a.lambda$scheduleSerializationTaskIfNeeded$0();
                }
            };
            if (fra.a(this.b, null, runnable)) {
                p7h.this.b.b.submit(runnable);
            }
        }

        private void serializeIfMarked() throws Throwable {
            Map<String, String> keys;
            synchronized (this) {
                try {
                    if (this.a.isMarked()) {
                        keys = this.a.getReference().getKeys();
                        AtomicMarkableReference<yf8> atomicMarkableReference = this.a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    } else {
                        keys = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (keys != null) {
                p7h.this.a.writeKeyData(p7h.this.c, keys, this.c);
            }
        }

        public Map<String, String> getKeys() {
            return this.a.getReference().getKeys();
        }

        public boolean setKey(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.a.getReference().setKey(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<yf8> atomicMarkableReference = this.a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    scheduleSerializationTaskIfNeeded();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void setKeys(Map<String, String> map) {
            synchronized (this) {
                this.a.getReference().setKeys(map);
                AtomicMarkableReference<yf8> atomicMarkableReference = this.a;
                atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
            }
            scheduleSerializationTaskIfNeeded();
        }
    }

    public p7h(String str, mi5 mi5Var, a53 a53Var) {
        this.c = str;
        this.a = new xca(mi5Var);
        this.b = a53Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setNewSession$0(String str, Map map, List list) throws Throwable {
        if (getUserId() != null) {
            this.a.writeUserData(str, getUserId());
        }
        if (!map.isEmpty()) {
            this.a.writeKeyData(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        this.a.writeRolloutState(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRolloutsState$1(List list) throws Throwable {
        this.a.writeRolloutState(this.c, list);
    }

    public static p7h loadFromExistingSession(String str, mi5 mi5Var, a53 a53Var) {
        xca xcaVar = new xca(mi5Var);
        p7h p7hVar = new p7h(str, mi5Var, a53Var);
        p7hVar.d.a.getReference().setKeys(xcaVar.a(str, false));
        p7hVar.e.a.getReference().setKeys(xcaVar.a(str, true));
        p7hVar.g.set(xcaVar.readUserId(str), false);
        p7hVar.f.updateRolloutAssignmentList(xcaVar.readRolloutsState(str));
        return p7hVar;
    }

    @l1b
    public static String readUserId(String str, mi5 mi5Var) {
        return new xca(mi5Var).readUserId(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void serializeUserDataIfNeeded() throws Throwable {
        boolean z;
        String userId;
        synchronized (this.g) {
            try {
                z = false;
                if (this.g.isMarked()) {
                    userId = getUserId();
                    this.g.set(userId, false);
                    z = true;
                } else {
                    userId = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.a.writeUserData(this.c, userId);
        }
    }

    public Map<String, String> getCustomKeys(Map<String, String> map) {
        if (map.isEmpty()) {
            return this.d.getKeys();
        }
        HashMap map2 = new HashMap(this.d.getKeys());
        int i2 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strSanitizeString = yf8.sanitizeString(entry.getKey(), 1024);
            if (map2.size() < 64 || map2.containsKey(strSanitizeString)) {
                map2.put(strSanitizeString, yf8.sanitizeString(entry.getValue(), 1024));
            } else {
                i2++;
            }
        }
        if (i2 > 0) {
            w59.getLogger().w("Ignored " + i2 + " keys when adding event specific keys. Maximum allowable: 1024");
        }
        return Collections.unmodifiableMap(map2);
    }

    public Map<String, String> getInternalKeys() {
        return this.e.getKeys();
    }

    public List<t33.f.d.e> getRolloutsState() {
        return this.f.getReportRolloutsState();
    }

    @l1b
    public String getUserId() {
        return this.g.getReference();
    }

    public boolean setCustomKey(String str, String str2) {
        return this.d.setKey(str, str2);
    }

    public void setCustomKeys(Map<String, String> map) {
        this.d.setKeys(map);
    }

    public boolean setInternalKey(String str, String str2) {
        return this.e.setKey(str, str2);
    }

    public void setNewSession(final String str) {
        synchronized (this.c) {
            this.c = str;
            final Map<String, String> keys = this.d.getKeys();
            final List<fsd> rolloutAssignmentList = this.f.getRolloutAssignmentList();
            this.b.b.submit(new Runnable() { // from class: m7h
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.a.lambda$setNewSession$0(str, keys, rolloutAssignmentList);
                }
            });
        }
    }

    public void setUserId(String str) {
        String strSanitizeString = yf8.sanitizeString(str, 1024);
        synchronized (this.g) {
            try {
                if (pc2.nullSafeEquals(strSanitizeString, this.g.getReference())) {
                    return;
                }
                this.g.set(strSanitizeString, true);
                this.b.b.submit(new Runnable() { // from class: n7h
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.a.serializeUserDataIfNeeded();
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @vn1
    public boolean updateRolloutsState(List<fsd> list) {
        synchronized (this.f) {
            try {
                if (!this.f.updateRolloutAssignmentList(list)) {
                    return false;
                }
                final List<fsd> rolloutAssignmentList = this.f.getRolloutAssignmentList();
                this.b.b.submit(new Runnable() { // from class: l7h
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.a.lambda$updateRolloutsState$1(rolloutAssignmentList);
                    }
                });
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Map<String, String> getCustomKeys() {
        return this.d.getKeys();
    }
}
