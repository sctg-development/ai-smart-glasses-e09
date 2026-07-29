package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class o54 implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final ProgressBar b;

    private o54(@kya ConstraintLayout rootView, @kya ProgressBar pbWaiting) {
        this.a = rootView;
        this.b = pbWaiting;
    }

    @kya
    public static o54 bind(@kya View rootView) {
        int i = R.id.pb_waiting;
        ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
        if (progressBar != null) {
            return new o54((ConstraintLayout) rootView, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static o54 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static o54 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_waiting, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
