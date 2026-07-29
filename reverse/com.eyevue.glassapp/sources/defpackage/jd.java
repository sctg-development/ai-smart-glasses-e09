package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import com.watchfun.transcommon.widget.BottomEditView;

/* JADX INFO: loaded from: classes6.dex */
public final class jd implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final BottomEditView b;

    @kya
    public final ImageView c;

    @kya
    public final RecyclerView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final TextView f;

    private jd(@kya RelativeLayout rootView, @kya BottomEditView bottomEditView, @kya ImageView frBack, @kya RecyclerView rcRecord, @kya RelativeLayout rlTitle, @kya TextView tvEdit) {
        this.a = rootView;
        this.b = bottomEditView;
        this.c = frBack;
        this.d = rcRecord;
        this.e = rlTitle;
        this.f = tvEdit;
    }

    @kya
    public static jd bind(@kya View rootView) {
        int i = R.id.bottomEditView;
        BottomEditView bottomEditView = (BottomEditView) sfh.findChildViewById(rootView, i);
        if (bottomEditView != null) {
            i = R.id.fr_back;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.rc_record;
                RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.rl_title;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.tv_edit;
                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new jd((RelativeLayout) rootView, bottomEditView, imageView, recyclerView, relativeLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static jd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static jd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_trans_machine_record, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
