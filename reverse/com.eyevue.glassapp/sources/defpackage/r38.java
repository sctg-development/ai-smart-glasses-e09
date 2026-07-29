package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class r38 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final ConstraintLayout a;

    @kya
    public final Button b;

    @kya
    public final Group c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private r38(@kya ConstraintLayout rootView, @kya Button btnDownload, @kya Group groupStatus, @kya TextView tvName, @kya TextView tvProgress, @kya TextView tvRedownload, @kya TextView tvSize, @kya TextView tvStatus) {
        this.a = rootView;
        this.b = btnDownload;
        this.c = groupStatus;
        this.d = tvName;
        this.e = tvProgress;
        this.f = tvRedownload;
        this.m = tvSize;
        this.C = tvStatus;
    }

    @kya
    public static r38 bind(@kya View rootView) {
        int i = R.id.btn_download;
        Button button = (Button) sfh.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.group_status;
            Group group = (Group) sfh.findChildViewById(rootView, i);
            if (group != null) {
                i = R.id.tv_name;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_progress;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_redownload;
                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_size;
                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_status;
                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    return new r38((ConstraintLayout) rootView, button, group, textView, textView2, textView3, textView4, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static r38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static r38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_offline_language_pack, parent, false);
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
