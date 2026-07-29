package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import defpackage.awb;
import defpackage.fi3;
import defpackage.fpd;
import defpackage.g6;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.q5f;
import defpackage.qnf;
import defpackage.s7h;
import defpackage.snb;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.vl1;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class MaterialCalendar<S> extends PickerFragment<S> {
    public static final String X = "THEME_RES_ID_KEY";
    public static final String Y = "GRID_SELECTOR_KEY";
    public static final String Z = "CALENDAR_CONSTRAINTS_KEY";
    public static final String g1 = "DAY_VIEW_DECORATOR_KEY";
    public static final String h1 = "CURRENT_MONTH_KEY";
    public static final int i1 = 3;

    @mkh
    public static final Object j1 = "MONTHS_VIEW_GROUP_TAG";

    @mkh
    public static final Object k1 = "NAVIGATION_PREV_TAG";

    @mkh
    public static final Object l1 = "NAVIGATION_NEXT_TAG";

    @mkh
    public static final Object m1 = "SELECTOR_TOGGLE_TAG";
    public vl1 C;
    public RecyclerView F;
    public RecyclerView H;
    public View L;
    public View M;
    public View N;
    public View Q;

    @qnf
    public int b;

    @l1b
    public DateSelector<S> c;

    @l1b
    public CalendarConstraints d;

    @l1b
    public DayViewDecorator e;

    @l1b
    public Month f;
    public l m;

    public class a implements View.OnClickListener {
        public final /* synthetic */ com.google.android.material.datepicker.c a;

        public a(com.google.android.material.datepicker.c cVar) {
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindLastVisibleItemPosition = MaterialCalendar.this.n().findLastVisibleItemPosition() - 1;
            if (iFindLastVisibleItemPosition >= 0) {
                MaterialCalendar.this.o(this.a.b(iFindLastVisibleItemPosition));
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.H.smoothScrollToPosition(this.a);
        }
    }

    public class c extends g6 {
        public c() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setCollectionInfo(null);
        }
    }

    public class d extends q5f {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.b = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(@kya RecyclerView.State state, @kya int[] iArr) {
            if (this.b == 0) {
                iArr[0] = MaterialCalendar.this.H.getWidth();
                iArr[1] = MaterialCalendar.this.H.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.H.getHeight();
                iArr[1] = MaterialCalendar.this.H.getHeight();
            }
        }
    }

    public class e implements m {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.MaterialCalendar.m
        public void onDayClick(long j) {
            if (MaterialCalendar.this.d.getDateValidator().isValid(j)) {
                MaterialCalendar.this.c.select(j);
                Iterator<snb<S>> it = MaterialCalendar.this.a.iterator();
                while (it.hasNext()) {
                    it.next().onSelectionChanged(MaterialCalendar.this.c.getSelection());
                }
                MaterialCalendar.this.H.getAdapter().notifyDataSetChanged();
                if (MaterialCalendar.this.F != null) {
                    MaterialCalendar.this.F.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    public class f extends g6 {
        public f() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setScrollable(false);
        }
    }

    public class g extends RecyclerView.ItemDecoration {
        public final Calendar a = s7h.p();
        public final Calendar b = s7h.p();

        public g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(@kya Canvas canvas, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
            if ((recyclerView.getAdapter() instanceof com.google.android.material.datepicker.d) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                com.google.android.material.datepicker.d dVar = (com.google.android.material.datepicker.d) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (awb<Long, Long> awbVar : MaterialCalendar.this.c.getSelectedRanges()) {
                    Long l = awbVar.a;
                    if (l != null && awbVar.b != null) {
                        this.a.setTimeInMillis(l.longValue());
                        this.b.setTimeInMillis(awbVar.b.longValue());
                        int iB = dVar.b(this.a.get(1));
                        int iB2 = dVar.b(this.b.get(1));
                        View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iB);
                        View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iB2);
                        int spanCount = iB / gridLayoutManager.getSpanCount();
                        int spanCount2 = iB2 / gridLayoutManager.getSpanCount();
                        int i = spanCount;
                        while (i <= spanCount2) {
                            View viewFindViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.getSpanCount() * i);
                            if (viewFindViewByPosition3 != null) {
                                canvas.drawRect((i != spanCount || viewFindViewByPosition == null) ? 0 : viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2), viewFindViewByPosition3.getTop() + MaterialCalendar.this.C.d.e(), (i != spanCount2 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2), viewFindViewByPosition3.getBottom() - MaterialCalendar.this.C.d.b(), MaterialCalendar.this.C.h);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    public class h extends g6 {
        public h() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setHintText(MaterialCalendar.this.Q.getVisibility() == 0 ? MaterialCalendar.this.getString(R.string.mtrl_picker_toggle_to_year_selection) : MaterialCalendar.this.getString(R.string.mtrl_picker_toggle_to_day_selection));
        }
    }

    public class i extends RecyclerView.OnScrollListener {
        public final /* synthetic */ com.google.android.material.datepicker.c a;
        public final /* synthetic */ MaterialButton b;

        public i(com.google.android.material.datepicker.c cVar, MaterialButton materialButton) {
            this.a = cVar;
            this.b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@kya RecyclerView recyclerView, int i) {
            if (i == 0) {
                recyclerView.announceForAccessibility(this.b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@kya RecyclerView recyclerView, int i, int i2) {
            int iFindFirstVisibleItemPosition = i < 0 ? MaterialCalendar.this.n().findFirstVisibleItemPosition() : MaterialCalendar.this.n().findLastVisibleItemPosition();
            MaterialCalendar.this.f = this.a.b(iFindFirstVisibleItemPosition);
            this.b.setText(this.a.c(iFindFirstVisibleItemPosition));
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.q();
        }
    }

    public class k implements View.OnClickListener {
        public final /* synthetic */ com.google.android.material.datepicker.c a;

        public k(com.google.android.material.datepicker.c cVar) {
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindFirstVisibleItemPosition = MaterialCalendar.this.n().findFirstVisibleItemPosition() + 1;
            if (iFindFirstVisibleItemPosition < MaterialCalendar.this.H.getAdapter().getItemCount()) {
                MaterialCalendar.this.o(this.a.b(iFindFirstVisibleItemPosition));
            }
        }
    }

    public enum l {
        DAY,
        YEAR
    }

    public interface m {
        void onDayClick(long j);
    }

    private void addActionsToMonthNavigation(@kya View view, @kya com.google.android.material.datepicker.c cVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(R.id.month_navigation_fragment_toggle);
        materialButton.setTag(m1);
        vfh.setAccessibilityDelegate(materialButton, new h());
        View viewFindViewById = view.findViewById(R.id.month_navigation_previous);
        this.L = viewFindViewById;
        viewFindViewById.setTag(k1);
        View viewFindViewById2 = view.findViewById(R.id.month_navigation_next);
        this.M = viewFindViewById2;
        viewFindViewById2.setTag(l1);
        this.N = view.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.Q = view.findViewById(R.id.mtrl_calendar_day_selector_frame);
        p(l.DAY);
        materialButton.setText(this.f.h());
        this.H.addOnScrollListener(new i(cVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.M.setOnClickListener(new k(cVar));
        this.L.setOnClickListener(new a(cVar));
    }

    @kya
    private RecyclerView.ItemDecoration createItemDecoration() {
        return new g();
    }

    private static int getDialogPickerHeight(@kya Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
        int i2 = com.google.android.material.datepicker.b.m;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i2) + ((i2 - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding);
    }

    @v1d
    public static int m(@kya Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
    }

    @kya
    public static <T> MaterialCalendar<T> newInstance(@kya DateSelector<T> dateSelector, @qnf int i2, @kya CalendarConstraints calendarConstraints) {
        return newInstance(dateSelector, i2, calendarConstraints, null);
    }

    private void postSmoothRecyclerViewScroll(int i2) {
        this.H.post(new b(i2));
    }

    private void setUpForAccessibility() {
        vfh.setAccessibilityDelegate(this.H, new f());
    }

    @Override // com.google.android.material.datepicker.PickerFragment
    public boolean addOnSelectionChangedListener(@kya snb<S> snbVar) {
        return super.addOnSelectionChangedListener(snbVar);
    }

    @Override // com.google.android.material.datepicker.PickerFragment
    @l1b
    public DateSelector<S> getDateSelector() {
        return this.c;
    }

    @l1b
    public CalendarConstraints j() {
        return this.d;
    }

    public vl1 k() {
        return this.C;
    }

    @l1b
    public Month l() {
        return this.f;
    }

    @kya
    public LinearLayoutManager n() {
        return (LinearLayoutManager) this.H.getLayoutManager();
    }

    public void o(Month month) {
        com.google.android.material.datepicker.c cVar = (com.google.android.material.datepicker.c) this.H.getAdapter();
        int iD = cVar.d(month);
        int iD2 = iD - cVar.d(this.f);
        boolean z = Math.abs(iD2) > 3;
        boolean z2 = iD2 > 0;
        this.f = month;
        if (z && z2) {
            this.H.scrollToPosition(iD - 3);
            postSmoothRecyclerViewScroll(iD);
        } else if (!z) {
            postSmoothRecyclerViewScroll(iD);
        } else {
            this.H.scrollToPosition(iD + 3);
            postSmoothRecyclerViewScroll(iD);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.b = bundle.getInt("THEME_RES_ID_KEY");
        this.c = (DateSelector) bundle.getParcelable(Y);
        this.d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.e = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f = (Month) bundle.getParcelable(h1);
    }

    @Override // androidx.fragment.app.Fragment
    @kya
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.b);
        this.C = new vl1(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthL = this.d.l();
        if (MaterialDatePicker.h(contextThemeWrapper)) {
            i2 = R.layout.mtrl_calendar_vertical;
            i3 = 1;
        } else {
            i2 = R.layout.mtrl_calendar_horizontal;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        viewInflate.setMinimumHeight(getDialogPickerHeight(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(R.id.mtrl_calendar_days_of_week);
        vfh.setAccessibilityDelegate(gridView, new c());
        int i4 = this.d.i();
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new fi3(i4) : new fi3()));
        gridView.setNumColumns(monthL.d);
        gridView.setEnabled(false);
        this.H = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_months);
        this.H.setLayoutManager(new d(getContext(), i3, false, i3));
        this.H.setTag(j1);
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(contextThemeWrapper, this.c, this.d, this.e, new e());
        this.H.setAdapter(cVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.F = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.F.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.F.setAdapter(new com.google.android.material.datepicker.d(this));
            this.F.addItemDecoration(createItemDecoration());
        }
        if (viewInflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            addActionsToMonthNavigation(viewInflate, cVar);
        }
        if (!MaterialDatePicker.h(contextThemeWrapper)) {
            new PagerSnapHelper().attachToRecyclerView(this.H);
        }
        this.H.scrollToPosition(cVar.d(this.f));
        setUpForAccessibility();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@kya Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.b);
        bundle.putParcelable(Y, this.c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.e);
        bundle.putParcelable(h1, this.f);
    }

    public void p(l lVar) {
        this.m = lVar;
        if (lVar == l.YEAR) {
            this.F.getLayoutManager().scrollToPosition(((com.google.android.material.datepicker.d) this.F.getAdapter()).b(this.f.c));
            this.N.setVisibility(0);
            this.Q.setVisibility(8);
            this.L.setVisibility(8);
            this.M.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.N.setVisibility(8);
            this.Q.setVisibility(0);
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            o(this.f);
        }
    }

    public void q() {
        l lVar = this.m;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            p(l.DAY);
        } else if (lVar == l.DAY) {
            p(lVar2);
        }
    }

    @kya
    public static <T> MaterialCalendar<T> newInstance(@kya DateSelector<T> dateSelector, @qnf int i2, @kya CalendarConstraints calendarConstraints, @l1b DayViewDecorator dayViewDecorator) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable(Y, dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable(h1, calendarConstraints.k());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }
}
