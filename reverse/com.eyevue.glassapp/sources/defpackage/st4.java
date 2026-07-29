package defpackage;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textfield.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class st4 {
    public final TextInputLayout a;
    public final a b;
    public final Context c;
    public final CheckableImageButton d;

    public st4(@kya a aVar) {
        this.a = aVar.a;
        this.b = aVar;
        this.c = aVar.getContext();
        this.d = aVar.p();
    }

    public void a(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void afterEditTextChanged(Editable editable) {
    }

    @tkf
    public int b() {
        return 0;
    }

    @ui4
    public int c() {
        return 0;
    }

    public View.OnFocusChangeListener d() {
        return null;
    }

    public View.OnClickListener e() {
        return null;
    }

    public View.OnFocusChangeListener f() {
        return null;
    }

    public boolean g(int i) {
        return true;
    }

    public j6.e getTouchExplorationStateChangeListener() {
        return null;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return false;
    }

    public void l(boolean z) {
    }

    public final void m() {
        this.b.G(false);
    }

    public void n() {
    }

    public boolean o() {
        return false;
    }

    public void onEditTextAttached(@l1b EditText editText) {
    }

    public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
    }

    public void onPopulateAccessibilityEvent(View view, @kya AccessibilityEvent accessibilityEvent) {
    }

    public void p() {
    }
}
