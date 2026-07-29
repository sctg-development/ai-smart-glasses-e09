package defpackage;

import android.os.Bundle;
import androidx.mediarouter.media.f;

/* JADX INFO: loaded from: classes3.dex */
public final class d7a {
    public static final String c = "selector";
    public static final String d = "activeScan";
    public final Bundle a;
    public f b;

    public d7a(f fVar, boolean z) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = fVar;
        bundle.putBundle("selector", fVar.asBundle());
        bundle.putBoolean(d, z);
    }

    private void ensureSelector() {
        if (this.b == null) {
            f fVarFromBundle = f.fromBundle(this.a.getBundle("selector"));
            this.b = fVarFromBundle;
            if (fVarFromBundle == null) {
                this.b = f.d;
            }
        }
    }

    public static d7a fromBundle(Bundle bundle) {
        if (bundle != null) {
            return new d7a(bundle);
        }
        return null;
    }

    public Bundle asBundle() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d7a)) {
            return false;
        }
        d7a d7aVar = (d7a) obj;
        return getSelector().equals(d7aVar.getSelector()) && isActiveScan() == d7aVar.isActiveScan();
    }

    public f getSelector() {
        ensureSelector();
        return this.b;
    }

    public int hashCode() {
        return (getSelector().hashCode() ^ (isActiveScan() ? 1 : 0)) == true ? 1 : 0;
    }

    public boolean isActiveScan() {
        return this.a.getBoolean(d);
    }

    public boolean isValid() {
        ensureSelector();
        return this.b.isValid();
    }

    public String toString() {
        return "DiscoveryRequest{ selector=" + getSelector() + ", activeScan=" + isActiveScan() + ", isValid=" + isValid() + " }";
    }

    private d7a(Bundle bundle) {
        this.a = bundle;
    }
}
