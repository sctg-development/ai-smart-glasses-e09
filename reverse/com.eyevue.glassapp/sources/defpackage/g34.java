package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class g34 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final RecyclerView b;

    private g34(@kya LinearLayout rootView, @kya RecyclerView rvRepeatSetting) {
        this.a = rootView;
        this.b = rvRepeatSetting;
    }

    @kya
    public static g34 bind(@kya View rootView) {
        int i = R.id.rv_repeat_setting;
        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
        if (recyclerView != null) {
            return new g34((LinearLayout) rootView, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static g34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static g34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_alarm_repeat_setting, parent, false);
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
