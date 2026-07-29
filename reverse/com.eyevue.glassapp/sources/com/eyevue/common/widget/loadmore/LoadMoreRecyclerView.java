package com.eyevue.common.widget.loadmore;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import com.eyevue.common.widget.loadmore.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.ddd;

/* JADX INFO: loaded from: classes4.dex */
public class LoadMoreRecyclerView extends SmartRefreshLayout {
    public BaseRecyclerView H2;
    public boolean I2;

    public LoadMoreRecyclerView(Context context) {
        super(context);
        this.I2 = true;
        addDefaultView(context);
    }

    private void addDefaultView(Context context) {
        addView(createHeader(context));
        addView(createFooter(context));
        addView(createRecyclerView(context));
        setDefaultValue();
    }

    private ClassicsFooter createFooter(Context context) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        ClassicsFooter classicsFooter = new ClassicsFooter(context);
        classicsFooter.setLayoutParams(layoutParams);
        return classicsFooter;
    }

    private MaterialHeader createHeader(Context context) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        MaterialHeader materialHeader = new MaterialHeader(context);
        materialHeader.setSize(1);
        materialHeader.setLayoutParams(layoutParams);
        materialHeader.setColorSchemeColors(getResources().getColor(R.color.base_purple, null), getResources().getColor(R.color.blue_558CFF, null), getResources().getColor(R.color.black, null));
        return materialHeader;
    }

    private View createRecyclerView(Context context) {
        ddd dddVarInflate = ddd.inflate(LayoutInflater.from(context), this, false);
        this.H2 = dddVarInflate.b;
        return dddVarInflate.getRoot();
    }

    private void setDefaultValue() {
        setEnableHeaderTranslationContent(false);
        setEnableAutoLoadMore(true);
        setEnableLoadMoreWhenContentNotFull(false);
    }

    public RecyclerView getRecyclerView() {
        if (this.H2 == null) {
            this.H2 = (BaseRecyclerView) findViewById(R.id.recyclerView);
        }
        return this.H2;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (this.I2) {
            return super.onInterceptTouchEvent(ev);
        }
        return false;
    }

    public void removeHeaderView() {
        setEnableRefresh(false);
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, android.view.View
    public void setNestedScrollingEnabled(boolean enabled) {
        this.I2 = enabled;
    }

    public void updateHasMore(boolean hasMore) {
        setNoMoreData(!hasMore);
    }

    public LoadMoreRecyclerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.I2 = true;
        addDefaultView(context);
    }
}
