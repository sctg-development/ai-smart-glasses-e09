package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class v34 implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final RecyclerView c;

    @kya
    public final TextView d;

    private v34(@kya ConstraintLayout rootView, @kya ImageView ivClose, @kya RecyclerView rvDeviceList, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = ivClose;
        this.c = rvDeviceList;
        this.d = tvTitle;
    }

    @kya
    public static v34 bind(@kya View rootView) {
        int i = R.id.iv_close;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.rv_device_list;
            RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.tv_title;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    return new v34((ConstraintLayout) rootView, imageView, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static v34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static v34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_device_list, parent, false);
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
