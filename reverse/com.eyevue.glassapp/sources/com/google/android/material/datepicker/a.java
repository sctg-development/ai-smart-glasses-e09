package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.R;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.kya;
import defpackage.l1b;
import defpackage.o7g;
import defpackage.rwg;
import defpackage.s7h;
import defpackage.zh3;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends o7g {
    public static final int m = 1000;

    @kya
    public final TextInputLayout a;
    public final DateFormat b;
    public final CalendarConstraints c;
    public final String d;
    public final Runnable e;
    public Runnable f;

    public a(final String str, DateFormat dateFormat, @kya TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.b = dateFormat;
        this.a = textInputLayout;
        this.c = calendarConstraints;
        this.d = textInputLayout.getContext().getString(R.string.mtrl_picker_out_of_range);
        this.e = new Runnable() { // from class: th3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0(str);
            }
        };
    }

    private Runnable createRangeErrorCallback(final long j) {
        return new Runnable() { // from class: uh3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$createRangeErrorCallback$1(j);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createRangeErrorCallback$1(long j) {
        this.a.setError(String.format(this.d, sanitizeDateString(zh3.c(j))));
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(String str) {
        TextInputLayout textInputLayout = this.a;
        DateFormat dateFormat = this.b;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(R.string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_use), sanitizeDateString(str)) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_example), sanitizeDateString(dateFormat.format(new Date(s7h.o().getTimeInMillis())))));
        c();
    }

    private String sanitizeDateString(String str) {
        return str.replace(' ', rwg.g);
    }

    public void c() {
    }

    public abstract void d(@l1b Long l);

    @Override // defpackage.o7g, android.text.TextWatcher
    public void onTextChanged(@kya CharSequence charSequence, int i, int i2, int i3) {
        this.a.removeCallbacks(this.e);
        this.a.removeCallbacks(this.f);
        this.a.setError(null);
        d(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.b.parse(charSequence.toString());
            this.a.setError(null);
            long time = date.getTime();
            if (this.c.getDateValidator().isValid(time) && this.c.n(time)) {
                d(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableCreateRangeErrorCallback = createRangeErrorCallback(time);
            this.f = runnableCreateRangeErrorCallback;
            runValidation(this.a, runnableCreateRangeErrorCallback);
        } catch (ParseException unused) {
            runValidation(this.a, this.e);
        }
    }

    public void runValidation(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000L);
    }
}
