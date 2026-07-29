package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.media3.ui.TrackSelectionView;
import defpackage.f4h;
import defpackage.ihg;
import defpackage.l1b;
import defpackage.lgg;
import defpackage.qb0;
import defpackage.qgg;
import defpackage.qk7;
import defpackage.r80;
import defpackage.xgg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class TrackSelectionView extends LinearLayout {
    public boolean C;
    public boolean F;
    public qgg H;
    public CheckedTextView[][] L;
    public boolean M;

    @l1b
    public Comparator<c> N;

    @l1b
    public d Q;
    public final int a;
    public final LayoutInflater b;
    public final CheckedTextView c;
    public final CheckedTextView d;
    public final b e;
    public final List<ihg.a> f;
    public final Map<lgg, xgg> m;

    public class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.onClick(view);
        }
    }

    public static final class c {
        public final ihg.a a;
        public final int b;

        public c(ihg.a aVar, int i) {
            this.a = aVar;
            this.b = i;
        }

        public androidx.media3.common.a getFormat() {
            return this.a.getTrackFormat(this.b);
        }
    }

    public interface d {
        void onTrackSelectionChanged(boolean z, Map<lgg, xgg> map);
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public static Map<lgg, xgg> filterOverrides(Map<lgg, xgg> map, List<ihg.a> list, boolean z) {
        HashMap map2 = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            xgg xggVar = map.get(list.get(i).getMediaTrackGroup());
            if (xggVar != null && (z || map2.isEmpty())) {
                map2.put(xggVar.a, xggVar);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$init$0(Comparator comparator, c cVar, c cVar2) {
        return comparator.compare(cVar.getFormat(), cVar2.getFormat());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        if (view == this.c) {
            onDisableViewClicked();
        } else if (view == this.d) {
            onDefaultViewClicked();
        } else {
            onTrackViewClicked(view);
        }
        updateViewStates();
        d dVar = this.Q;
        if (dVar != null) {
            dVar.onTrackSelectionChanged(getIsDisabled(), getOverrides());
        }
    }

    private void onDefaultViewClicked() {
        this.M = false;
        this.m.clear();
    }

    private void onDisableViewClicked() {
        this.M = true;
        this.m.clear();
    }

    private void onTrackViewClicked(View view) {
        this.M = false;
        c cVar = (c) r80.checkNotNull(view.getTag());
        lgg mediaTrackGroup = cVar.a.getMediaTrackGroup();
        int i = cVar.b;
        xgg xggVar = this.m.get(mediaTrackGroup);
        if (xggVar == null) {
            if (!this.F && !this.m.isEmpty()) {
                this.m.clear();
            }
            this.m.put(mediaTrackGroup, new xgg(mediaTrackGroup, qk7.of(Integer.valueOf(i))));
            return;
        }
        ArrayList arrayList = new ArrayList(xggVar.b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zShouldEnableAdaptiveSelection = shouldEnableAdaptiveSelection(cVar.a);
        boolean z = zShouldEnableAdaptiveSelection || shouldEnableMultiGroupSelection();
        if (zIsChecked && z) {
            arrayList.remove(Integer.valueOf(i));
            if (arrayList.isEmpty()) {
                this.m.remove(mediaTrackGroup);
                return;
            } else {
                this.m.put(mediaTrackGroup, new xgg(mediaTrackGroup, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zShouldEnableAdaptiveSelection) {
            this.m.put(mediaTrackGroup, new xgg(mediaTrackGroup, qk7.of(Integer.valueOf(i))));
        } else {
            arrayList.add(Integer.valueOf(i));
            this.m.put(mediaTrackGroup, new xgg(mediaTrackGroup, arrayList));
        }
    }

    private boolean shouldEnableAdaptiveSelection(ihg.a aVar) {
        return this.C && aVar.isAdaptiveSupported();
    }

    private boolean shouldEnableMultiGroupSelection() {
        return this.F && this.f.size() > 1;
    }

    private void updateViewStates() {
        this.c.setChecked(this.M);
        this.d.setChecked(!this.M && this.m.isEmpty());
        for (int i = 0; i < this.L.length; i++) {
            xgg xggVar = this.m.get(this.f.get(i).getMediaTrackGroup());
            int i2 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.L[i];
                if (i2 < checkedTextViewArr.length) {
                    if (xggVar != null) {
                        this.L[i][i2].setChecked(xggVar.b.contains(Integer.valueOf(((c) r80.checkNotNull(checkedTextViewArr[i2].getTag())).b)));
                    } else {
                        checkedTextViewArr[i2].setChecked(false);
                    }
                    i2++;
                }
            }
        }
    }

    private void updateViews() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f.isEmpty()) {
            this.c.setEnabled(false);
            this.d.setEnabled(false);
            return;
        }
        this.c.setEnabled(true);
        this.d.setEnabled(true);
        this.L = new CheckedTextView[this.f.size()][];
        boolean zShouldEnableMultiGroupSelection = shouldEnableMultiGroupSelection();
        for (int i = 0; i < this.f.size(); i++) {
            ihg.a aVar = this.f.get(i);
            boolean zShouldEnableAdaptiveSelection = shouldEnableAdaptiveSelection(aVar);
            CheckedTextView[][] checkedTextViewArr = this.L;
            int i2 = aVar.a;
            checkedTextViewArr[i] = new CheckedTextView[i2];
            c[] cVarArr = new c[i2];
            for (int i3 = 0; i3 < aVar.a; i3++) {
                cVarArr[i3] = new c(aVar, i3);
            }
            Comparator<c> comparator = this.N;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (i4 == 0) {
                    addView(this.b.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.b.inflate((zShouldEnableAdaptiveSelection || zShouldEnableMultiGroupSelection) ? android.R.layout.simple_list_item_multiple_choice : android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.a);
                checkedTextView.setText(this.H.getTrackName(cVarArr[i4].getFormat()));
                checkedTextView.setTag(cVarArr[i4]);
                if (aVar.isTrackSupported(i4)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.L[i][i4] = checkedTextView;
                addView(checkedTextView);
            }
        }
        updateViewStates();
    }

    public boolean getIsDisabled() {
        return this.M;
    }

    public Map<lgg, xgg> getOverrides() {
        return this.m;
    }

    public void init(List<ihg.a> list, boolean z, Map<lgg, xgg> map, @l1b final Comparator<androidx.media3.common.a> comparator, @l1b d dVar) {
        this.M = z;
        this.N = comparator == null ? null : new Comparator() { // from class: chg
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TrackSelectionView.lambda$init$0(comparator, (TrackSelectionView.c) obj, (TrackSelectionView.c) obj2);
            }
        };
        this.Q = dVar;
        this.f.clear();
        this.f.addAll(list);
        this.m.clear();
        this.m.putAll(filterOverrides(map, list, this.F));
        updateViews();
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.C != z) {
            this.C = z;
            updateViews();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.F != z) {
            this.F = z;
            if (!z && this.m.size() > 1) {
                Map<lgg, xgg> mapFilterOverrides = filterOverrides(this.m, this.f, false);
                this.m.clear();
                this.m.putAll(mapFilterOverrides);
            }
            updateViews();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(qgg qggVar) {
        this.H = (qgg) r80.checkNotNull(qggVar);
        updateViews();
    }

    public TrackSelectionView(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, @l1b AttributeSet attributeSet, @qb0 int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.b = layoutInflaterFrom;
        b bVar = new b();
        this.e = bVar;
        this.H = new androidx.media3.ui.c(getResources());
        this.f = new ArrayList();
        this.m = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
