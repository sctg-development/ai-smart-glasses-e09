package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.awb;
import defpackage.do4;
import defpackage.fpd;
import defpackage.g6;
import defpackage.i7;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.op9;
import defpackage.pkb;
import defpackage.qnf;
import defpackage.r20;
import defpackage.rp9;
import defpackage.s7h;
import defpackage.snb;
import defpackage.tkf;
import defpackage.vfh;
import defpackage.vn1;
import defpackage.vth;
import defpackage.xi9;
import defpackage.xr7;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class MaterialDatePicker<S> extends DialogFragment {
    public static final Object A1 = "CONFIRM_BUTTON_TAG";
    public static final Object B1 = "CANCEL_BUTTON_TAG";
    public static final Object C1 = "TOGGLE_BUTTON_TAG";
    public static final int D1 = 0;
    public static final int E1 = 1;
    public static final String p1 = "OVERRIDE_THEME_RES_ID";
    public static final String q1 = "DATE_SELECTOR_KEY";
    public static final String r1 = "CALENDAR_CONSTRAINTS_KEY";
    public static final String s1 = "DAY_VIEW_DECORATOR_KEY";
    public static final String t1 = "TITLE_TEXT_RES_ID_KEY";
    public static final String u1 = "TITLE_TEXT_KEY";
    public static final String v1 = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
    public static final String w1 = "POSITIVE_BUTTON_TEXT_KEY";
    public static final String x1 = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
    public static final String y1 = "NEGATIVE_BUTTON_TEXT_KEY";
    public static final String z1 = "INPUT_MODE_KEY";

    @l1b
    public CalendarConstraints C;

    @l1b
    public DayViewDecorator F;
    public MaterialCalendar<S> H;

    @tkf
    public int L;
    public CharSequence M;
    public boolean N;
    public int Q;

    @tkf
    public int X;
    public CharSequence Y;

    @tkf
    public int Z;
    public final LinkedHashSet<op9<? super S>> a = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> b = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnCancelListener> c = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> d = new LinkedHashSet<>();

    @qnf
    public int e;

    @l1b
    public DateSelector<S> f;
    public CharSequence g1;
    public TextView h1;
    public TextView i1;
    public CheckableImageButton j1;

    @l1b
    public rp9 k1;
    public Button l1;
    public PickerFragment<S> m;
    public boolean m1;

    @l1b
    public CharSequence n1;

    @l1b
    public CharSequence o1;

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.a.iterator();
            while (it.hasNext()) {
                ((op9) it.next()).onPositiveButtonClick(MaterialDatePicker.this.getSelection());
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    public class b extends g6 {
        public b() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(@kya View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(MaterialDatePicker.this.getDateSelector().getError() + ", " + ((Object) i7Var.getText()));
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.b.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    public class d implements pkb {
        public final /* synthetic */ int a;
        public final /* synthetic */ View b;
        public final /* synthetic */ int c;

        public d(int i, View view, int i2) {
            this.a = i;
            this.b = view;
            this.c = i2;
        }

        @Override // defpackage.pkb
        public vth onApplyWindowInsets(View view, vth vthVar) {
            int i = vthVar.getInsets(vth.m.systemBars()).b;
            if (this.a >= 0) {
                this.b.getLayoutParams().height = this.a + i;
                View view2 = this.b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.b;
            view3.setPadding(view3.getPaddingLeft(), this.c + i, this.b.getPaddingRight(), this.b.getPaddingBottom());
            return vthVar;
        }
    }

    public class e extends snb<S> {
        public e() {
        }

        @Override // defpackage.snb
        public void onIncompleteSelectionChanged() {
            MaterialDatePicker.this.l1.setEnabled(false);
        }

        @Override // defpackage.snb
        public void onSelectionChanged(S s) {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.l(materialDatePicker.getHeaderText());
            MaterialDatePicker.this.l1.setEnabled(MaterialDatePicker.this.getDateSelector().isSelectionComplete());
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialDatePicker.this.l1.setEnabled(MaterialDatePicker.this.getDateSelector().isSelectionComplete());
            MaterialDatePicker.this.j1.toggle();
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.updateToggleContentDescription(materialDatePicker.j1);
            MaterialDatePicker.this.startPickerFragment();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @kya
    private static Drawable createHeaderToggleDrawable(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, r20.getDrawable(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], r20.getDrawable(context, R.drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    private void enableEdgeToEdgeIfNeeded(Window window) {
        if (this.m1) {
            return;
        }
        View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
        do4.applyEdgeToEdge(window, true, jjh.getBackgroundColor(viewFindViewById), null);
        vfh.setOnApplyWindowInsetsListener(viewFindViewById, new d(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.m1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector<S> getDateSelector() {
        if (this.f == null) {
            this.f = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f;
    }

    @l1b
    private static CharSequence getFirstLineBySeparator(@l1b CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String getHeaderContentDescription() {
        return getDateSelector().getSelectionContentDescription(requireContext());
    }

    private static int getPaddedPickerWidth(@kya Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        int i = Month.d().d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * i) + ((i - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding));
    }

    private int getThemeResId(Context context) {
        int i = this.e;
        return i != 0 ? i : getDateSelector().getDefaultThemeResId(context);
    }

    public static boolean h(@kya Context context) {
        return k(context, android.R.attr.windowFullscreen);
    }

    public static boolean i(@kya Context context) {
        return k(context, R.attr.nestedScrollable);
    }

    private void initHeaderToggle(Context context) {
        this.j1.setTag(C1);
        this.j1.setImageDrawable(createHeaderToggleDrawable(context));
        this.j1.setChecked(this.Q != 0);
        vfh.setAccessibilityDelegate(this.j1, null);
        updateToggleContentDescription(this.j1);
        this.j1.setOnClickListener(new f());
    }

    private boolean isLandscape() {
        return getResources().getConfiguration().orientation == 2;
    }

    @kya
    public static <S> MaterialDatePicker<S> j(@kya g<S> gVar) {
        MaterialDatePicker<S> materialDatePicker = new MaterialDatePicker<>();
        Bundle bundle = new Bundle();
        bundle.putInt(p1, gVar.b);
        bundle.putParcelable("DATE_SELECTOR_KEY", gVar.a);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", gVar.c);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", gVar.d);
        bundle.putInt(t1, gVar.e);
        bundle.putCharSequence(u1, gVar.f);
        bundle.putInt(z1, gVar.l);
        bundle.putInt(v1, gVar.g);
        bundle.putCharSequence(w1, gVar.h);
        bundle.putInt(x1, gVar.i);
        bundle.putCharSequence(y1, gVar.j);
        materialDatePicker.setArguments(bundle);
        return materialDatePicker;
    }

    public static boolean k(@kya Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(xi9.resolveOrThrow(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPickerFragment() {
        int themeResId = getThemeResId(requireContext());
        this.H = MaterialCalendar.newInstance(getDateSelector(), themeResId, this.C, this.F);
        boolean zIsChecked = this.j1.isChecked();
        this.m = zIsChecked ? MaterialTextInputPicker.c(getDateSelector(), themeResId, this.C) : this.H;
        updateTitle(zIsChecked);
        l(getHeaderText());
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.mtrl_calendar_frame, this.m);
        fragmentTransactionBeginTransaction.commitNow();
        this.m.addOnSelectionChangedListener(new e());
    }

    public static long thisMonthInUtcMilliseconds() {
        return Month.d().f;
    }

    public static long todayInUtcMilliseconds() {
        return s7h.o().getTimeInMillis();
    }

    private void updateTitle(boolean z) {
        this.h1.setText((z && isLandscape()) ? this.o1 : this.n1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateToggleContentDescription(@kya CheckableImageButton checkableImageButton) {
        this.j1.setContentDescription(this.j1.isChecked() ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    public boolean addOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        return this.c.add(onCancelListener);
    }

    public boolean addOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        return this.d.add(onDismissListener);
    }

    public boolean addOnNegativeButtonClickListener(View.OnClickListener onClickListener) {
        return this.b.add(onClickListener);
    }

    public boolean addOnPositiveButtonClickListener(op9<? super S> op9Var) {
        return this.a.add(op9Var);
    }

    public void clearOnCancelListeners() {
        this.c.clear();
    }

    public void clearOnDismissListeners() {
        this.d.clear();
    }

    public void clearOnNegativeButtonClickListeners() {
        this.b.clear();
    }

    public void clearOnPositiveButtonClickListeners() {
        this.a.clear();
    }

    public String getHeaderText() {
        return getDateSelector().getSelectionDisplayString(getContext());
    }

    @l1b
    public final S getSelection() {
        return getDateSelector().getSelection();
    }

    @mkh
    public void l(String str) {
        this.i1.setContentDescription(getHeaderContentDescription());
        this.i1.setText(str);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@kya DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.e = bundle.getInt(p1);
        this.f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.C = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.F = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.L = bundle.getInt(t1);
        this.M = bundle.getCharSequence(u1);
        this.Q = bundle.getInt(z1);
        this.X = bundle.getInt(v1);
        this.Y = bundle.getCharSequence(w1);
        this.Z = bundle.getInt(x1);
        this.g1 = bundle.getCharSequence(y1);
        CharSequence text = this.M;
        if (text == null) {
            text = requireContext().getResources().getText(this.L);
        }
        this.n1 = text;
        this.o1 = getFirstLineBySeparator(text);
    }

    @Override // androidx.fragment.app.DialogFragment
    @kya
    public final Dialog onCreateDialog(@l1b Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), getThemeResId(requireContext()));
        Context context = dialog.getContext();
        this.N = h(context);
        int iResolveOrThrow = xi9.resolveOrThrow(context, R.attr.colorSurface, MaterialDatePicker.class.getCanonicalName());
        rp9 rp9Var = new rp9(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        this.k1 = rp9Var;
        rp9Var.initializeElevationOverlay(context);
        this.k1.setFillColor(ColorStateList.valueOf(iResolveOrThrow));
        this.k1.setElevation(vfh.getElevation(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @kya
    public final View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.N ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.F;
        if (dayViewDecorator != null) {
            dayViewDecorator.initialize(context);
        }
        if (this.N) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(getPaddedPickerWidth(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(getPaddedPickerWidth(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.i1 = textView;
        vfh.setAccessibilityLiveRegion(textView, 1);
        this.j1 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.h1 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        initHeaderToggle(context);
        this.l1 = (Button) viewInflate.findViewById(R.id.confirm_button);
        if (getDateSelector().isSelectionComplete()) {
            this.l1.setEnabled(true);
        } else {
            this.l1.setEnabled(false);
        }
        this.l1.setTag(A1);
        CharSequence charSequence = this.Y;
        if (charSequence != null) {
            this.l1.setText(charSequence);
        } else {
            int i = this.X;
            if (i != 0) {
                this.l1.setText(i);
            }
        }
        this.l1.setOnClickListener(new a());
        vfh.setAccessibilityDelegate(this.l1, new b());
        Button button = (Button) viewInflate.findViewById(R.id.cancel_button);
        button.setTag(B1);
        CharSequence charSequence2 = this.g1;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i2 = this.Z;
            if (i2 != 0) {
                button.setText(i2);
            }
        }
        button.setOnClickListener(new c());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@kya DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@kya Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(p1, this.e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.C);
        MaterialCalendar<S> materialCalendar = this.H;
        Month monthL = materialCalendar == null ? null : materialCalendar.l();
        if (monthL != null) {
            bVar.setOpenAt(monthL.f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.build());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.F);
        bundle.putInt(t1, this.L);
        bundle.putCharSequence(u1, this.M);
        bundle.putInt(v1, this.X);
        bundle.putCharSequence(w1, this.Y);
        bundle.putInt(x1, this.Z);
        bundle.putCharSequence(y1, this.g1);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.N) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.k1);
            enableEdgeToEdgeIfNeeded(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.k1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new xr7(requireDialog(), rect));
        }
        startPickerFragment();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.m.a();
        super.onStop();
    }

    public boolean removeOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        return this.c.remove(onCancelListener);
    }

    public boolean removeOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        return this.d.remove(onDismissListener);
    }

    public boolean removeOnNegativeButtonClickListener(View.OnClickListener onClickListener) {
        return this.b.remove(onClickListener);
    }

    public boolean removeOnPositiveButtonClickListener(op9<? super S> op9Var) {
        return this.a.remove(op9Var);
    }

    public static final class g<S> {
        public final DateSelector<S> a;
        public CalendarConstraints c;

        @l1b
        public DayViewDecorator d;
        public int b = 0;
        public int e = 0;
        public CharSequence f = null;
        public int g = 0;
        public CharSequence h = null;
        public int i = 0;
        public CharSequence j = null;

        @l1b
        public S k = null;
        public int l = 0;

        private g(DateSelector<S> dateSelector) {
            this.a = dateSelector;
        }

        private Month createDefaultOpenAt() {
            if (!this.a.getSelectedDays().isEmpty()) {
                Month monthC = Month.c(this.a.getSelectedDays().iterator().next().longValue());
                if (monthInValidRange(monthC, this.c)) {
                    return monthC;
                }
            }
            Month monthD = Month.d();
            return monthInValidRange(monthD, this.c) ? monthD : this.c.l();
        }

        @kya
        @fpd({fpd.a.LIBRARY_GROUP})
        public static <S> g<S> customDatePicker(@kya DateSelector<S> dateSelector) {
            return new g<>(dateSelector);
        }

        @kya
        public static g<Long> datePicker() {
            return new g<>(new SingleDateSelector());
        }

        @kya
        public static g<awb<Long, Long>> dateRangePicker() {
            return new g<>(new RangeDateSelector());
        }

        private static boolean monthInValidRange(Month month, CalendarConstraints calendarConstraints) {
            return month.compareTo(calendarConstraints.l()) >= 0 && month.compareTo(calendarConstraints.h()) <= 0;
        }

        @kya
        public MaterialDatePicker<S> build() {
            if (this.c == null) {
                this.c = new CalendarConstraints.b().build();
            }
            if (this.e == 0) {
                this.e = this.a.getDefaultTitleResId();
            }
            S s = this.k;
            if (s != null) {
                this.a.setSelection(s);
            }
            if (this.c.k() == null) {
                this.c.o(createDefaultOpenAt());
            }
            return MaterialDatePicker.j(this);
        }

        @vn1
        @kya
        public g<S> setCalendarConstraints(CalendarConstraints calendarConstraints) {
            this.c = calendarConstraints;
            return this;
        }

        @vn1
        @kya
        public g<S> setDayViewDecorator(@l1b DayViewDecorator dayViewDecorator) {
            this.d = dayViewDecorator;
            return this;
        }

        @vn1
        @kya
        public g<S> setInputMode(int i) {
            this.l = i;
            return this;
        }

        @vn1
        @kya
        public g<S> setNegativeButtonText(@tkf int i) {
            this.i = i;
            this.j = null;
            return this;
        }

        @vn1
        @kya
        public g<S> setPositiveButtonText(@tkf int i) {
            this.g = i;
            this.h = null;
            return this;
        }

        @vn1
        @kya
        public g<S> setSelection(S s) {
            this.k = s;
            return this;
        }

        @vn1
        @kya
        public g<S> setTextInputFormat(@l1b SimpleDateFormat simpleDateFormat) {
            this.a.setTextInputFormat(simpleDateFormat);
            return this;
        }

        @vn1
        @kya
        public g<S> setTheme(@qnf int i) {
            this.b = i;
            return this;
        }

        @vn1
        @kya
        public g<S> setTitleText(@tkf int i) {
            this.e = i;
            this.f = null;
            return this;
        }

        @vn1
        @kya
        public g<S> setNegativeButtonText(@l1b CharSequence charSequence) {
            this.j = charSequence;
            this.i = 0;
            return this;
        }

        @vn1
        @kya
        public g<S> setPositiveButtonText(@l1b CharSequence charSequence) {
            this.h = charSequence;
            this.g = 0;
            return this;
        }

        @vn1
        @kya
        public g<S> setTitleText(@l1b CharSequence charSequence) {
            this.f = charSequence;
            this.e = 0;
            return this;
        }
    }
}
