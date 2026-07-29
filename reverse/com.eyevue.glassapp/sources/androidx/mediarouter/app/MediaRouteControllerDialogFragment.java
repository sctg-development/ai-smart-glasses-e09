package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.mediarouter.media.f;
import defpackage.fpd;

/* JADX INFO: loaded from: classes3.dex */
public class MediaRouteControllerDialogFragment extends DialogFragment {
    public static final String d = "selector";
    public boolean a = false;
    public Dialog b;
    public f c;

    public MediaRouteControllerDialogFragment() {
        setCancelable(true);
    }

    private void ensureRouteSelector() {
        if (this.c == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.c = f.fromBundle(arguments.getBundle("selector"));
            }
            if (this.c == null) {
                this.c = f.d;
            }
        }
    }

    public void a(boolean z) {
        if (this.b != null) {
            throw new IllegalStateException("This must be called before creating dialog");
        }
        this.a = z;
    }

    @fpd({fpd.a.LIBRARY})
    public f getRouteSelector() {
        ensureRouteSelector();
        return this.c;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Dialog dialog = this.b;
        if (dialog != null) {
            if (this.a) {
                ((b) dialog).h();
            } else {
                ((a) dialog).u();
            }
        }
    }

    public a onCreateControllerDialog(Context context, Bundle bundle) {
        return new a(context);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.a) {
            b bVarOnCreateDynamicControllerDialog = onCreateDynamicControllerDialog(getContext());
            this.b = bVarOnCreateDynamicControllerDialog;
            bVarOnCreateDynamicControllerDialog.setRouteSelector(this.c);
        } else {
            this.b = onCreateControllerDialog(getContext(), bundle);
        }
        return this.b;
    }

    @fpd({fpd.a.LIBRARY})
    public b onCreateDynamicControllerDialog(Context context) {
        return new b(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.b;
        if (dialog == null || this.a) {
            return;
        }
        ((a) dialog).f(false);
    }

    @fpd({fpd.a.LIBRARY})
    public void setRouteSelector(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        ensureRouteSelector();
        if (this.c.equals(fVar)) {
            return;
        }
        this.c = fVar;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBundle("selector", fVar.asBundle());
        setArguments(arguments);
        Dialog dialog = this.b;
        if (dialog == null || !this.a) {
            return;
        }
        ((b) dialog).setRouteSelector(fVar);
    }
}
