package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class klg implements qfh {

    @kya
    public final TextView C;

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private klg(@kya LinearLayout rootView, @kya LinearLayout itemContainer, @kya ImageView ivLoading, @kya ImageView ivRecordShare, @kya ImageView ivSelect, @kya TextView tvRecordingDate, @kya TextView tvRecordingName, @kya TextView tvRecordingTime) {
        this.a = rootView;
        this.b = itemContainer;
        this.c = ivLoading;
        this.d = ivRecordShare;
        this.e = ivSelect;
        this.f = tvRecordingDate;
        this.m = tvRecordingName;
        this.C = tvRecordingTime;
    }

    @kya
    public static klg bind(@kya View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        int i = R.id.iv_loading;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.iv_record_share;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.iv_select;
                ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.tvRecordingDate;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tvRecordingName;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.tvRecordingTime;
                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                return new klg(linearLayout, linearLayout, imageView, imageView2, imageView3, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static klg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static klg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_machine_record_item, parent, false);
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
