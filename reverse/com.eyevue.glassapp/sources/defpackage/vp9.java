package defpackage;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP, fpd.a.TESTS})
public class vp9 extends DatePickerDialog {

    @qb0
    public static final int c = 16843612;

    @qnf
    public static final int d = R.style.MaterialAlertDialog_MaterialComponents_Picker_Date_Spinner;

    @kya
    public final Drawable a;

    @kya
    public final Rect b;

    public vp9(@kya Context context) {
        this(context, 0);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(this.a);
        getWindow().getDecorView().setOnTouchListener(new xr7(this, this.b));
    }

    public vp9(@kya Context context, int i) {
        this(context, i, null, -1, -1, -1);
    }

    public vp9(@kya Context context, @l1b DatePickerDialog.OnDateSetListener onDateSetListener, int i, int i2, int i3) {
        this(context, 0, onDateSetListener, i, i2, i3);
    }

    public vp9(@kya Context context, int i, @l1b DatePickerDialog.OnDateSetListener onDateSetListener, int i2, int i3, int i4) {
        super(context, i, onDateSetListener, i2, i3, i4);
        Context context2 = getContext();
        int iResolveOrThrow = xi9.resolveOrThrow(getContext(), R.attr.colorSurface, getClass().getCanonicalName());
        int i5 = d;
        rp9 rp9Var = new rp9(context2, null, 16843612, i5);
        rp9Var.setFillColor(ColorStateList.valueOf(iResolveOrThrow));
        Rect dialogBackgroundInsets = ij9.getDialogBackgroundInsets(context2, 16843612, i5);
        this.b = dialogBackgroundInsets;
        this.a = ij9.insetDrawable(rp9Var, dialogBackgroundInsets);
    }
}
