package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.actions.SearchIntents;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.fw8;
import defpackage.hqf;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.mjh;
import defpackage.nrf;
import defpackage.qqh;
import defpackage.rc4;
import defpackage.s93;
import defpackage.smd;
import defpackage.u0d;
import defpackage.veg;
import defpackage.vfh;
import defpackage.z42;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements z42 {
    public static final boolean r2 = false;
    public static final String s2 = "SearchView";
    public static final String t2 = "nm";
    public static final o u2;
    public final ImageView A1;
    public final View B1;
    public p C1;
    public Rect D1;
    public Rect E1;
    public int[] F1;
    public int[] G1;
    public final ImageView H1;
    public final Drawable I1;
    public final int J1;
    public final int K1;
    public final Intent L1;
    public final Intent M1;
    public final CharSequence N1;
    public m O1;
    public l P1;
    public View.OnFocusChangeListener Q1;
    public n R1;
    public View.OnClickListener S1;
    public boolean T1;
    public boolean U1;
    public s93 V1;
    public boolean W1;
    public CharSequence X1;
    public boolean Y1;
    public boolean Z1;
    public int a2;
    public boolean b2;
    public CharSequence c2;
    public CharSequence d2;
    public boolean e2;
    public int f2;
    public SearchableInfo g2;
    public Bundle h2;
    public final Runnable i2;
    public Runnable j2;
    public final WeakHashMap<String, Drawable.ConstantState> k2;
    public final View.OnClickListener l2;
    public View.OnKeyListener m2;
    public final TextView.OnEditorActionListener n2;
    public final AdapterView.OnItemClickListener o2;
    public final AdapterView.OnItemSelectedListener p2;
    public TextWatcher q2;
    public final SearchAutoComplete t1;
    public final View u1;
    public final View v1;
    public final View w1;
    public final ImageView x1;
    public final ImageView y1;
    public final ImageView z1;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public boolean a;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.a + qqh.e;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.a));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        public final Runnable C;
        public int e;
        public SearchView f;
        public boolean m;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i >= 600) {
                return u0d.x;
            }
            if (i < 640 || i2 < 480) {
                return 160;
            }
            return u0d.x;
        }

        public void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.u2.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        public boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        public void d() {
            if (this.m) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.m = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.m) {
                removeCallbacks(this.C);
                post(this.C);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.f.D();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.f.hasFocus() && getVisibility() == 0) {
                this.m = true;
                if (SearchView.t(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.m = false;
                removeCallbacks(this.C);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.m = true;
                    return;
                }
                this.m = false;
                removeCallbacks(this.C);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.e = i;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.C = new a();
            this.e = getThreshold();
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.C(charSequence);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.F();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s93 s93Var = SearchView.this.V1;
            if (s93Var instanceof hqf) {
                s93Var.changeCursor(null);
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.Q1;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z);
            }
        }
    }

    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            SearchView.this.r();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.x1) {
                searchView.z();
                return;
            }
            if (view == searchView.z1) {
                searchView.v();
                return;
            }
            if (view == searchView.y1) {
                searchView.A();
            } else if (view == searchView.A1) {
                searchView.E();
            } else if (view == searchView.t1) {
                searchView.s();
            }
        }
    }

    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.g2 == null) {
                return false;
            }
            if (searchView.t1.isPopupShowing() && SearchView.this.t1.getListSelection() != -1) {
                return SearchView.this.B(view, i, keyEvent);
            }
            if (SearchView.this.t1.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.u(0, null, searchView2.t1.getText().toString());
            return true;
        }
    }

    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            SearchView.this.A();
            return true;
        }
    }

    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.w(i, 0, null);
        }
    }

    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.x(i);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @smd(29)
    public static class k {
        private k() {
        }

        @la4
        public static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        @la4
        public static void b(SearchAutoComplete searchAutoComplete, int i) {
            searchAutoComplete.setInputMethodMode(i);
        }
    }

    public interface l {
        boolean onClose();
    }

    public interface m {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    public interface n {
        boolean onSuggestionClick(int i);

        boolean onSuggestionSelect(int i);
    }

    public static class o {
        public Method a;
        public Method b;
        public Method c;

        @nrf({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public o() {
            this.a = null;
            this.b = null;
            this.c = null;
            preApi29Check();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void preApi29Check() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        public void a(AutoCompleteTextView autoCompleteTextView) {
            preApi29Check();
            Method method = this.b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        public void b(AutoCompleteTextView autoCompleteTextView) {
            preApi29Check();
            Method method = this.a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        public void c(AutoCompleteTextView autoCompleteTextView) {
            preApi29Check();
            Method method = this.c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static class p extends TouchDelegate {
        public final View a;
        public final Rect b;
        public final Rect c;
        public final Rect d;
        public final int e;
        public boolean f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.b = new Rect();
            this.d = new Rect();
            this.c = new Rect();
            setBounds(rect, rect2);
            this.a = view;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            boolean z2;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z3 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z2 = this.f;
                    if (z2 && !this.d.contains(x, y)) {
                        z3 = z2;
                        z = false;
                    }
                } else if (action != 3) {
                    z = true;
                    z3 = false;
                } else {
                    z2 = this.f;
                    this.f = false;
                }
                z3 = z2;
                z = true;
            } else if (this.b.contains(x, y)) {
                this.f = true;
                z = true;
            } else {
                z = true;
                z3 = false;
            }
            if (!z3) {
                return false;
            }
            if (!z || this.c.contains(x, y)) {
                Rect rect = this.c;
                motionEvent.setLocation(x - rect.left, y - rect.top);
            } else {
                motionEvent.setLocation(this.a.getWidth() / 2, this.a.getHeight() / 2);
            }
            return this.a.dispatchTouchEvent(motionEvent);
        }

        public void setBounds(Rect rect, Rect rect2) {
            this.b.set(rect);
            this.d.set(rect);
            Rect rect3 = this.d;
            int i = this.e;
            rect3.inset(-i, -i);
            this.c.set(rect2);
        }
    }

    static {
        u2 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(@kya Context context) {
        this(context, null);
    }

    private Intent createIntent(String str, Uri uri, String str2, String str3, int i2, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.d2);
        if (str3 != null) {
            intent.putExtra(SearchIntents.EXTRA_QUERY, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.h2;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i2 != 0) {
            intent.putExtra("action_key", i2);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.g2.getSearchActivity());
        return intent;
    }

    private Intent createIntentFromSuggestion(Cursor cursor, int i2, String str) {
        int position;
        String columnString;
        try {
            String columnString2 = hqf.getColumnString(cursor, "suggest_intent_action");
            if (columnString2 == null) {
                columnString2 = this.g2.getSuggestIntentAction();
            }
            if (columnString2 == null) {
                columnString2 = "android.intent.action.SEARCH";
            }
            String str2 = columnString2;
            String columnString3 = hqf.getColumnString(cursor, "suggest_intent_data");
            if (columnString3 == null) {
                columnString3 = this.g2.getSuggestIntentData();
            }
            if (columnString3 != null && (columnString = hqf.getColumnString(cursor, "suggest_intent_data_id")) != null) {
                columnString3 = columnString3 + rc4.b + Uri.encode(columnString);
            }
            return createIntent(str2, columnString3 == null ? null : Uri.parse(columnString3), hqf.getColumnString(cursor, "suggest_intent_extra_data"), hqf.getColumnString(cursor, "suggest_intent_query"), i2, str);
        } catch (RuntimeException e2) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w(s2, "Search suggestions cursor at row " + position + " returned exception.", e2);
            return null;
        }
    }

    private Intent createVoiceAppSearchIntent(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.h2;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent createVoiceWebSearchIntent(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void dismissSuggestions() {
        this.t1.dismissDropDown();
    }

    private void getChildBoundsWithinSearchView(View view, Rect rect) {
        view.getLocationInWindow(this.F1);
        getLocationInWindow(this.G1);
        int[] iArr = this.F1;
        int i2 = iArr[1];
        int[] iArr2 = this.G1;
        int i3 = i2 - iArr2[1];
        int i4 = iArr[0] - iArr2[0];
        rect.set(i4, i3, view.getWidth() + i4, view.getHeight() + i3);
    }

    private CharSequence getDecoratedHint(CharSequence charSequence) {
        if (!this.T1 || this.I1 == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.t1.getTextSize()) * 1.25d);
        this.I1.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fw8.c);
        spannableStringBuilder.setSpan(new ImageSpan(this.I1), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private boolean hasVoiceSearch() {
        Intent intent;
        SearchableInfo searchableInfo = this.g2;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        if (this.g2.getVoiceSearchLaunchWebSearch()) {
            intent = this.L1;
        } else {
            intent = this.g2.getVoiceSearchLaunchRecognizer() ? this.M1 : null;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    private boolean isSubmitAreaEnabled() {
        return (this.W1 || this.b2) && !isIconified();
    }

    private void launchIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e2) {
            Log.e(s2, "Failed launch activity: " + intent, e2);
        }
    }

    private boolean launchSuggestion(int i2, int i3, String str) {
        Cursor cursor = this.V1.getCursor();
        if (cursor == null || !cursor.moveToPosition(i2)) {
            return false;
        }
        launchIntent(createIntentFromSuggestion(cursor, i3, str));
        return true;
    }

    private void postUpdateFocusedState() {
        post(this.i2);
    }

    private void rewriteQueryFromSuggestion(int i2) {
        Editable text = this.t1.getText();
        Cursor cursor = this.V1.getCursor();
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i2)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.V1.convertToString(cursor);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    public static boolean t(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private void updateCloseButton() {
        boolean zIsEmpty = TextUtils.isEmpty(this.t1.getText());
        this.z1.setVisibility(!zIsEmpty || (this.T1 && !this.e2) ? 0 : 8);
        Drawable drawable = this.z1.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void updateQueryHint() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.t1;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(getDecoratedHint(queryHint));
    }

    private void updateSearchAutoComplete() {
        this.t1.setThreshold(this.g2.getSuggestThreshold());
        this.t1.setImeOptions(this.g2.getImeOptions());
        int inputType = this.g2.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.g2.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.t1.setInputType(inputType);
        s93 s93Var = this.V1;
        if (s93Var != null) {
            s93Var.changeCursor(null);
        }
        if (this.g2.getSuggestAuthority() != null) {
            hqf hqfVar = new hqf(getContext(), this, this.g2, this.k2);
            this.V1 = hqfVar;
            this.t1.setAdapter(hqfVar);
            ((hqf) this.V1).setQueryRefinement(this.Y1 ? 2 : 1);
        }
    }

    private void updateSubmitArea() {
        this.w1.setVisibility((isSubmitAreaEnabled() && (this.y1.getVisibility() == 0 || this.A1.getVisibility() == 0)) ? 0 : 8);
    }

    private void updateSubmitButton(boolean z) {
        this.y1.setVisibility((this.W1 && isSubmitAreaEnabled() && hasFocus() && (z || !this.b2)) ? 0 : 8);
    }

    private void updateViewsVisibility(boolean z) {
        this.U1 = z;
        int i2 = 8;
        int i3 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.t1.getText());
        this.x1.setVisibility(i3);
        updateSubmitButton(!zIsEmpty);
        this.u1.setVisibility(z ? 8 : 0);
        if (this.H1.getDrawable() != null && !this.T1) {
            i2 = 0;
        }
        this.H1.setVisibility(i2);
        updateCloseButton();
        updateVoiceButton(zIsEmpty);
        updateSubmitArea();
    }

    private void updateVoiceButton(boolean z) {
        int i2 = 8;
        if (this.b2 && !isIconified() && z) {
            this.y1.setVisibility(8);
            i2 = 0;
        }
        this.A1.setVisibility(i2);
    }

    public void A() {
        Editable text = this.t1.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.O1;
        if (mVar == null || !mVar.onQueryTextSubmit(text.toString())) {
            if (this.g2 != null) {
                u(0, null, text.toString());
            }
            this.t1.setImeVisibility(false);
            dismissSuggestions();
        }
    }

    public boolean B(View view, int i2, KeyEvent keyEvent) {
        if (this.g2 != null && this.V1 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i2 == 66 || i2 == 84 || i2 == 61) {
                return w(this.t1.getListSelection(), 0, null);
            }
            if (i2 == 21 || i2 == 22) {
                this.t1.setSelection(i2 == 21 ? 0 : this.t1.length());
                this.t1.setListSelection(0);
                this.t1.clearListSelection();
                this.t1.b();
                return true;
            }
            if (i2 == 19) {
                this.t1.getListSelection();
                return false;
            }
        }
        return false;
    }

    public void C(CharSequence charSequence) {
        Editable text = this.t1.getText();
        this.d2 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        updateSubmitButton(!zIsEmpty);
        updateVoiceButton(zIsEmpty);
        updateCloseButton();
        updateSubmitArea();
        if (this.O1 != null && !TextUtils.equals(charSequence, this.c2)) {
            this.O1.onQueryTextChange(charSequence.toString());
        }
        this.c2 = charSequence.toString();
    }

    public void D() {
        updateViewsVisibility(isIconified());
        postUpdateFocusedState();
        if (this.t1.hasFocus()) {
            s();
        }
    }

    public void E() {
        SearchableInfo searchableInfo = this.g2;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(createVoiceWebSearchIntent(this.L1, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(createVoiceAppSearchIntent(this.M1, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w(s2, "Could not find voice search activity");
        }
    }

    public void F() {
        int[] iArr = this.t1.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.v1.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.w1.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.Z1 = true;
        super.clearFocus();
        this.t1.clearFocus();
        this.t1.setImeVisibility(false);
        this.Z1 = false;
    }

    public int getImeOptions() {
        return this.t1.getImeOptions();
    }

    public int getInputType() {
        return this.t1.getInputType();
    }

    public int getMaxWidth() {
        return this.a2;
    }

    public CharSequence getQuery() {
        return this.t1.getText();
    }

    @l1b
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.X1;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.g2;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.N1 : getContext().getText(this.g2.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.K1;
    }

    public int getSuggestionRowLayout() {
        return this.J1;
    }

    public s93 getSuggestionsAdapter() {
        return this.V1;
    }

    public boolean isIconfiedByDefault() {
        return this.T1;
    }

    public boolean isIconified() {
        return this.U1;
    }

    public boolean isQueryRefinementEnabled() {
        return this.Y1;
    }

    public boolean isSubmitButtonEnabled() {
        return this.W1;
    }

    @Override // defpackage.z42
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        updateViewsVisibility(true);
        this.t1.setImeOptions(this.f2);
        this.e2 = false;
    }

    @Override // defpackage.z42
    public void onActionViewExpanded() {
        if (this.e2) {
            return;
        }
        this.e2 = true;
        int imeOptions = this.t1.getImeOptions();
        this.f2 = imeOptions;
        this.t1.setImeOptions(imeOptions | 33554432);
        this.t1.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.i2);
        post(this.j2);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            getChildBoundsWithinSearchView(this.t1, this.D1);
            Rect rect = this.E1;
            Rect rect2 = this.D1;
            rect.set(rect2.left, 0, rect2.right, i5 - i3);
            p pVar = this.C1;
            if (pVar != null) {
                pVar.setBounds(this.E1, this.D1);
                return;
            }
            p pVar2 = new p(this.E1, this.D1, this.t1);
            this.C1 = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        if (isIconified()) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            int i5 = this.a2;
            size = i5 > 0 ? Math.min(i5, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.a2;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i4 = this.a2) > 0) {
            size = Math.min(i4, size);
        }
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        updateViewsVisibility(savedState.a);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = isIconified();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        postUpdateFocusedState();
    }

    public void r() {
        if (this.B1.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.v1.getPaddingLeft();
            Rect rect = new Rect();
            boolean zIsLayoutRtl = mjh.isLayoutRtl(this);
            int dimensionPixelSize = this.T1 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
            this.t1.getDropDownBackground().getPadding(rect);
            this.t1.setDropDownHorizontalOffset(zIsLayoutRtl ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.t1.setDropDownWidth((((this.B1.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i2, Rect rect) {
        if (this.Z1 || !isFocusable()) {
            return false;
        }
        if (isIconified()) {
            return super.requestFocus(i2, rect);
        }
        boolean zRequestFocus = this.t1.requestFocus(i2, rect);
        if (zRequestFocus) {
            updateViewsVisibility(false);
        }
        return zRequestFocus;
    }

    public void s() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.t1);
            return;
        }
        o oVar = u2;
        oVar.b(this.t1);
        oVar.a(this.t1);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setAppSearchData(Bundle bundle) {
        this.h2 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            v();
        } else {
            z();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.T1 == z) {
            return;
        }
        this.T1 = z;
        updateViewsVisibility(z);
        updateQueryHint();
    }

    public void setImeOptions(int i2) {
        this.t1.setImeOptions(i2);
    }

    public void setInputType(int i2) {
        this.t1.setInputType(i2);
    }

    public void setMaxWidth(int i2) {
        this.a2 = i2;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.P1 = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.Q1 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.O1 = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.S1 = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
        this.R1 = nVar;
    }

    public void setQuery(CharSequence charSequence, boolean z) {
        this.t1.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.t1;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.d2 = charSequence;
        }
        if (!z || TextUtils.isEmpty(charSequence)) {
            return;
        }
        A();
    }

    public void setQueryHint(@l1b CharSequence charSequence) {
        this.X1 = charSequence;
        updateQueryHint();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.Y1 = z;
        s93 s93Var = this.V1;
        if (s93Var instanceof hqf) {
            ((hqf) s93Var).setQueryRefinement(z ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.g2 = searchableInfo;
        if (searchableInfo != null) {
            updateSearchAutoComplete();
            updateQueryHint();
        }
        boolean zHasVoiceSearch = hasVoiceSearch();
        this.b2 = zHasVoiceSearch;
        if (zHasVoiceSearch) {
            this.t1.setPrivateImeOptions(t2);
        }
        updateViewsVisibility(isIconified());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.W1 = z;
        updateViewsVisibility(isIconified());
    }

    public void setSuggestionsAdapter(s93 s93Var) {
        this.V1 = s93Var;
        this.t1.setAdapter(s93Var);
    }

    public void u(int i2, String str, String str2) {
        getContext().startActivity(createIntent("android.intent.action.SEARCH", null, null, str2, i2, str));
    }

    public void v() {
        if (!TextUtils.isEmpty(this.t1.getText())) {
            this.t1.setText("");
            this.t1.requestFocus();
            this.t1.setImeVisibility(true);
        } else if (this.T1) {
            l lVar = this.P1;
            if (lVar == null || !lVar.onClose()) {
                clearFocus();
                updateViewsVisibility(true);
            }
        }
    }

    public boolean w(int i2, int i3, String str) {
        n nVar = this.R1;
        if (nVar != null && nVar.onSuggestionClick(i2)) {
            return false;
        }
        launchSuggestion(i2, 0, null);
        this.t1.setImeVisibility(false);
        dismissSuggestions();
        return true;
    }

    public boolean x(int i2) {
        n nVar = this.R1;
        if (nVar != null && nVar.onSuggestionSelect(i2)) {
            return false;
        }
        rewriteQueryFromSuggestion(i2);
        return true;
    }

    public void y(@l1b CharSequence charSequence) {
        setQuery(charSequence);
    }

    public void z() {
        updateViewsVisibility(false);
        this.t1.requestFocus();
        this.t1.setImeVisibility(true);
        View.OnClickListener onClickListener = this.S1;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public SearchView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(@kya Context context, @l1b AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.D1 = new Rect();
        this.E1 = new Rect();
        this.F1 = new int[2];
        this.G1 = new int[2];
        this.i2 = new b();
        this.j2 = new c();
        this.k2 = new WeakHashMap<>();
        f fVar = new f();
        this.l2 = fVar;
        this.m2 = new g();
        h hVar = new h();
        this.n2 = hVar;
        i iVar = new i();
        this.o2 = iVar;
        j jVar = new j();
        this.p2 = jVar;
        this.q2 = new a();
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.SearchView, i2, 0);
        vfh.saveAttributeDataForStyleable(this, context, R.styleable.SearchView, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i2, 0);
        LayoutInflater.from(context).inflate(fdgVarObtainStyledAttributes.getResourceId(R.styleable.SearchView_layout, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.t1 = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.u1 = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.v1 = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.w1 = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.x1 = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.y1 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.z1 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.A1 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.H1 = imageView5;
        vfh.setBackground(viewFindViewById, fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_queryBackground));
        vfh.setBackground(viewFindViewById2, fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_submitBackground));
        imageView.setImageDrawable(fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_searchIcon));
        imageView2.setImageDrawable(fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_goIcon));
        imageView3.setImageDrawable(fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_searchIcon));
        this.I1 = fdgVarObtainStyledAttributes.getDrawable(R.styleable.SearchView_searchHintIcon);
        veg.setTooltipText(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.J1 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.SearchView_suggestionRowLayout, R.layout.abc_search_dropdown_item_icons_2line);
        this.K1 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.q2);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.m2);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(fdgVarObtainStyledAttributes.getBoolean(R.styleable.SearchView_iconifiedByDefault, true));
        int dimensionPixelSize = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.SearchView_android_maxWidth, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.N1 = fdgVarObtainStyledAttributes.getText(R.styleable.SearchView_defaultQueryHint);
        this.X1 = fdgVarObtainStyledAttributes.getText(R.styleable.SearchView_queryHint);
        int i3 = fdgVarObtainStyledAttributes.getInt(R.styleable.SearchView_android_imeOptions, -1);
        if (i3 != -1) {
            setImeOptions(i3);
        }
        int i4 = fdgVarObtainStyledAttributes.getInt(R.styleable.SearchView_android_inputType, -1);
        if (i4 != -1) {
            setInputType(i4);
        }
        setFocusable(fdgVarObtainStyledAttributes.getBoolean(R.styleable.SearchView_android_focusable, true));
        fdgVarObtainStyledAttributes.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.L1 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.M1 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.B1 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        updateViewsVisibility(this.T1);
        updateQueryHint();
    }

    private void setQuery(CharSequence charSequence) {
        this.t1.setText(charSequence);
        this.t1.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }
}
