package com.platon.offlinesdk.ivw.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.platon.offlinesdk.R;
import defpackage.bib;
import defpackage.ds6;
import defpackage.kya;
import defpackage.l1b;
import defpackage.y42;

/* JADX INFO: loaded from: classes5.dex */
public class LocalAudioFragment extends Fragment {
    public static final int H = 1024;
    public View a;
    public y42 b;
    public TextView d;
    public TextView e;
    public TextView f;
    public String m;
    public int c = 0;
    public String C = "";
    public String F = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LocalAudioFragment.this.showFileChooser();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LocalAudioFragment.this.start();
        }
    }

    private void initClickListener() {
        this.e.setOnClickListener(new a());
        this.f.setOnClickListener(new b());
    }

    private void initView() {
        this.d = (TextView) this.a.findViewById(R.id.tv_path);
        this.e = (TextView) this.a.findViewById(R.id.tv_load_audio);
        this.f = (TextView) this.a.findViewById(R.id.tv_start);
        this.m = bib.a + "ivw/wav/";
        initClickListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFileChooser() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        startActivityForResult(intent, 1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start() {
        y42 y42Var;
        if (this.c == 0) {
            this.F = this.d.getText().toString();
        }
        if (this.F.isEmpty() && (y42Var = this.b) != null) {
            y42Var.codingMsg("请选择需要传入的音频路径");
            return;
        }
        if (!this.C.endsWith(".pcm") && !this.C.endsWith(".PCM")) {
            this.b.codingMsg("当前文件不是 pcm 或者 PCM 格式，请先解码");
            return;
        }
        y42 y42Var2 = this.b;
        if (y42Var2 != null) {
            y42Var2.start(this.C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @l1b Intent intent) {
        if (i == 1024 && intent != null) {
            String fileAbsolutePath = ds6.getFileAbsolutePath(getContext(), intent.getData());
            setFilePath(fileAbsolutePath);
            this.C = fileAbsolutePath;
            this.d.setText(fileAbsolutePath);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        this.a = LayoutInflater.from(getContext()).inflate(R.layout.fragment_local_ivw, viewGroup, false);
        initView();
        return this.a;
    }

    public void setCodingListener(y42 y42Var) {
        this.b = y42Var;
    }

    public void setFilePath(String str) {
        this.F = str;
    }
}
