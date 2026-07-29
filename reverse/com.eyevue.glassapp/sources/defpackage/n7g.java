package defpackage;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n7g<T> extends erh<T> {
    public static final int f = 13415;

    public class a extends frh {
        public a(View itemView) {
            super(itemView);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            n7g.this.getPicker().e(v);
        }
    }

    public static int getTextId() {
        return f;
    }

    @Override // defpackage.erh
    public void f(@kya frh holder, int position, T t) {
        ((TextView) holder.itemView.findViewById(f)).setText(k(position, t));
        holder.itemView.setOnClickListener(new b());
    }

    @Override // defpackage.erh
    public frh g(@kya ViewGroup parent, int viewType) {
        LinearLayout linearLayout = new LinearLayout(parent.getContext());
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(getPicker().F, b()));
        TextView textView = new TextView(parent.getContext());
        textView.setGravity(17);
        textView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        textView.setTextColor(-1);
        textView.setId(f);
        textView.setTextSize(i4f.dp2px(9.0f));
        linearLayout.addView(textView);
        return new a(linearLayout);
    }

    @Override // defpackage.erh
    public void h(RecyclerView.ViewHolder holder, float progress) {
        TextView textView = (TextView) holder.itemView.findViewById(f);
        textView.setScaleY((Math.abs(progress) * 0.6f) + 0.4f);
        textView.setScaleX((Math.abs(progress) * 0.6f) + 0.4f);
        textView.setTextColor(Color.argb((int) ((Math.abs(progress) * 135.0f) + 120.0f), 255, 255, 255));
        textView.setAlpha((Math.abs(progress) * 105.0f) + 150.0f);
    }

    public abstract String k(int position, T t);
}
