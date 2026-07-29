package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class m54 implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final RecyclerView b;

    @kya
    public final TextView c;

    @kya
    public final View d;

    private m54(@kya ConstraintLayout rootView, @kya RecyclerView rvVoiceModeList, @kya TextView tvVoiceModeListSure, @kya View viewVoiceModeListLine) {
        this.a = rootView;
        this.b = rvVoiceModeList;
        this.c = tvVoiceModeListSure;
        this.d = viewVoiceModeListLine;
    }

    @kya
    public static m54 bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.rv_voice_mode_list;
        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.tv_voice_mode_list_sure;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_voice_mode_list_line))) != null) {
                return new m54((ConstraintLayout) rootView, recyclerView, textView, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static m54 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static m54 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_voice_mode_list, parent, false);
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
