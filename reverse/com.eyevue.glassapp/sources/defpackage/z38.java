package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class z38 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final View b;

    private z38(@kya LinearLayout rootView, @kya View itemPosition) {
        this.a = rootView;
        this.b = itemPosition;
    }

    @kya
    public static z38 bind(@kya View rootView) {
        int i = R.id.item_position;
        View viewFindChildViewById = sfh.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            return new z38((LinearLayout) rootView, viewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static z38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static z38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_vp_position, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
