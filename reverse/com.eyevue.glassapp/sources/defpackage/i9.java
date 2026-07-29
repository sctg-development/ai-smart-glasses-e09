package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class i9 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final RelativeLayout a;

    @kya
    public final Button b;

    @kya
    public final Button c;

    @kya
    public final Button d;

    @kya
    public final FrameLayout e;

    @kya
    public final LinearLayout f;

    @kya
    public final RelativeLayout m;

    private i9(@kya RelativeLayout relativeLayout, @kya Button button, @kya Button button2, @kya Button button3, @kya FrameLayout frameLayout, @kya LinearLayout linearLayout, @kya RelativeLayout relativeLayout2, @kya TextView textView) {
        this.a = relativeLayout;
        this.b = button;
        this.c = button2;
        this.d = button3;
        this.e = frameLayout;
        this.f = linearLayout;
        this.m = relativeLayout2;
        this.C = textView;
    }

    @kya
    public static i9 bind(@kya View view) {
        int i = R.id.btn_ai_voice_note;
        Button button = (Button) view.findViewById(i);
        if (button != null) {
            i = R.id.btn_voice_note;
            Button button2 = (Button) view.findViewById(i);
            if (button2 != null) {
                i = R.id.btn_voice_note_ch;
                Button button3 = (Button) view.findViewById(i);
                if (button3 != null) {
                    i = R.id.fr_back;
                    FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                    if (frameLayout != null) {
                        i = R.id.ll_content;
                        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                        if (linearLayout != null) {
                            i = R.id.rl_title;
                            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                            if (relativeLayout != null) {
                                i = R.id.tv_title;
                                TextView textView = (TextView) view.findViewById(i);
                                if (textView != null) {
                                    return new i9((RelativeLayout) view, button, button2, button3, frameLayout, linearLayout, relativeLayout, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static i9 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static i9 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ai_voice_note_test, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
