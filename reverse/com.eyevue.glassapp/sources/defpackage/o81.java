package defpackage;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.ProgressParams;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes5.dex */
public final class o81 extends LinearLayout {
    public DialogParams a;
    public ProgressParams b;
    public ilb c;
    public ProgressBar d;
    public TextView e;
    public Handler f;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            String str = ((int) ((o81.this.d.getProgress() / o81.this.d.getMax()) * 100.0f)) + bj7.a;
            if (o81.this.b.C.contains("%s")) {
                o81.this.e.setText(String.format(o81.this.b.C, str));
                return;
            }
            o81.this.e.setText(o81.this.b.C + str);
        }
    }

    public o81(Context context, DialogParams dialogParams, ProgressParams progressParams, ilb ilbVar) {
        super(context);
        this.a = dialogParams;
        this.b = progressParams;
        this.c = ilbVar;
        init();
    }

    private void createProgressBar() {
        ProgressParams progressParams = this.b;
        int i = progressParams.d;
        if (progressParams.a == 0) {
            if (i != 0) {
                ProgressBar progressBar = new ProgressBar(getContext());
                this.d = progressBar;
                setFieldValue(progressBar, "mOnlyIndeterminate", new Boolean(false));
                this.d.setIndeterminate(false);
                this.d.setProgressDrawableTiled(getContext().getDrawable(i));
            } else {
                this.d = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
            }
            this.b.e = ox1.q;
        } else {
            if (i != 0) {
                ProgressBar progressBar2 = new ProgressBar(getContext());
                this.d = progressBar2;
                progressBar2.setIndeterminateDrawableTiled(getContext().getDrawable(i));
            } else {
                this.d = new ProgressBar(getContext(), null, R.attr.progressBarStyle);
            }
            this.b.e = ox1.r;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.mylhyl.circledialog.a.dp2px(getContext(), this.b.e));
        int[] iArr = this.b.b;
        if (iArr != null) {
            layoutParams.setMargins(com.mylhyl.circledialog.a.dp2px(getContext(), iArr[0]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[1]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[2]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[3]));
        }
        addView(this.d, layoutParams);
    }

    private void createText() {
        TextView textView = new TextView(getContext());
        this.e = textView;
        textView.setGravity(17);
        this.e.setTextSize(this.b.L);
        this.e.setTextColor(this.b.H);
        TextView textView2 = this.e;
        textView2.setTypeface(textView2.getTypeface(), this.b.M);
        int[] iArr = this.b.c;
        if (iArr != null) {
            this.e.setPadding(com.mylhyl.circledialog.a.dp2px(getContext(), iArr[0]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[1]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[2]), com.mylhyl.circledialog.a.dp2px(getContext(), iArr[3]));
        }
        addView(this.e);
        this.e.setText(this.b.C);
        ProgressParams progressParams = this.b;
        if (progressParams.a != 0 || TextUtils.isEmpty(progressParams.C)) {
            return;
        }
        this.f = new a();
    }

    public static Field d(Class cls, String str) {
        while (cls != Object.class) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Field e(Object obj, String str) {
        return d(obj.getClass(), str);
    }

    public static void f(Field field) {
        if (Modifier.isPublic(field.getModifiers()) && Modifier.isPublic(field.getDeclaringClass().getModifiers())) {
            return;
        }
        field.setAccessible(true);
    }

    private void init() {
        setOrientation(1);
        int i = this.b.F;
        if (i == 0) {
            i = this.a.H;
        }
        setBackgroundColor(i);
        createProgressBar();
        createText();
        ilb ilbVar = this.c;
        if (ilbVar != null) {
            ilbVar.onCreateProgressView(this.d, this.e);
        }
    }

    private void onProgressChanged() {
        Handler handler = this.f;
        if (handler == null || handler.hasMessages(0)) {
            return;
        }
        this.f.sendEmptyMessage(0);
    }

    private static void setFieldValue(Object obj, String str, Object obj2) {
        Field fieldE = e(obj, str);
        if (fieldE != null) {
            f(fieldE);
            try {
                fieldE.set(obj, obj2);
                return;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return;
            }
        }
        throw new IllegalArgumentException("Could not find field [" + str + "] on target [" + obj + "]");
    }

    public synchronized void refreshProgress() {
        this.d.setMax(this.b.f);
        this.d.setProgress(this.b.m);
        this.d.setSecondaryProgress(this.b.m + 10);
        onProgressChanged();
    }
}
