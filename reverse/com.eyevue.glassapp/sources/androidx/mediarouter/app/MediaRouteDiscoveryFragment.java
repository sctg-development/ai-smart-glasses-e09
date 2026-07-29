package androidx.mediarouter.app;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.mediarouter.media.f;
import androidx.mediarouter.media.g;
import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
public class MediaRouteDiscoveryFragment extends Fragment {
    public static final String d = "selector";
    public g a;
    public f b;
    public g.b c;

    public class a extends g.b {
        public a() {
        }
    }

    private void ensureRouteSelector() {
        if (this.b == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = f.fromBundle(arguments.getBundle("selector"));
            }
            if (this.b == null) {
                this.b = f.d;
            }
        }
    }

    private void ensureRouter() {
        if (this.a == null) {
            this.a = g.getInstance(getContext());
        }
    }

    public g getMediaRouter() {
        ensureRouter();
        return this.a;
    }

    public f getRouteSelector() {
        ensureRouteSelector();
        return this.b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        ensureRouteSelector();
        ensureRouter();
        g.b bVarOnCreateCallback = onCreateCallback();
        this.c = bVarOnCreateCallback;
        if (bVarOnCreateCallback != null) {
            this.a.addCallback(this.b, bVarOnCreateCallback, 0);
        }
    }

    public g.b onCreateCallback() {
        return new a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        g.b bVar = this.c;
        if (bVar != null) {
            this.a.removeCallback(bVar);
        }
        super.onDestroy();
    }

    public int onPrepareCallbackFlags() {
        return 4;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        g.b bVar = this.c;
        if (bVar != null) {
            this.a.addCallback(this.b, bVar, onPrepareCallbackFlags());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        g.b bVar = this.c;
        if (bVar != null) {
            this.a.addCallback(this.b, bVar, 0);
        }
        super.onStop();
    }

    public void setRouteSelector(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        ensureRouteSelector();
        if (this.b.equals(fVar)) {
            return;
        }
        this.b = fVar;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBundle("selector", fVar.asBundle());
        setArguments(arguments);
        g.b bVar = this.c;
        if (bVar != null) {
            this.a.removeCallback(bVar);
            this.a.addCallback(this.b, this.c, onPrepareCallbackFlags());
        }
    }
}
