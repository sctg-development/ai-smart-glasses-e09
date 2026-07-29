package defpackage;

import com.yanzhenjie.recyclerview.SwipeMenuLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class msf {
    public static final int d = 0;
    public static final int e = 1;
    public SwipeMenuLayout a;
    public int b = 0;
    public List<psf> c = new ArrayList(2);

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public msf(SwipeMenuLayout swipeMenuLayout) {
        this.a = swipeMenuLayout;
    }

    public void addMenuItem(psf psfVar) {
        this.c.add(psfVar);
    }

    public List<psf> getMenuItems() {
        return this.c;
    }

    public int getOrientation() {
        return this.b;
    }

    public boolean hasMenuItems() {
        return !this.c.isEmpty();
    }

    public void removeMenuItem(psf psfVar) {
        this.c.remove(psfVar);
    }

    public void setOpenPercent(@it5(from = 0.1d, to = 1.0d) float f) {
        this.a.setOpenPercent(f);
    }

    public void setOrientation(int i) {
        this.b = i;
    }

    public void setScrollerDuration(@nu7(from = 1) int i) {
        this.a.setScrollerDuration(i);
    }
}
