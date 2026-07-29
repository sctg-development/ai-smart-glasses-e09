package com.watchfun.voicenotes;

import android.content.Intent;
import android.view.View;
import com.watchfun.base.BaseActivity;
import defpackage.i9;
import defpackage.nrf;

/* JADX INFO: loaded from: classes6.dex */
public class AiVoiceNoteTestActivity extends BaseActivity<i9> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        startActivity(new Intent(this, (Class<?>) VoiceNoteActivityV2.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        startActivity(new Intent(this, (Class<?>) VoiceNoteActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$3(View view) {
        startActivity(new Intent(this, (Class<?>) VoiceNoteActivityV1.class));
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i9 getViewBinding() {
        return i9.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    @nrf({"ClickableViewAccessibility"})
    public void initView() {
        super.initView();
        ((i9) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: kl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((i9) this.binding).b.setOnClickListener(new View.OnClickListener() { // from class: ll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        ((i9) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: ml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
        ((i9) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: nl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$3(view);
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @nrf({"MissingSuperCall"})
    public void onBackPressed() {
        finish();
    }
}
