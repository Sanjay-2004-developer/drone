package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {

    /* renamed from: p */
    private boolean f11604p;

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    /* renamed from: a */
    protected void mo16566a(boolean z) {
    }

    public ExpressVideoView(Context context, AbstractC2944q abstractC2944q, String str, C2729g c2729g) {
        super(context, abstractC2944q, false, str, false, false, c2729g);
        this.f11604p = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    /* renamed from: b */
    protected void mo16567b() {
        if (!this.f12086e || !C2984p.m16708b(this.f12093l)) {
            this.f12085d = false;
        }
        super.mo16567b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    /* renamed from: c */
    protected void mo16568c() {
        if (this.f11604p) {
            super.mo16568c();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.f11604p = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        if (this.f12083b != null) {
            this.f12083b.mo10654e(z);
        }
    }

    /* renamed from: d */
    public void m16569d() {
        if (this.f12091j != null) {
            C3165ad.m18358a((View) this.f12091j, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        if (this.f12090i != null && this.f12090i.getVisibility() == 0) {
            m16565r();
        } else {
            super.onWindowVisibilityChanged(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.f12090i != null && this.f12090i.getVisibility() == 0) {
            m16565r();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    /* renamed from: q */
    private void m16564q() {
        C3165ad.m18358a((View) this.f12088g, 0);
        C3165ad.m18358a((View) this.f12089h, 0);
        C3165ad.m18358a((View) this.f12091j, 8);
    }

    /* renamed from: r */
    private void m16565r() {
        m17222g();
        if (this.f12088g != null) {
            if (this.f12088g.getVisibility() == 0) {
                return;
            } else {
                C3105c.m17819a().m17823a(this.f12082a.mo16236K().m10563j(), this.f12082a.mo16236K().m10545c(), this.f12082a.mo16236K().m10542b(), this.f12089h, this.f12082a);
            }
        }
        m16564q();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f12090i != null && this.f12090i.getVisibility() == 0) {
            C3165ad.m18391e(this.f12088g);
        }
        mo16568c();
    }

    public void setShowAdInteractionView(boolean z) {
        InterfaceC1929b mo10662m;
        if (this.f12083b == null || (mo10662m = this.f12083b.mo10662m()) == null) {
            return;
        }
        mo10662m.mo10632a(z);
    }

    /* renamed from: e */
    protected void m16570e() {
        m17222g();
        C3165ad.m18358a((View) this.f12088g, 0);
    }
}
