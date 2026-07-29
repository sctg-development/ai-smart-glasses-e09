package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class mih {
    public Interpolator c;
    public nih d;
    public boolean e;
    public long b = -1;
    public final oih f = new a();
    public final ArrayList<lih> a = new ArrayList<>();

    public class a extends oih {
        public boolean a = false;
        public int b = 0;

        public a() {
        }

        public void a() {
            this.b = 0;
            this.a = false;
            mih.this.a();
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationEnd(View view) {
            int i = this.b + 1;
            this.b = i;
            if (i == mih.this.a.size()) {
                nih nihVar = mih.this.d;
                if (nihVar != null) {
                    nihVar.onAnimationEnd(null);
                }
                a();
            }
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationStart(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            nih nihVar = mih.this.d;
            if (nihVar != null) {
                nihVar.onAnimationStart(null);
            }
        }
    }

    public void a() {
        this.e = false;
    }

    public void cancel() {
        if (this.e) {
            Iterator<lih> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.e = false;
        }
    }

    public mih play(lih lihVar) {
        if (!this.e) {
            this.a.add(lihVar);
        }
        return this;
    }

    public mih playSequentially(lih lihVar, lih lihVar2) {
        this.a.add(lihVar);
        lihVar2.setStartDelay(lihVar.getDuration());
        this.a.add(lihVar2);
        return this;
    }

    public mih setDuration(long j) {
        if (!this.e) {
            this.b = j;
        }
        return this;
    }

    public mih setInterpolator(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public mih setListener(nih nihVar) {
        if (!this.e) {
            this.d = nihVar;
        }
        return this;
    }

    public void start() {
        if (this.e) {
            return;
        }
        for (lih lihVar : this.a) {
            long j = this.b;
            if (j >= 0) {
                lihVar.setDuration(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                lihVar.setInterpolator(interpolator);
            }
            if (this.d != null) {
                lihVar.setListener(this.f);
            }
            lihVar.start();
        }
        this.e = true;
    }
}
