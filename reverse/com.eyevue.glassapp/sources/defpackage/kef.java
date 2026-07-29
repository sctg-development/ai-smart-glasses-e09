package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes4.dex */
@nrf({"ViewConstructor"})
public class kef extends LinearLayout {

    @kya
    public ImageView.ScaleType C;
    public View.OnLongClickListener F;
    public boolean H;
    public final TextInputLayout a;
    public final TextView b;

    @l1b
    public CharSequence c;
    public final CheckableImageButton d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public int m;

    public kef(TextInputLayout textInputLayout, fdg fdgVar) {
        super(textInputLayout.getContext());
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.d = checkableImageButton;
        yd7.d(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.b = appCompatTextView;
        initStartIconView(fdgVar);
        initPrefixTextView(fdgVar);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void initPrefixTextView(fdg fdgVar) {
        this.b.setVisibility(8);
        this.b.setId(R.id.textinput_prefix_text);
        this.b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        vfh.setAccessibilityLiveRegion(this.b, 1);
        m(fdgVar.getResourceId(R.styleable.TextInputLayout_prefixTextAppearance, 0));
        if (fdgVar.hasValue(R.styleable.TextInputLayout_prefixTextColor)) {
            n(fdgVar.getColorStateList(R.styleable.TextInputLayout_prefixTextColor));
        }
        l(fdgVar.getText(R.styleable.TextInputLayout_prefixText));
    }

    private void initStartIconView(fdg fdgVar) {
        if (qp9.isFontScaleAtLeast1_3(getContext())) {
            sg9.setMarginEnd((ViewGroup.MarginLayoutParams) this.d.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (fdgVar.hasValue(R.styleable.TextInputLayout_startIconTint)) {
            this.e = qp9.getColorStateList(getContext(), fdgVar, R.styleable.TextInputLayout_startIconTint);
        }
        if (fdgVar.hasValue(R.styleable.TextInputLayout_startIconTintMode)) {
            this.f = jjh.parseTintMode(fdgVar.getInt(R.styleable.TextInputLayout_startIconTintMode, -1), null);
        }
        if (fdgVar.hasValue(R.styleable.TextInputLayout_startIconDrawable)) {
            q(fdgVar.getDrawable(R.styleable.TextInputLayout_startIconDrawable));
            if (fdgVar.hasValue(R.styleable.TextInputLayout_startIconContentDescription)) {
                p(fdgVar.getText(R.styleable.TextInputLayout_startIconContentDescription));
            }
            o(fdgVar.getBoolean(R.styleable.TextInputLayout_startIconCheckable, true));
        }
        r(fdgVar.getDimensionPixelSize(R.styleable.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size)));
        if (fdgVar.hasValue(R.styleable.TextInputLayout_startIconScaleType)) {
            s(yd7.b(fdgVar.getInt(R.styleable.TextInputLayout_startIconScaleType, -1)));
        }
    }

    private void updateVisibility() {
        int i = (this.c == null || this.H) ? 8 : 0;
        setVisibility((this.d.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.b.setVisibility(i);
        this.a.o();
    }

    @l1b
    public CharSequence a() {
        return this.c;
    }

    @l1b
    public ColorStateList b() {
        return this.b.getTextColors();
    }

    @kya
    public TextView c() {
        return this.b;
    }

    @l1b
    public CharSequence d() {
        return this.d.getContentDescription();
    }

    @l1b
    public Drawable e() {
        return this.d.getDrawable();
    }

    public int f() {
        return this.m;
    }

    @kya
    public ImageView.ScaleType g() {
        return this.C;
    }

    public boolean h() {
        return this.d.isCheckable();
    }

    public boolean i() {
        return this.d.getVisibility() == 0;
    }

    public void j(boolean z) {
        this.H = z;
        updateVisibility();
    }

    public void k() {
        yd7.c(this.a, this.d, this.e);
    }

    public void l(@l1b CharSequence charSequence) {
        this.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.b.setText(charSequence);
        updateVisibility();
    }

    public void m(@qnf int i) {
        j7g.setTextAppearance(this.b, i);
    }

    public void n(@kya ColorStateList colorStateList) {
        this.b.setTextColor(colorStateList);
    }

    public void o(boolean z) {
        this.d.setCheckable(z);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        x();
    }

    public void p(@l1b CharSequence charSequence) {
        if (d() != charSequence) {
            this.d.setContentDescription(charSequence);
        }
    }

    public void q(@l1b Drawable drawable) {
        this.d.setImageDrawable(drawable);
        if (drawable != null) {
            yd7.a(this.a, this.d, this.e, this.f);
            v(true);
            k();
        } else {
            v(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            p(null);
        }
    }

    public void r(@v1d int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != this.m) {
            this.m = i;
            yd7.e(this.d, i);
        }
    }

    public void s(@kya ImageView.ScaleType scaleType) {
        this.C = scaleType;
        yd7.h(this.d, scaleType);
    }

    public void setStartIconOnClickListener(@l1b View.OnClickListener onClickListener) {
        yd7.f(this.d, onClickListener, this.F);
    }

    public void setStartIconOnLongClickListener(@l1b View.OnLongClickListener onLongClickListener) {
        this.F = onLongClickListener;
        yd7.g(this.d, onLongClickListener);
    }

    public void t(@l1b ColorStateList colorStateList) {
        if (this.e != colorStateList) {
            this.e = colorStateList;
            yd7.a(this.a, this.d, colorStateList, this.f);
        }
    }

    public void u(@l1b PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            yd7.a(this.a, this.d, this.e, mode);
        }
    }

    public void v(boolean z) {
        if (i() != z) {
            this.d.setVisibility(z ? 0 : 8);
            x();
            updateVisibility();
        }
    }

    public void w(@kya i7 i7Var) {
        if (this.b.getVisibility() != 0) {
            i7Var.setTraversalAfter(this.d);
        } else {
            i7Var.setLabelFor(this.b);
            i7Var.setTraversalAfter(this.b);
        }
    }

    public void x() {
        EditText editText = this.a.d;
        if (editText == null) {
            return;
        }
        vfh.setPaddingRelative(this.b, i() ? 0 : vfh.getPaddingStart(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }
}
