package com.eyevue.common.widget.bottomnav;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.eyevue.common.R;
import defpackage.lub;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BottomBarLayout extends LinearLayout implements ViewPager.j {
    public ViewPager a;
    public final List<BottomBarItem> b;
    public int c;
    public boolean d;
    public b e;

    public class a implements View.OnClickListener {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (BottomBarLayout.this.a == null) {
                if (BottomBarLayout.this.e != null) {
                    BottomBarLayout.this.e.onItemSelected(BottomBarLayout.this.getBottomItem(this.a), BottomBarLayout.this.c, this.a);
                }
                BottomBarLayout.this.updateTabState(this.a);
            } else if (this.a != BottomBarLayout.this.c) {
                BottomBarLayout.this.a.setCurrentItem(this.a, BottomBarLayout.this.d);
            } else if (BottomBarLayout.this.e != null) {
                BottomBarLayout.this.e.onItemSelected(BottomBarLayout.this.getBottomItem(this.a), BottomBarLayout.this.c, this.a);
            }
        }
    }

    public interface b {
        void onItemSelected(BottomBarItem bottomBarItem, int previousPosition, int currentPosition);
    }

    public BottomBarLayout(Context context) {
        this(context, null);
    }

    private void init() {
        this.b.clear();
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        for (int i = 0; i < childCount; i++) {
            if (!(getChildAt(i) instanceof BottomBarItem)) {
                throw new IllegalArgumentException("BottomBarLayout的子View必须是BottomBarItem");
            }
            BottomBarItem bottomBarItem = (BottomBarItem) getChildAt(i);
            this.b.add(bottomBarItem);
            bottomBarItem.setOnClickListener(new a(i));
        }
        if (this.c < this.b.size()) {
            this.b.get(this.c).refreshTab(true);
        }
    }

    private void resetState() {
        if (this.c >= this.b.size() || !this.b.get(this.c).isSelected()) {
            return;
        }
        this.b.get(this.c).refreshTab(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTabState(int position) {
        resetState();
        this.c = position;
        this.b.get(position).refreshTab(true);
    }

    public void addItem(BottomBarItem item) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        item.setLayoutParams(layoutParams);
        addView(item);
        init();
    }

    public BottomBarItem getBottomItem(int position) {
        return this.b.get(position);
    }

    public int getCurrentItem() {
        return this.c;
    }

    public void hideMsg(int position) {
        this.b.get(position).hideMsg();
    }

    public void hideNotify(int position) {
        this.b.get(position).hideNotify();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageSelected(int position) {
        resetState();
        this.b.get(position).refreshTab(true);
        b bVar = this.e;
        if (bVar != null) {
            bVar.onItemSelected(getBottomItem(position), this.c, position);
        }
        this.c = position;
    }

    public void removeItem(int position) {
        if (position < 0 || position >= this.b.size()) {
            return;
        }
        if (this.b.contains(this.b.get(position))) {
            resetState();
            removeViewAt(position);
            init();
        }
    }

    public void setCurrentItem(int currentItem) {
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            viewPager.setCurrentItem(currentItem, this.d);
            return;
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.onItemSelected(getBottomItem(currentItem), this.c, currentItem);
        }
        updateTabState(currentItem);
    }

    public void setMsg(int position, String msg) {
        this.b.get(position).setMsg(msg);
    }

    public void setOnItemSelectedListener(b onItemSelectedListener) {
        this.e = onItemSelectedListener;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int orientation) {
        super.setOrientation(orientation);
    }

    public void setSmoothScroll(boolean smoothScroll) {
        this.d = smoothScroll;
    }

    public void setUnread(int position, int unreadNum) {
        this.b.get(position).setUnreadNum(unreadNum);
    }

    public void setViewPager(ViewPager viewPager) {
        lub adapter;
        this.a = viewPager;
        if (viewPager != null && (adapter = viewPager.getAdapter()) != null && adapter.getCount() != getChildCount()) {
            throw new IllegalArgumentException("LinearLayout的子View数量必须和ViewPager条目数量一致");
        }
        ViewPager viewPager2 = this.a;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(this);
        }
    }

    public void showNotify(int position) {
        this.b.get(position).showNotify();
    }

    public BottomBarLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BottomBarLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.b = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.BottomBarLayout);
        this.d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomBarLayout_smoothScroll, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
