package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class z9 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ToolBar b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private z9(@kya LinearLayout rootView, @kya ToolBar toolbar, @kya TextView tvHuawei, @kya TextView tvOppo, @kya TextView tvSamsung, @kya TextView tvVivo, @kya TextView tvXiaomi) {
        this.a = rootView;
        this.b = toolbar;
        this.c = tvHuawei;
        this.d = tvOppo;
        this.e = tvSamsung;
        this.f = tvVivo;
        this.m = tvXiaomi;
    }

    @kya
    public static z9 bind(@kya View rootView) {
        int i = R.id.toolbar;
        ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
        if (toolBar != null) {
            i = R.id.tv_huawei;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_oppo;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_samsung;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_vivo;
                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tv_xiaomi;
                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                return new z9((LinearLayout) rootView, toolBar, textView, textView2, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static z9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static z9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_back_phone_list, parent, false);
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
