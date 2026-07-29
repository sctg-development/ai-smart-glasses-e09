package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.haibin.calendarview.DefaultYearView;
import com.haibin.calendarview.YearView;
import com.haibin.calendarview.b;

/* JADX INFO: loaded from: classes5.dex */
public final class h0i extends com.haibin.calendarview.a<kia> {
    public b f;
    public int g;
    public int h;

    public static class a extends RecyclerView.ViewHolder {
        public YearView a;

        public a(View view, b bVar) {
            super(view);
            YearView yearView = (YearView) view;
            this.a = yearView;
            yearView.setup(bVar);
        }
    }

    public h0i(Context context) {
        super(context);
    }

    @Override // com.haibin.calendarview.a
    public RecyclerView.ViewHolder f(ViewGroup viewGroup, int i) {
        View defaultYearView;
        if (TextUtils.isEmpty(this.f.Y())) {
            defaultYearView = new DefaultYearView(this.e);
        } else {
            try {
                defaultYearView = (YearView) this.f.X().getConstructor(Context.class).newInstance(this.e);
            } catch (Exception e) {
                e.printStackTrace();
                defaultYearView = new DefaultYearView(this.e);
            }
        }
        defaultYearView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        return new a(defaultYearView, this.f);
    }

    @Override // com.haibin.calendarview.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void e(RecyclerView.ViewHolder viewHolder, kia kiaVar, int i) {
        YearView yearView = ((a) viewHolder).a;
        yearView.a(kiaVar.d(), kiaVar.c());
        yearView.b(this.g, this.h);
    }

    public final void h(int i, int i2) {
        this.g = i;
        this.h = i2;
    }

    public final void i(b bVar) {
        this.f = bVar;
    }
}
