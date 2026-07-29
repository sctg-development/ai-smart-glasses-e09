package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.mediarouter.media.f;
import defpackage.a7a;
import defpackage.e7a;
import defpackage.fpd;

/* JADX INFO: loaded from: classes3.dex */
public class MediaRouteChooserDialogFragment extends DialogFragment {
    public static final String d = "selector";
    public boolean a = false;
    public Dialog b;
    public f c;

    public MediaRouteChooserDialogFragment() {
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

    public f getRouteSelector() {
        ensureRouteSelector();
        return this.c;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Dialog dialog = this.b;
        if (dialog == null) {
            return;
        }
        if (this.a) {
            ((e7a) dialog).c();
        } else {
            ((a7a) dialog).c();
        }
    }

    public a7a onCreateChooserDialog(Context context, Bundle bundle) {
        return new a7a(context);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.a) {
            e7a e7aVarOnCreateDynamicChooserDialog = onCreateDynamicChooserDialog(getContext());
            this.b = e7aVarOnCreateDynamicChooserDialog;
            e7aVarOnCreateDynamicChooserDialog.setRouteSelector(getRouteSelector());
        } else {
            a7a a7aVarOnCreateChooserDialog = onCreateChooserDialog(getContext(), bundle);
            this.b = a7aVarOnCreateChooserDialog;
            a7aVarOnCreateChooserDialog.setRouteSelector(getRouteSelector());
        }
        return this.b;
    }

    @fpd({fpd.a.LIBRARY})
    public e7a onCreateDynamicChooserDialog(Context context) {
        return new e7a(context);
    }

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
        if (dialog != null) {
            if (this.a) {
                ((e7a) dialog).setRouteSelector(fVar);
            } else {
                ((a7a) dialog).setRouteSelector(fVar);
            }
        }
    }
}
