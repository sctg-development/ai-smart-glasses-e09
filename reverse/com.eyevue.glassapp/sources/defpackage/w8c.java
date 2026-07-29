package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.permissionx.guolindev.R;

/* JADX INFO: loaded from: classes5.dex */
public final class w8c implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    @kya
    public final Button c;

    @kya
    public final LinearLayout d;

    @kya
    public final LinearLayout e;

    @kya
    public final Button f;

    @kya
    public final LinearLayout m;

    private w8c(@kya LinearLayout linearLayout, @kya TextView textView, @kya Button button, @kya LinearLayout linearLayout2, @kya LinearLayout linearLayout3, @kya Button button2, @kya LinearLayout linearLayout4) {
        this.a = linearLayout;
        this.b = textView;
        this.c = button;
        this.d = linearLayout2;
        this.e = linearLayout3;
        this.f = button2;
        this.m = linearLayout4;
    }

    @kya
    public static w8c bind(@kya View view) {
        int i = R.id.messageText;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.negativeBtn;
            Button button = (Button) view.findViewById(i);
            if (button != null) {
                i = R.id.negativeLayout;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null) {
                    i = R.id.permissionsLayout;
                    LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                    if (linearLayout2 != null) {
                        i = R.id.positiveBtn;
                        Button button2 = (Button) view.findViewById(i);
                        if (button2 != null) {
                            i = R.id.positiveLayout;
                            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                            if (linearLayout3 != null) {
                                return new w8c((LinearLayout) view, textView, button, linearLayout, linearLayout2, button2, linearLayout3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static w8c inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static w8c inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.permissionx_default_dialog_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
