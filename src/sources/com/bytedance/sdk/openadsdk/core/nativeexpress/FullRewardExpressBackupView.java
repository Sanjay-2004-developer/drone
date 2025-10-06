package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public class FullRewardExpressBackupView extends BackupView {

    /* renamed from: a */
    private FrameLayout f11605a;

    /* renamed from: m */
    private NativeExpressView f11606m;

    /* renamed from: n */
    private FrameLayout f11607n;

    public FullRewardExpressBackupView(Context context) {
        super(context);
        this.f11570b = context;
    }

    /* renamed from: a */
    public void m16573a(AbstractC2944q abstractC2944q, NativeExpressView nativeExpressView) {
        C2528l.m13477b("FullRewardExpressBackupView", "show backup view");
        if (abstractC2944q == null) {
            return;
        }
        setBackgroundColor(-1);
        this.f11571c = abstractC2944q;
        this.f11606m = nativeExpressView;
        if (abstractC2944q.mo16293aS() == 7) {
            this.f11574f = "rewarded_video";
        } else {
            this.f11574f = "fullscreen_interstitial_ad";
        }
        m16571b();
        this.f11606m.addView(this, new ViewGroup.LayoutParams(-2, -2));
    }

    /* renamed from: b */
    private void m16571b() {
        this.f11575g = C3165ad.m18372b(this.f11570b, this.f11606m.getExpectExpressWidth());
        this.f11576h = C3165ad.m18372b(this.f11570b, this.f11606m.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f11575g, this.f11576h);
        }
        layoutParams.width = this.f11575g;
        layoutParams.height = this.f11576h;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.f11571c.mo16218B();
        m16572c();
    }

    /* renamed from: c */
    private void m16572c() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(this.f11570b);
        this.f11605a = pAGFrameLayout;
        addView(pAGFrameLayout, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(this.f11570b);
        this.f11607n = pAGFrameLayout2;
        this.f11605a.addView(pAGFrameLayout2, new FrameLayout.LayoutParams(-1, -1));
        this.f11607n.removeAllViews();
    }

    public FrameLayout getVideoContainer() {
        return this.f11607n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    protected void mo14087a(View view, int i2, C2940m c2940m) {
        NativeExpressView nativeExpressView = this.f11606m;
        if (nativeExpressView != null) {
            nativeExpressView.mo11426a(view, i2, c2940m);
        }
    }

    public View getBackupContainerBackgroundView() {
        return this.f11605a;
    }
}
