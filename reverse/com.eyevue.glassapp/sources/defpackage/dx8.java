package defpackage;

import android.widget.ListView;

/* JADX INFO: loaded from: classes3.dex */
public class dx8 extends nh0 {
    public final ListView x1;

    public dx8(@kya ListView listView) {
        super(listView);
        this.x1 = listView;
    }

    @Override // defpackage.nh0
    public boolean canTargetScrollHorizontally(int i) {
        return false;
    }

    @Override // defpackage.nh0
    public boolean canTargetScrollVertically(int i) {
        ListView listView = this.x1;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.nh0
    public void scrollTargetBy(int i, int i2) {
        this.x1.scrollListBy(i2);
    }
}
