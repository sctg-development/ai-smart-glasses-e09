package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.app.d;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class ui9 extends d.a {

    @qb0
    public static final int e = R.attr.alertDialogStyle;

    @qnf
    public static final int f = R.style.MaterialAlertDialog_MaterialComponents;

    @qb0
    public static final int g = R.attr.materialAlertDialogTheme;

    @l1b
    public Drawable c;

    @kya
    @a64
    public final Rect d;

    public ui9(@kya Context context) {
        this(context, 0);
    }

    private static Context createMaterialAlertDialogThemedContext(@kya Context context) {
        int materialAlertDialogThemeOverlay = getMaterialAlertDialogThemeOverlay(context);
        Context contextWrap = wp9.wrap(context, null, e, f);
        return materialAlertDialogThemeOverlay == 0 ? contextWrap : new cy2(contextWrap, materialAlertDialogThemeOverlay);
    }

    private static int getMaterialAlertDialogThemeOverlay(@kya Context context) {
        TypedValue typedValueResolve = xi9.resolve(context, g);
        if (typedValueResolve == null) {
            return 0;
        }
        return typedValueResolve.data;
    }

    private static int getOverridingThemeResId(@kya Context context, int i) {
        return i == 0 ? getMaterialAlertDialogThemeOverlay(context) : i;
    }

    @Override // androidx.appcompat.app.d.a
    @kya
    public d create() {
        d dVarCreate = super.create();
        Window window = dVarCreate.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.c;
        if (drawable instanceof rp9) {
            ((rp9) drawable).setElevation(vfh.getElevation(decorView));
        }
        window.setBackgroundDrawable(ij9.insetDrawable(this.c, this.d));
        decorView.setOnTouchListener(new xr7(dVarCreate, this.d));
        return dVarCreate;
    }

    @l1b
    public Drawable getBackground() {
        return this.c;
    }

    @vn1
    @kya
    public ui9 setBackground(@l1b Drawable drawable) {
        this.c = drawable;
        return this;
    }

    @vn1
    @kya
    public ui9 setBackgroundInsetBottom(@v1d int i) {
        this.d.bottom = i;
        return this;
    }

    @vn1
    @kya
    public ui9 setBackgroundInsetEnd(@v1d int i) {
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.d.left = i;
        } else {
            this.d.right = i;
        }
        return this;
    }

    @vn1
    @kya
    public ui9 setBackgroundInsetStart(@v1d int i) {
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.d.right = i;
        } else {
            this.d.left = i;
        }
        return this;
    }

    @vn1
    @kya
    public ui9 setBackgroundInsetTop(@v1d int i) {
        this.d.top = i;
        return this;
    }

    public ui9(@kya Context context, int i) {
        super(createMaterialAlertDialogThemedContext(context), getOverridingThemeResId(context, i));
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        int i2 = e;
        int i3 = f;
        this.d = ij9.getDialogBackgroundInsets(context2, i2, i3);
        int color = ej9.getColor(context2, R.attr.colorSurface, getClass().getCanonicalName());
        rp9 rp9Var = new rp9(context2, null, i2, i3);
        rp9Var.initializeElevationOverlay(context2);
        rp9Var.setFillColor(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                rp9Var.setCornerSize(dimension);
            }
        }
        this.c = rp9Var;
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setAdapter(@l1b ListAdapter listAdapter, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setAdapter(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setCancelable(boolean z) {
        return (ui9) super.setCancelable(z);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setCursor(@l1b Cursor cursor, @l1b DialogInterface.OnClickListener onClickListener, @kya String str) {
        return (ui9) super.setCursor(cursor, onClickListener, str);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setCustomTitle(@l1b View view) {
        return (ui9) super.setCustomTitle(view);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setIconAttribute(@qb0 int i) {
        return (ui9) super.setIconAttribute(i);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setNegativeButtonIcon(@l1b Drawable drawable) {
        return (ui9) super.setNegativeButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setNeutralButtonIcon(@l1b Drawable drawable) {
        return (ui9) super.setNeutralButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setOnCancelListener(@l1b DialogInterface.OnCancelListener onCancelListener) {
        return (ui9) super.setOnCancelListener(onCancelListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setOnDismissListener(@l1b DialogInterface.OnDismissListener onDismissListener) {
        return (ui9) super.setOnDismissListener(onDismissListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setOnItemSelectedListener(@l1b AdapterView.OnItemSelectedListener onItemSelectedListener) {
        return (ui9) super.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setOnKeyListener(@l1b DialogInterface.OnKeyListener onKeyListener) {
        return (ui9) super.setOnKeyListener(onKeyListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setPositiveButtonIcon(@l1b Drawable drawable) {
        return (ui9) super.setPositiveButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setIcon(@ui4 int i) {
        return (ui9) super.setIcon(i);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setItems(@z60 int i, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setItems(i, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setMessage(@tkf int i) {
        return (ui9) super.setMessage(i);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setNegativeButton(@tkf int i, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setNegativeButton(i, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setNeutralButton(@tkf int i, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setNeutralButton(i, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setPositiveButton(@tkf int i, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setPositiveButton(i, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setTitle(@tkf int i) {
        return (ui9) super.setTitle(i);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setView(int i) {
        return (ui9) super.setView(i);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setIcon(@l1b Drawable drawable) {
        return (ui9) super.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setItems(@l1b CharSequence[] charSequenceArr, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setItems(charSequenceArr, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setMessage(@l1b CharSequence charSequence) {
        return (ui9) super.setMessage(charSequence);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setMultiChoiceItems(@z60 int i, @l1b boolean[] zArr, @l1b DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (ui9) super.setMultiChoiceItems(i, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setNegativeButton(@l1b CharSequence charSequence, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setNegativeButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setNeutralButton(@l1b CharSequence charSequence, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setNeutralButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setPositiveButton(@l1b CharSequence charSequence, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setPositiveButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setTitle(@l1b CharSequence charSequence) {
        return (ui9) super.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setView(@l1b View view) {
        return (ui9) super.setView(view);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setMultiChoiceItems(@l1b CharSequence[] charSequenceArr, @l1b boolean[] zArr, @l1b DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (ui9) super.setMultiChoiceItems(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setSingleChoiceItems(@z60 int i, int i2, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setSingleChoiceItems(i, i2, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setMultiChoiceItems(@l1b Cursor cursor, @kya String str, @kya String str2, @l1b DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (ui9) super.setMultiChoiceItems(cursor, str, str2, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setSingleChoiceItems(@l1b Cursor cursor, int i, @kya String str, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setSingleChoiceItems(cursor, i, str, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setSingleChoiceItems(@l1b CharSequence[] charSequenceArr, int i, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setSingleChoiceItems(charSequenceArr, i, onClickListener);
    }

    @Override // androidx.appcompat.app.d.a
    @vn1
    @kya
    public ui9 setSingleChoiceItems(@l1b ListAdapter listAdapter, int i, @l1b DialogInterface.OnClickListener onClickListener) {
        return (ui9) super.setSingleChoiceItems(listAdapter, i, onClickListener);
    }
}
