package defpackage;

import android.R;
import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.InputParams;
import com.mylhyl.circledialog.params.SubTitleParams;
import com.mylhyl.circledialog.params.TitleParams;

/* JADX INFO: loaded from: classes5.dex */
public final class l81 extends RelativeLayout implements qr7 {
    public TextView C;
    public DialogParams a;
    public TitleParams b;
    public SubTitleParams c;
    public InputParams d;
    public cmb e;
    public glb f;
    public EditText m;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            l81.this.m.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (l81.this.d.b > l81.this.m.getMeasuredHeight()) {
                l81.this.m.setHeight(com.mylhyl.circledialog.a.dp2px(l81.this.getContext(), l81.this.d.b));
            }
        }
    }

    public l81(Context context, DialogParams dialogParams, TitleParams titleParams, SubTitleParams subTitleParams, InputParams inputParams, cmb cmbVar, glb glbVar) {
        super(context);
        this.a = dialogParams;
        this.b = titleParams;
        this.c = subTitleParams;
        this.d = inputParams;
        this.e = cmbVar;
        this.f = glbVar;
        init();
    }

    private void createCounter() {
        if (this.d.Z > 0) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(7, R.id.input);
            layoutParams.addRule(8, R.id.input);
            if (this.d.g1 != null) {
                layoutParams.setMargins(0, 0, com.mylhyl.circledialog.a.dp2px(getContext(), this.d.g1[0]), com.mylhyl.circledialog.a.dp2px(getContext(), this.d.g1[1]));
            }
            TextView textView = new TextView(getContext());
            this.C = textView;
            textView.setTextSize(ox1.x);
            this.C.setTextColor(this.d.h1);
            InputParams inputParams = this.d;
            if (inputParams.k1) {
                EditText editText = this.m;
                editText.addTextChangedListener(new zq9(inputParams.Z, editText, this.C, this.e));
            } else {
                EditText editText2 = this.m;
                editText2.addTextChangedListener(new br9(inputParams.Z, editText2, this.C, this.e));
            }
            addView(this.C, layoutParams);
        }
    }

    private void createInput() {
        EditText editText = new EditText(getContext());
        this.m = editText;
        editText.setId(R.id.input);
        int i = this.d.M;
        if (i != 0) {
            this.m.setInputType(i);
        }
        this.m.setHint(this.d.c);
        this.m.setHintTextColor(this.d.d);
        this.m.setTextSize(this.d.H);
        this.m.setTextColor(this.d.L);
        this.m.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        this.m.setGravity(this.d.N);
        if (!TextUtils.isEmpty(this.d.Q)) {
            this.m.setText(this.d.Q);
            this.m.setSelection(this.d.Q.length());
        }
        int i2 = this.d.e;
        if (i2 == 0) {
            int iDp2px = com.mylhyl.circledialog.a.dp2px(getContext(), this.d.f);
            EditText editText2 = this.m;
            InputParams inputParams = this.d;
            editText2.setBackground(new wq7(iDp2px, inputParams.m, inputParams.C));
        } else {
            this.m.setBackgroundResource(i2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int[] iArr = this.d.a;
        if (iArr != null) {
            layoutParams.setMargins(com.mylhyl.circledialog.a.dp2px(getContext(), iArr[0]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[1]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[2]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[3]));
        }
        int[] iArr2 = this.d.X;
        if (iArr2 != null) {
            this.m.setPadding(com.mylhyl.circledialog.a.dp2px(getContext(), iArr2[0]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr2[1]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr2[2]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr2[3]));
        }
        EditText editText3 = this.m;
        editText3.setTypeface(editText3.getTypeface(), this.d.Y);
        addView(this.m, layoutParams);
    }

    private void init() {
        int i;
        TitleParams titleParams = this.b;
        if (titleParams == null) {
            SubTitleParams subTitleParams = this.c;
            i = subTitleParams == null ? ox1.b[1] : subTitleParams.b[1];
        } else {
            i = titleParams.b[1];
        }
        setPadding(0, com.mylhyl.circledialog.a.dp2px(getContext(), i), 0, 0);
        int i2 = this.d.F;
        if (i2 == 0) {
            i2 = this.a.H;
        }
        setBackgroundColor(i2);
        createInput();
        createCounter();
        if (this.d.j1) {
            this.m.setFilters(new InputFilter[]{new uq4()});
        }
        glb glbVar = this.f;
        if (glbVar != null) {
            glbVar.onCreateText(this, this.m, this.C);
        }
    }

    @Override // defpackage.qr7
    public EditText getInput() {
        return this.m;
    }

    @Override // defpackage.qr7
    public View getView() {
        return this;
    }
}
