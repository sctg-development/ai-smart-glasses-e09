package com.watchfun.voicenotes.widget;

import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.watchfun.voicenotes.R;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes6.dex */
public class Jl_Dialog extends DialogFragment {
    public final String a = getClass().getSimpleName();
    public boolean b = false;
    public Builder c;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Jl_Dialog.this.c.i1 != null) {
                Jl_Dialog.this.c.i1.onClick(view, Jl_Dialog.this);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Jl_Dialog.this.c.j1 != null) {
                Jl_Dialog.this.c.j1.onClick(view, Jl_Dialog.this);
            }
        }
    }

    public interface c {
        void onClick(View view, DialogFragment dialogFragment);
    }

    public static Builder builder() {
        return new Builder();
    }

    private int getScreenHeight() {
        if (getContext() == null) {
            return 0;
        }
        return getContext().getResources().getDisplayMetrics().heightPixels;
    }

    private int getScreenWidth() {
        if (getContext() == null) {
            return 0;
        }
        return getContext().getResources().getDisplayMetrics().widthPixels;
    }

    private void initBottom(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_left);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_right);
        if (TextUtils.isEmpty(this.c.e) && TextUtils.isEmpty(this.c.f)) {
            view.findViewById(R.id.dialog_notify_ll).setVisibility(8);
            view.findViewById(R.id.line_id).setVisibility(8);
            return;
        }
        view.findViewById(R.id.dialog_notify_ll).setVisibility(0);
        view.findViewById(R.id.line_id).setVisibility(0);
        if (this.c.F != -2) {
            textView.setTextColor(this.c.F);
        }
        if (this.c.H != -2) {
            textView2.setTextColor(this.c.H);
        }
        if (!TextUtils.isEmpty(this.c.e) && TextUtils.isEmpty(this.c.f)) {
            textView.setVisibility(0);
            textView.setText(this.c.e);
        } else if (!TextUtils.isEmpty(this.c.e) || TextUtils.isEmpty(this.c.f)) {
            textView2.setVisibility(0);
            textView2.setText(this.c.f);
            view.findViewById(R.id.divider_id).setVisibility(0);
            textView.setVisibility(0);
            textView.setText(this.c.e);
        } else {
            textView2.setVisibility(0);
            textView2.setText(this.c.f);
        }
        textView.setOnClickListener(new a());
        textView2.setOnClickListener(new b());
    }

    private void initContent(View view) {
        RelativeLayout relativeLayout;
        if (this.c.Q == null && this.c.N == 0) {
            relativeLayout = null;
        } else {
            relativeLayout = (RelativeLayout) view.findViewById(R.id.dialog_content_container);
            relativeLayout.setVisibility(0);
            relativeLayout.removeAllViews();
        }
        if (this.c.Q != null) {
            ViewGroup viewGroup = (ViewGroup) this.c.Q.getParent();
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            relativeLayout.addView(this.c.Q, layoutParams);
            return;
        }
        if (this.c.N != 0) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.c.N, (ViewGroup) relativeLayout, false);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewInflate.getLayoutParams();
            layoutParams2.addRule(13);
            view.setLayoutParams(layoutParams2);
            relativeLayout.addView(viewInflate);
            return;
        }
        if (!TextUtils.isEmpty(this.c.m) || this.c.h1) {
            view.findViewById(R.id.content_parent).setVisibility(0);
            if (!TextUtils.isEmpty(this.c.m)) {
                TextView textView = (TextView) view.findViewById(R.id.tv_content);
                textView.setVisibility(0);
                textView.setText(this.c.m);
                textView.setGravity(this.c.M);
                if (this.c.L != -2) {
                    textView.setTextColor(this.c.L);
                }
            }
            ((ProgressBar) view.findViewById(R.id.progressBar)).setVisibility(this.c.h1 ? 0 : 8);
        }
    }

    private void initHeader(View view) {
        if (TextUtils.isEmpty(this.c.d)) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        textView.setVisibility(0);
        textView.setText(this.c.d);
        if (this.c.C != -2) {
            textView.setTextColor(this.c.C);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        this.b = false;
        super.dismissAllowingStateLoss();
    }

    public Builder getBuilder() {
        return this.c;
    }

    public void intiDefaultDialog(View view) {
        if (this.c.X != -2) {
            view.findViewById(R.id.ll_dialog_container).setBackgroundColor(this.c.X);
        }
        initHeader(view);
        initContent(view);
        initBottom(view);
    }

    public boolean isShow() {
        return this.b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getDialog().getWindow() != null) {
            WindowManager.LayoutParams attributes = getDialog().getWindow().getAttributes();
            if (this.c.a != 0) {
                attributes.windowAnimations = this.c.a;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        View viewInflate;
        if (this.c == null && bundle != null && bundle.getParcelable("builder") != null) {
            this.c = (Builder) bundle.get("builder");
        }
        Builder builder = this.c;
        if (builder == null || builder.b == 0) {
            Builder builder2 = this.c;
            if (builder2 == null || builder2.c == null) {
                viewInflate = layoutInflater.inflate(R.layout.dialog_ai_voice_note_container, viewGroup, false);
                intiDefaultDialog(viewInflate);
            } else {
                viewInflate = layoutInflater.inflate(R.layout.dialog_ai_voice_note_container, viewGroup, false);
                ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.ll_dialog_container);
                viewGroup2.removeAllViews();
                ViewGroup viewGroup3 = (ViewGroup) this.c.c.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeAllViews();
                }
                viewGroup2.addView(this.c.c);
            }
        } else {
            viewInflate = layoutInflater.inflate(this.c.b, viewGroup, false);
        }
        getDialog().requestWindowFeature(1);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.b = false;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.b = false;
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        this.b = true;
        super.onResume();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@kya Bundle bundle) {
        bundle.putParcelable("builder", this.c);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.5f;
        attributes.flags |= 2;
        attributes.width = this.c.Y < 0.0f ? -2 : (int) (this.c.Y * getScreenWidth());
        attributes.height = this.c.Z >= 0.0f ? (int) (this.c.Z * getScreenHeight()) : -2;
        window.getDecorView().getRootView().setBackgroundColor(0);
        window.setAttributes(attributes);
        setCancelable(this.c.g1);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        this.b = true;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public static class Builder implements Parcelable {
        public static final Parcelable.Creator<Builder> CREATOR = new a();
        public int C;
        public int F;
        public int H;
        public int L;
        public int M;
        public int N;
        public View Q;
        public int X;
        public float Y;
        public float Z;
        public int a;
        public int b;
        public View c;
        public String d;
        public String e;
        public String f;
        public boolean g1;
        public boolean h1;
        public c i1;
        public c j1;
        public String m;

        public class a implements Parcelable.Creator<Builder> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Builder createFromParcel(Parcel parcel) {
                return new Builder(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Builder[] newArray(int i) {
                return new Builder[i];
            }
        }

        public Builder() {
            this.C = -2;
            this.F = -2;
            this.H = -2;
            this.L = -2;
            this.M = 17;
            this.X = -2;
            this.Y = -1.0f;
            this.Z = -1.0f;
            this.g1 = true;
            this.h1 = false;
        }

        public Builder animations(int i) {
            this.a = i;
            return this;
        }

        public Builder backgroundColor(int i) {
            this.X = i;
            return this;
        }

        public Jl_Dialog build() {
            Jl_Dialog jl_Dialog = new Jl_Dialog();
            jl_Dialog.c = this;
            return jl_Dialog;
        }

        public Builder cancel(boolean z) {
            this.g1 = z;
            return this;
        }

        public Builder container(int i) {
            this.b = i;
            return this;
        }

        public Builder containerView(View view) {
            this.c = view;
            return this;
        }

        public Builder content(String str) {
            this.m = str;
            return this;
        }

        public Builder contentColor(int i) {
            this.L = i;
            return this;
        }

        public Builder contentGravity(int i) {
            this.M = i;
            return this;
        }

        public Builder contentLayoutRes(int i) {
            this.N = i;
            return this;
        }

        public Builder contentLayoutView(View view) {
            this.Q = view;
            return this;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Builder height(float f) {
            this.Z = f;
            return this;
        }

        public Builder left(String str) {
            this.e = str;
            return this;
        }

        public Builder leftClickListener(c cVar) {
            this.i1 = cVar;
            return this;
        }

        public Builder leftColor(int i) {
            this.F = i;
            return this;
        }

        public Builder right(String str) {
            this.f = str;
            return this;
        }

        public Builder rightClickListener(c cVar) {
            this.j1 = cVar;
            return this;
        }

        public Builder rightColor(int i) {
            this.H = i;
            return this;
        }

        public Builder showProgressBar(boolean z) {
            this.h1 = z;
            return this;
        }

        public Builder title(String str) {
            this.d = str;
            return this;
        }

        public Builder titleColor(int i) {
            this.C = i;
            return this;
        }

        public Builder width(float f) {
            this.Y = f;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeString(this.d);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            parcel.writeString(this.m);
            parcel.writeInt(this.C);
            parcel.writeInt(this.F);
            parcel.writeInt(this.H);
            parcel.writeInt(this.L);
            parcel.writeInt(this.M);
            parcel.writeInt(this.N);
            parcel.writeInt(this.X);
            parcel.writeByte(this.g1 ? (byte) 1 : (byte) 0);
        }

        public Builder(Parcel parcel) {
            this.C = -2;
            this.F = -2;
            this.H = -2;
            this.L = -2;
            this.M = 17;
            this.X = -2;
            this.Y = -1.0f;
            this.Z = -1.0f;
            this.g1 = true;
            this.h1 = false;
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = (View) parcel.readParcelable(View.class.getClassLoader());
            this.d = parcel.readString();
            this.e = parcel.readString();
            this.f = parcel.readString();
            this.m = parcel.readString();
            this.C = parcel.readInt();
            this.F = parcel.readInt();
            this.H = parcel.readInt();
            this.L = parcel.readInt();
            this.M = parcel.readInt();
            this.N = parcel.readInt();
            this.Q = (View) parcel.readParcelable(View.class.getClassLoader());
            this.X = parcel.readInt();
            this.g1 = parcel.readByte() != 0;
            this.i1 = (c) parcel.readParcelable(c.class.getClassLoader());
            this.j1 = (c) parcel.readParcelable(c.class.getClassLoader());
        }
    }
}
