package com.mylhyl.circledialog;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.EditText;
import com.mylhyl.circledialog.params.DialogParams;
import defpackage.b48;
import defpackage.bf1;
import defpackage.cf1;
import defpackage.df1;
import defpackage.dh;
import defpackage.ef1;
import defpackage.elb;
import defpackage.gf1;
import defpackage.hf1;
import defpackage.if1;
import defpackage.jf1;
import defpackage.kf1;
import defpackage.okb;
import defpackage.qnb;
import defpackage.qr7;
import defpackage.xg1;
import defpackage.ze1;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public Context a;
    public CircleParams b;
    public ze1 c;
    public k d;

    /* JADX INFO: renamed from: com.mylhyl.circledialog.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0272a implements View.OnClickListener {
        public ViewOnClickListenerC0272a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.b.a != null) {
                a.this.b.a.onClick(view);
            }
            a.this.d.dialogDismiss();
        }
    }

    public class b implements okb {
        public b() {
        }

        @Override // defpackage.okb
        public boolean onItemClick(View view, int i) {
            if (a.this.b.y1 == null || !a.this.b.y1.onItemClick(view, i)) {
                return false;
            }
            a.this.d.dialogDismiss();
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.d.dialogDismiss();
        }
    }

    public class d implements qnb {
        public d() {
        }

        @Override // defpackage.qnb
        public boolean onItemClick(View view, int i) {
            if (a.this.b.e == null || !a.this.b.e.onItemClick(view, i)) {
                return false;
            }
            a.this.d.dialogDismiss();
            return false;
        }
    }

    public class e implements AdapterView.OnItemClickListener {
        public e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (a.this.b.f == null || !a.this.b.f.onItemClick(adapterView, view, i, j)) {
                return;
            }
            a.this.d.dialogDismiss();
        }
    }

    public class f implements qnb {
        public f() {
        }

        @Override // defpackage.qnb
        public boolean onItemClick(View view, int i) {
            if (a.this.b.e == null || !a.this.b.e.onItemClick(view, i)) {
                return false;
            }
            a.this.d.dialogDismiss();
            return false;
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Animation animationLoadAnimation;
            a.this.c.refreshTitle();
            a.this.c.refreshContent();
            a.this.c.refreshButton();
            if (a.this.b.H.C == 0 || a.this.e() == null || (animationLoadAnimation = AnimationUtils.loadAnimation(a.this.a, a.this.b.H.C)) == null) {
                return;
            }
            a.this.e().startAnimation(animationLoadAnimation);
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.b.c != null) {
                a.this.b.c.onClick(view);
            }
            a.this.d.dialogDismiss();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.b.b != null) {
                a.this.b.b.onClick(view);
            }
            a.this.d.dialogDismiss();
        }
    }

    public class j implements View.OnClickListener {
        public final /* synthetic */ qr7 a;

        public j(qr7 qr7Var) {
            this.a = qr7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText input = this.a.getInput();
            String string = input.getText().toString();
            if (a.this.b.d == null || !a.this.b.d.onClick(string, input)) {
                return;
            }
            a.this.d.dialogDismiss();
        }
    }

    public interface k {
        void dialogAtLocation(int i, int i2);

        void dialogDismiss();

        int[] getScreenSize();

        int getStatusBarHeight();
    }

    public a(Context context, CircleParams circleParams, k kVar) {
        this.a = context;
        this.b = circleParams;
        this.d = kVar;
    }

    public static int dp2px(Context context, float f2) {
        return (int) (TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics()) + 0.5f);
    }

    private void regNegativeListener(xg1 xg1Var) {
        xg1Var.regNegativeListener(new h());
    }

    private void regNeutralListener(xg1 xg1Var) {
        xg1Var.regNeutralListener(new i());
    }

    private void regPositiveInputListener(xg1 xg1Var, qr7 qr7Var) {
        xg1Var.regPositiveListener(new j(qr7Var));
    }

    private void regPositiveListener(xg1 xg1Var) {
        xg1Var.regPositiveListener(new ViewOnClickListenerC0272a());
    }

    public void createView() {
        CircleParams circleParams = this.b;
        if (circleParams.g1 != null) {
            if1 if1Var = new if1(this.a, circleParams);
            this.c = if1Var;
            if1Var.buildBodyView();
        } else if (circleParams.j1 != 0 || circleParams.k1 != null) {
            df1 df1Var = new df1(this.a, circleParams);
            this.c = df1Var;
            df1Var.buildBodyView();
            View view = (View) this.c.getBodyView();
            elb elbVar = this.b.l1;
            if (elbVar != null) {
                elbVar.onCreateBodyView(view);
            }
        } else if (circleParams.w1 != null) {
            bf1 bf1Var = new bf1(this.a, circleParams);
            this.c = bf1Var;
            bf1Var.buildBodyView();
            ((dh) this.c.getBodyView()).regOnImageClickListener(new b());
            if (this.b.v1 != null) {
                this.c.buildCloseImgView().regOnCloseClickListener(new c());
            }
        } else if (circleParams.t1 != null) {
            jf1 jf1Var = new jf1(this.a, this.d, this.b, this.d.getScreenSize(), this.d.getStatusBarHeight());
            this.c = jf1Var;
            jf1Var.buildBodyView();
            ((b48) this.c.getBodyView()).regOnItemClickListener(new d());
        } else if (circleParams.Y != null) {
            DialogParams dialogParams = circleParams.H;
            if (dialogParams.a == 0) {
                dialogParams.a = 80;
            }
            if (dialogParams.a == 80 && dialogParams.N == -1) {
                dialogParams.N = 20;
            }
            if (circleParams.u1) {
                gf1 gf1Var = new gf1(this.a, circleParams);
                this.c = gf1Var;
                gf1Var.buildBodyView();
                ((b48) this.c.getBodyView()).regOnItemClickListener(new e());
            } else {
                hf1 hf1Var = new hf1(this.a, circleParams);
                this.c = hf1Var;
                hf1Var.buildBodyView();
                ((b48) this.c.getBodyView()).regOnItemClickListener(new f());
            }
        } else if (circleParams.Z != null) {
            kf1 kf1Var = new kf1(this.a, circleParams);
            this.c = kf1Var;
            kf1Var.buildBodyView();
        } else if (circleParams.N != null) {
            cf1 cf1Var = new cf1(this.a, circleParams);
            this.c = cf1Var;
            cf1Var.buildBodyView();
        } else if (circleParams.h1 != null) {
            ef1 ef1Var = new ef1(this.a, circleParams);
            this.c = ef1Var;
            ef1Var.buildBodyView();
        }
        xg1 xg1VarBuildButton = this.c.buildButton();
        regNegativeListener(xg1VarBuildButton);
        regNeutralListener(xg1VarBuildButton);
        if (this.b.h1 != null) {
            regPositiveInputListener(xg1VarBuildButton, (qr7) this.c.getBodyView());
        } else {
            regPositiveListener(xg1VarBuildButton);
        }
    }

    public View e() {
        return this.c.getRootView();
    }

    public void refreshView() {
        e().post(new g());
    }
}
