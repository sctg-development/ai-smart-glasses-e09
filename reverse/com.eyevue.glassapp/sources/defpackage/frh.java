package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class frh extends RecyclerView.ViewHolder {
    public frh(View itemView) {
        super(itemView);
    }

    private final frh setBackgroundColor(@m92 int color) {
        this.itemView.setBackgroundColor(color);
        return this;
    }

    public final frh a(int height) {
        if (this.itemView.getLayoutParams() == null) {
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, height));
        } else {
            this.itemView.getLayoutParams().width = -1;
            this.itemView.getLayoutParams().height = height;
        }
        return this;
    }
}
