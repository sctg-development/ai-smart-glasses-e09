package com.eyevue.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class CustomRecyclerView extends RecyclerView {
    public final Context a;
    public RecyclerView.ItemDecoration b;
    public boolean c;
    public int d;
    public int e;
    public int f;

    public class a extends RecyclerView.ItemDecoration {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@kya Rect outRect, @kya View view, @kya RecyclerView parent, @kya RecyclerView.State state) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int itemCount = parent.getAdapter() != null ? parent.getAdapter().getItemCount() : 0;
            if (childAdapterPosition == 0) {
                outRect.left = CustomRecyclerView.this.d;
                outRect.right = CustomRecyclerView.this.f;
            } else if (childAdapterPosition == itemCount - 1) {
                outRect.right = CustomRecyclerView.this.e;
            } else {
                outRect.right = CustomRecyclerView.this.f;
            }
        }
    }

    public CustomRecyclerView(@kya Context context) {
        super(context);
        this.c = false;
        this.a = context;
    }

    private void addDecoration() {
        if (this.b == null) {
            this.b = new a();
        }
        if (this.c) {
            return;
        }
        addItemDecoration(this.b);
        this.c = true;
    }

    private void init() {
        Context context = this.a;
        if (context != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(0);
            setLayoutManager(linearLayoutManager);
        }
    }

    private void initAttributeSet(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.CustomRecyclerView);
        this.d = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomRecyclerView_custom_first_margin_left, 0.0f);
        this.e = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomRecyclerView_custom_last_margin_right, 0.0f);
        this.f = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomRecyclerView_custom_item_margin, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    public int getFirstMarginLeft() {
        return this.d;
    }

    public int getItemMargin() {
        return this.f;
    }

    public int getLastMarginRight() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(@l1b RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
        addDecoration();
    }

    public void setAdapter(@l1b RecyclerView.Adapter adapter, RecyclerView.ItemDecoration itemDecoration) {
        super.setAdapter(adapter);
        this.b = itemDecoration;
        addDecoration();
    }

    public CustomRecyclerView(@kya Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        this.c = false;
        this.a = context;
        initAttributeSet(attrs);
    }

    public CustomRecyclerView(@kya Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.c = false;
        this.a = context;
        initAttributeSet(attrs);
    }
}
