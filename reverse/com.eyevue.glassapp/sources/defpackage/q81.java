package defpackage;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mylhyl.circledialog.a;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.TextParams;

/* JADX INFO: loaded from: classes5.dex */
public final class q81 extends AppCompatTextView {
    public DialogParams C;
    public TextParams F;
    public jlb H;

    public q81(Context context, DialogParams dialogParams, TextParams textParams, jlb jlbVar) {
        super(context);
        this.C = dialogParams;
        this.F = textParams;
        this.H = jlbVar;
        init();
    }

    private void init() {
        if (this.F == null) {
            TextParams textParams = new TextParams();
            this.F = textParams;
            textParams.c = 0;
            textParams.a = null;
        }
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        setGravity(this.F.m);
        setMovementMethod(ScrollingMovementMethod.getInstance());
        int i = this.F.d;
        if (i == 0) {
            i = this.C.H;
        }
        setBackgroundColor(i);
        setMinHeight(this.F.c);
        setTextColor(this.F.e);
        setTextSize(this.F.f);
        setText(this.F.b);
        setTypeface(getTypeface(), this.F.C);
        int[] iArr = this.F.a;
        if (iArr != null) {
            setPadding(a.dp2px(getContext(), iArr[0]), a.dp2px(getContext(), iArr[1]), a.dp2px(getContext(), iArr[2]), a.dp2px(getContext(), iArr[3]));
        }
        jlb jlbVar = this.H;
        if (jlbVar != null) {
            jlbVar.onCreateText(this);
        }
    }

    public void refreshText() {
        TextParams textParams = this.F;
        if (textParams != null) {
            setText(textParams.b);
        }
    }
}
