package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;

/* compiled from: RewardFullDislikeManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.c */
/* loaded from: classes2.dex */
public class C2786c {

    /* renamed from: a */
    private final C2784a f10121a;

    /* renamed from: b */
    private TTAdDislikeDialog f10122b;

    /* renamed from: c */
    private TTAdDislikeToast f10123c;

    public C2786c(C2784a c2784a) {
        this.f10121a = c2784a;
    }

    /* renamed from: a */
    public void m14728a(AbstractC2800b abstractC2800b) {
        if (this.f10121a.f10090V.isFinishing()) {
            return;
        }
        if (this.f10121a.f10116w.get()) {
            this.f10123c.m14495a(TTAdDislikeToast.getDislikeTip());
        } else {
            m14725b(abstractC2800b);
            this.f10122b.m14484a();
        }
    }

    /* renamed from: a */
    public void m14727a() {
        TTAdDislikeToast tTAdDislikeToast = this.f10123c;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.m14496b();
        }
    }

    /* renamed from: b */
    public void m14729b() {
        TTAdDislikeToast tTAdDislikeToast = this.f10123c;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.m14497c();
        }
    }

    /* renamed from: b */
    private void m14725b(final AbstractC2800b abstractC2800b) {
        if (this.f10122b == null) {
            TTAdDislikeDialog tTAdDislikeDialog = new TTAdDislikeDialog(this.f10121a.f10090V, this.f10121a.f10094a);
            this.f10122b = tTAdDislikeDialog;
            tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.InterfaceC2750a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.c.1
                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: c */
                public void mo13744c(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: a */
                public void mo13742a(View view) {
                    C2786c.this.f10121a.f10115v.set(true);
                    abstractC2800b.m15083q();
                    if (C2786c.this.f10121a.f10075G.m14893b()) {
                        C2786c.this.f10121a.f10075G.m14909o();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: b */
                public void mo13743b(View view) {
                    C2786c.this.f10121a.f10115v.set(false);
                    C2786c.this.f10121a.f10075G.m14883a(abstractC2800b);
                    if (C2786c.this.f10121a.f10075G.m14897d()) {
                        C2786c.this.f10121a.f10075G.m14908n();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: a */
                public void mo13741a(int i2, FilterWord filterWord) {
                    if (C2786c.this.f10121a.f10116w.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    C2786c.this.f10121a.f10116w.set(true);
                    C2786c.this.m14726c();
                }
            });
            ((FrameLayout) this.f10121a.f10090V.findViewById(R.id.content)).addView(this.f10122b);
        }
        if (this.f10123c == null) {
            this.f10123c = new TTAdDislikeToast(this.f10121a.f10090V);
            ((FrameLayout) this.f10121a.f10090V.findViewById(R.id.content)).addView(this.f10123c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m14726c() {
        this.f10123c.m14495a(TTAdDislikeToast.getDislikeSendTip());
    }
}
