package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class j7g {
    public static final int a = 0;
    public static final int b = 1;

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        public static int a(TextView textView) {
            return textView.getBreakStrategy();
        }

        @la4
        public static ColorStateList b(TextView textView) {
            return textView.getCompoundDrawableTintList();
        }

        @la4
        public static PorterDuff.Mode c(TextView textView) {
            return textView.getCompoundDrawableTintMode();
        }

        @la4
        public static int d(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        @la4
        public static void e(TextView textView, int i) {
            textView.setBreakStrategy(i);
        }

        @la4
        public static void f(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        @la4
        public static void g(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        @la4
        public static void h(TextView textView, int i) {
            textView.setHyphenationFrequency(i);
        }
    }

    @smd(24)
    public static class b {
        private b() {
        }

        @la4
        public static DecimalFormatSymbols a(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    @smd(26)
    public static class c {
        private c() {
        }

        @la4
        public static int a(TextView textView) {
            return textView.getAutoSizeMaxTextSize();
        }

        @la4
        public static int b(TextView textView) {
            return textView.getAutoSizeMinTextSize();
        }

        @la4
        public static int c(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @la4
        public static int[] d(TextView textView) {
            return textView.getAutoSizeTextAvailableSizes();
        }

        @la4
        public static int e(TextView textView) {
            return textView.getAutoSizeTextType();
        }

        @la4
        public static void f(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        @la4
        public static void g(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        @la4
        public static void h(TextView textView, int i) {
            textView.setAutoSizeTextTypeWithDefaults(i);
        }
    }

    @smd(28)
    public static class d {
        private d() {
        }

        @la4
        public static CharSequence a(PrecomputedText precomputedText) {
            return precomputedText;
        }

        @la4
        public static String[] b(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        @la4
        public static PrecomputedText.Params c(TextView textView) {
            return textView.getTextMetricsParams();
        }

        @la4
        public static void d(TextView textView, int i) {
            textView.setFirstBaselineToTopHeight(i);
        }
    }

    @smd(34)
    public static class e {
        private e() {
        }

        @la4
        public static void setLineHeight(@kya TextView textView, int i, @it5(from = 0.0d) float f) {
            textView.setLineHeight(i, f);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    @smd(26)
    public static class g implements ActionMode.Callback {
        public static final int g = 100;
        public final ActionMode.Callback a;
        public final TextView b;
        public Class<?> c;
        public Method d;
        public boolean e;
        public boolean f = false;

        public g(ActionMode.Callback callback, TextView textView) {
            this.a = callback;
            this.b = textView;
        }

        private Intent createProcessTextIntent() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        private Intent createProcessTextIntentForResolveInfo(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = createProcessTextIntent().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !isEditable(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        private List<ResolveInfo> getSupportedActivities(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (!(context instanceof Activity)) {
                return arrayList;
            }
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(createProcessTextIntent(), 0)) {
                if (isSupportedActivity(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
            return arrayList;
        }

        private boolean isEditable(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        private boolean isSupportedActivity(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        private void recomputeProcessTextMenuItems(Menu menu) {
            Context context = this.b.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (!this.f) {
                this.f = true;
                try {
                    Class<?> cls = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.c = cls;
                    this.d = cls.getDeclaredMethod("removeItemAt", Integer.TYPE);
                    this.e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.c = null;
                    this.d = null;
                    this.e = false;
                }
            }
            try {
                Method declaredMethod = (this.e && this.c.isInstance(menu)) ? this.d : menu.getClass().getDeclaredMethod("removeItemAt", Integer.TYPE);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> supportedActivities = getSupportedActivities(context, packageManager);
                for (int i = 0; i < supportedActivities.size(); i++) {
                    ResolveInfo resolveInfo = supportedActivities.get(i);
                    menu.add(0, 0, i + 100, resolveInfo.loadLabel(packageManager)).setIntent(createProcessTextIntentForResolveInfo(resolveInfo, this.b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @kya
        public ActionMode.Callback a() {
            return this.a;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            recomputeProcessTextMenuItems(menu);
            return this.a.onPrepareActionMode(actionMode, menu);
        }
    }

    private j7g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeMaxTextSize(@kya TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.a(textView);
        }
        if (textView instanceof ph0) {
            return ((ph0) textView).getAutoSizeMaxTextSize();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeMinTextSize(@kya TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.b(textView);
        }
        if (textView instanceof ph0) {
            return ((ph0) textView).getAutoSizeMinTextSize();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeStepGranularity(@kya TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.c(textView);
        }
        if (textView instanceof ph0) {
            return ((ph0) textView).getAutoSizeStepGranularity();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kya
    public static int[] getAutoSizeTextAvailableSizes(@kya TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.d(textView);
        }
        return textView instanceof ph0 ? ((ph0) textView).getAutoSizeTextAvailableSizes() : new int[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int getAutoSizeTextType(@kya TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return c.e(textView);
        }
        if (textView instanceof ph0) {
            return ((ph0) textView).getAutoSizeTextType();
        }
        return 0;
    }

    @l1b
    public static ColorStateList getCompoundDrawableTintList(@kya TextView textView) {
        fqc.checkNotNull(textView);
        return a.b(textView);
    }

    @l1b
    public static PorterDuff.Mode getCompoundDrawableTintMode(@kya TextView textView) {
        fqc.checkNotNull(textView);
        return a.c(textView);
    }

    @kya
    public static Drawable[] getCompoundDrawablesRelative(@kya TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static int getFirstBaselineToTopHeight(@kya TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static int getLastBaselineToBottomHeight(@kya TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    public static int getMaxLines(@kya TextView textView) {
        return textView.getMaxLines();
    }

    public static int getMinLines(@kya TextView textView) {
        return textView.getMinLines();
    }

    private static int getTextDirection(@kya TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    private static TextDirectionHeuristic getTextDirectionHeuristic(@kya TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(d.b(b.a(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    @kya
    public static gpc.b getTextMetricsParams(@kya TextView textView) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new gpc.b(d.c(textView));
        }
        gpc.b.a aVar = new gpc.b.a(new TextPaint(textView.getPaint()));
        aVar.setBreakStrategy(a.a(textView));
        aVar.setHyphenationFrequency(a.d(textView));
        aVar.setTextDirection(getTextDirectionHeuristic(textView));
        return aVar.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setAutoSizeTextTypeUniformWithConfiguration(@kya TextView textView, int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 27) {
            c.f(textView, i, i2, i3, i4);
        } else if (textView instanceof ph0) {
            ((ph0) textView).setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setAutoSizeTextTypeUniformWithPresetSizes(@kya TextView textView, @kya int[] iArr, int i) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 27) {
            c.g(textView, iArr, i);
        } else if (textView instanceof ph0) {
            ((ph0) textView).setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setAutoSizeTextTypeWithDefaults(@kya TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 27) {
            c.h(textView, i);
        } else if (textView instanceof ph0) {
            ((ph0) textView).setAutoSizeTextTypeWithDefaults(i);
        }
    }

    public static void setCompoundDrawableTintList(@kya TextView textView, @l1b ColorStateList colorStateList) {
        fqc.checkNotNull(textView);
        a.f(textView, colorStateList);
    }

    public static void setCompoundDrawableTintMode(@kya TextView textView, @l1b PorterDuff.Mode mode) {
        fqc.checkNotNull(textView);
        a.g(textView, mode);
    }

    public static void setCompoundDrawablesRelative(@kya TextView textView, @l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(@kya TextView textView, @l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public static void setCustomSelectionActionModeCallback(@kya TextView textView, @kya ActionMode.Callback callback) {
        textView.setCustomSelectionActionModeCallback(wrapCustomSelectionActionModeCallback(textView, callback));
    }

    public static void setFirstBaselineToTopHeight(@kya TextView textView, @nu7(from = 0) @v1d int i) {
        fqc.checkArgumentNonnegative(i);
        if (Build.VERSION.SDK_INT >= 28) {
            d.d(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void setLastBaselineToBottomHeight(@kya TextView textView, @nu7(from = 0) @v1d int i) {
        fqc.checkArgumentNonnegative(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static void setLineHeight(@kya TextView textView, @nu7(from = 0) @v1d int i) {
        fqc.checkArgumentNonnegative(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public static void setPrecomputedText(@kya TextView textView, @kya gpc gpcVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setText(d.a(gpcVar.getPrecomputedText()));
        } else {
            if (!getTextMetricsParams(textView).equalsWithoutTextDirection(gpcVar.getParams())) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
            textView.setText(gpcVar);
        }
    }

    public static void setTextAppearance(@kya TextView textView, @qnf int i) {
        textView.setTextAppearance(i);
    }

    public static void setTextMetricsParams(@kya TextView textView, @kya gpc.b bVar) {
        textView.setTextDirection(getTextDirection(bVar.getTextDirection()));
        textView.getPaint().set(bVar.getTextPaint());
        a.e(textView, bVar.getBreakStrategy());
        a.h(textView, bVar.getHyphenationFrequency());
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public static ActionMode.Callback unwrapCustomSelectionActionModeCallback(@l1b ActionMode.Callback callback) {
        return callback instanceof g ? ((g) callback).a() : callback;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public static ActionMode.Callback wrapCustomSelectionActionModeCallback(@kya TextView textView, @l1b ActionMode.Callback callback) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof g) || callback == null) ? callback : new g(callback, textView);
    }

    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(@kya TextView textView, @ui4 int i, @ui4 int i2, @ui4 int i3, @ui4 int i4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    public static void setLineHeight(@kya TextView textView, int i, @it5(from = 0.0d) float f2) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.setLineHeight(textView, i, f2);
        } else {
            setLineHeight(textView, Math.round(TypedValue.applyDimension(i, f2, textView.getResources().getDisplayMetrics())));
        }
    }
}
