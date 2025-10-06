package com.bytedance.sdk.openadsdk.component.reward.a;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;

/* compiled from: RewardFullDislikeManager.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final a f5236a;

    /* renamed from: b, reason: collision with root package name */
    private TTAdDislikeDialog f5237b;

    /* renamed from: c, reason: collision with root package name */
    private TTAdDislikeToast f5238c;

    public c(a aVar) {
        this.f5236a = aVar;
    }

    public void a(com.bytedance.sdk.openadsdk.component.reward.b.b bVar) {
        if (this.f5236a.V.isFinishing()) {
            return;
        }
        if (this.f5236a.w.get()) {
            this.f5238c.a(TTAdDislikeToast.getDislikeTip());
        } else {
            b(bVar);
            this.f5237b.a();
        }
    }

    public void a() {
        TTAdDislikeToast tTAdDislikeToast = this.f5238c;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.b();
        }
    }

    public void b() {
        TTAdDislikeToast tTAdDislikeToast = this.f5238c;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.c();
        }
    }

    private void b(final com.bytedance.sdk.openadsdk.component.reward.b.b bVar) {
        if (this.f5237b == null) {
            TTAdDislikeDialog tTAdDislikeDialog = new TTAdDislikeDialog(this.f5236a.V, this.f5236a.f5216a);
            this.f5237b = tTAdDislikeDialog;
            tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.c.1
                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                public void c(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                public void a(View view) {
                    c.this.f5236a.v.set(true);
                    bVar.q();
                    if (c.this.f5236a.G.b()) {
                        c.this.f5236a.G.o();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                public void b(View view) {
                    c.this.f5236a.v.set(false);
                    c.this.f5236a.G.a(bVar);
                    if (c.this.f5236a.G.d()) {
                        c.this.f5236a.G.n();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.a
                public void a(int i2, FilterWord filterWord) {
                    if (c.this.f5236a.w.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    c.this.f5236a.w.set(true);
                    c.this.c();
                }
            });
            ((FrameLayout) this.f5236a.V.findViewById(R.id.content)).addView(this.f5237b);
        }
        if (this.f5238c == null) {
            this.f5238c = new TTAdDislikeToast(this.f5236a.V);
            ((FrameLayout) this.f5236a.V.findViewById(R.id.content)).addView(this.f5238c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f5238c.a(TTAdDislikeToast.getDislikeSendTip());
    }
}
