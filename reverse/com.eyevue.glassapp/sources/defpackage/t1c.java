package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R;
import com.google.android.material.textfield.a;

/* JADX INFO: loaded from: classes4.dex */
public class t1c extends st4 {
    public int e;

    @l1b
    public EditText f;
    public final View.OnClickListener g;

    public t1c(@kya a aVar, @ui4 int i) {
        super(aVar);
        this.e = R.drawable.design_password_eye;
        this.g = new View.OnClickListener() { // from class: s1c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$new$0(view);
            }
        };
        if (i != 0) {
            this.e = i;
        }
    }

    private boolean hasPasswordTransformation() {
        EditText editText = this.f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean isInputTypePassword(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        EditText editText = this.f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (hasPasswordTransformation()) {
            this.f.setTransformationMethod(null);
        } else {
            this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            this.f.setSelection(selectionEnd);
        }
        m();
    }

    @Override // defpackage.st4
    public void a(CharSequence charSequence, int i, int i2, int i3) {
        m();
    }

    @Override // defpackage.st4
    @tkf
    public int b() {
        return R.string.password_toggle_content_description;
    }

    @Override // defpackage.st4
    @ui4
    public int c() {
        return this.e;
    }

    @Override // defpackage.st4
    public View.OnClickListener e() {
        return this.g;
    }

    @Override // defpackage.st4
    public boolean j() {
        return true;
    }

    @Override // defpackage.st4
    public boolean k() {
        return !hasPasswordTransformation();
    }

    @Override // defpackage.st4
    public void n() {
        if (isInputTypePassword(this.f)) {
            this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // defpackage.st4
    public void onEditTextAttached(@l1b EditText editText) {
        this.f = editText;
        m();
    }

    @Override // defpackage.st4
    public void p() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
