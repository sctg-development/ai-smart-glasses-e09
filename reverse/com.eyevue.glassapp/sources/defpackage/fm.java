package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import com.google.android.material.timepicker.TimeModel;

/* JADX INFO: loaded from: classes4.dex */
public class fm extends Dialog {
    public static final /* synthetic */ boolean f = false;
    public final Context a;
    public e b;
    public int c;
    public int d;
    public h34 e;

    public class a extends n7g<Long> {
        public long g = 0;

        public a() {
        }

        @Override // defpackage.erh
        public int d() {
            return 24;
        }

        @Override // defpackage.erh
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public int c(Long aLong) {
            return aLong.intValue();
        }

        @Override // defpackage.erh
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Long e(int position) {
            return Long.valueOf(this.g + ((long) position));
        }

        @Override // defpackage.n7g
        @nrf({"DefaultLocale"})
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String k(int position, Long aLong) {
            return String.format(TimeModel.C, aLong);
        }

        @Override // defpackage.erh
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(RecyclerView.ViewHolder holder, int position, Long aLong) {
            fm.this.c = aLong.intValue();
        }
    }

    public class b extends n7g<Long> {
        public long g = 0;

        public b() {
        }

        @Override // defpackage.erh
        public int d() {
            return 60;
        }

        @Override // defpackage.erh
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public int c(Long aLong) {
            return aLong.intValue();
        }

        @Override // defpackage.erh
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Long e(int position) {
            return Long.valueOf(this.g + ((long) position));
        }

        @Override // defpackage.n7g
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String k(int position, Long aLong) {
            return String.format(TimeModel.C, aLong);
        }

        @Override // defpackage.erh
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(RecyclerView.ViewHolder holder, int position, Long aLong) {
            fm.this.d = aLong.intValue();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            fm.this.dismiss();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (fm.this.b != null) {
                fm.this.b.onOk(fm.this.c, fm.this.d);
            }
            fm.this.dismiss();
        }
    }

    public interface e {
        void onOk(int hour, int minute);
    }

    public fm(Context activity, final e listener) {
        super(activity, R.style.custom_dialog);
        this.a = activity;
        this.b = listener;
        initView();
    }

    private void adjustWindow() {
        Window window = getWindow();
        window.setGravity(80);
        window.getDecorView().setSystemUiVisibility(260);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
    }

    private void initView() {
        h34 h34VarInflate = h34.inflate(getLayoutInflater());
        this.e = h34VarInflate;
        setContentView(h34VarInflate.getRoot());
        this.e.f.setAdapter(new a());
        this.e.m.setAdapter(new b());
        this.e.c.setOnClickListener(new c());
        this.e.d.setOnClickListener(new d());
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adjustWindow();
        setCanceledOnTouchOutside(true);
    }

    public void setTime(int hour, int minute) {
        this.c = hour;
        this.d = minute;
        this.e.f.scrollToPosition(hour);
        this.e.m.scrollToPosition(minute);
    }
}
