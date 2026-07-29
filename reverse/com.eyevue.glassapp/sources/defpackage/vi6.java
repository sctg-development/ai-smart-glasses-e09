package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class vi6 extends RecyclerView.ViewHolder {
    private vi6(@kya FrameLayout frameLayout) {
        super(frameLayout);
    }

    @kya
    public static vi6 a(@kya ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(vfh.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new vi6(frameLayout);
    }

    @kya
    public FrameLayout b() {
        return (FrameLayout) this.itemView;
    }
}
