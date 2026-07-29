package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class o34 implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final EditText b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private o34(@kya FrameLayout frameLayout, @kya EditText editText, @kya ImageView imageView, @kya TextView textView, @kya TextView textView2, @kya TextView textView3) {
        this.a = frameLayout;
        this.b = editText;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
    }

    @kya
    public static o34 bind(@kya View view) {
        int i = R.id.edt_title;
        EditText editText = (EditText) view.findViewById(i);
        if (editText != null) {
            i = R.id.iv_delete;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R.id.tv_cancel;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = R.id.tv_sure;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = R.id.tv_title_tip;
                        TextView textView3 = (TextView) view.findViewById(i);
                        if (textView3 != null) {
                            return new o34((FrameLayout) view, editText, imageView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static o34 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static o34 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_center_edit_record, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
