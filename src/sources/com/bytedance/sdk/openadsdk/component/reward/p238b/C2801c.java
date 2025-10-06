package com.bytedance.sdk.openadsdk.component.reward.p238b;

import android.content.Context;
import android.graphics.Color;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.view.C2838a;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: RewardFullLandingPageType.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.c */
/* loaded from: classes2.dex */
public class C2801c extends AbstractC2800b {
    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: a */
    public void mo15066a(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: e */
    public boolean mo15071e() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: g */
    public void mo15073g() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: h */
    public RFEndCardBackUpLayout mo15074h() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: k */
    public int mo15077k() {
        return 16;
    }

    public C2801c(C2784a c2784a) {
        super(c2784a);
    }

    /* renamed from: a */
    public static boolean m15095a(AbstractC2944q abstractC2944q) {
        return C2942o.m16150b(abstractC2944q) || C2942o.m16152c(abstractC2944q);
    }

    /* renamed from: a */
    public static void m15094a(AbstractC2944q abstractC2944q, FrameLayout frameLayout) {
        if (C2942o.m16150b(abstractC2944q)) {
            m15098c(frameLayout);
        } else if (C2942o.m16152c(abstractC2944q)) {
            m15100d(frameLayout);
        } else {
            m15058b(frameLayout);
        }
    }

    /* renamed from: c */
    static void m15098c(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setOrientation(1);
        frameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(C3174i.f13089E);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout.addView(pAGFrameLayout, layoutParams);
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(context);
        pAGFrameLayout2.setId(C3174i.f13198j);
        pAGFrameLayout.addView(pAGFrameLayout2, new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout2.addView(m15057a(context));
        PAGFrameLayout pAGFrameLayout3 = new PAGFrameLayout(context);
        pAGFrameLayout3.setId(C3174i.f13205q);
        pAGFrameLayout3.setVisibility(8);
        pAGFrameLayout3.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        pAGFrameLayout2.addView(pAGFrameLayout3, layoutParams2);
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(C3174i.f13206r);
        pAGImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        pAGFrameLayout3.addView(pAGImageView, new FrameLayout.LayoutParams(-1, -1));
        C2838a.m15327b(pAGFrameLayout);
        PAGFrameLayout pAGFrameLayout4 = new PAGFrameLayout(context);
        pAGFrameLayout4.setId(C3174i.f13207s);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        pAGLinearLayout.addView(pAGFrameLayout4, layoutParams3);
        pAGFrameLayout4.addView(m15096b(context));
        LinearLayout m15097c = m15097c(context);
        m15097c.setBackgroundColor(Color.parseColor("#70161823"));
        pAGFrameLayout4.addView(m15097c);
        m15097c.addView(m15099d(context));
        C2838a.m15326a(pAGFrameLayout4);
    }

    /* renamed from: b */
    private static SSWebView m15096b(Context context) {
        SSWebView sSWebView = new SSWebView(context);
        sSWebView.setId(C3174i.f13208t);
        sSWebView.setLayerType(2, null);
        sSWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return sSWebView;
    }

    /* renamed from: c */
    private static LinearLayout m15097c(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(C3174i.f13209u);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setVisibility(8);
        pAGLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return pAGLinearLayout;
    }

    /* renamed from: d */
    private static ImageView m15099d(Context context) {
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        pAGImageView.setImageResource(C2535s.m13529d(context, "tt_up_slide"));
        pAGImageView.setId(C3174i.f13210v);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C3165ad.m18372b(context, 18.0f), C3165ad.m18372b(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = C3165ad.m18372b(context, 45.0f);
        pAGImageView.setLayoutParams(layoutParams);
        return pAGImageView;
    }

    /* renamed from: d */
    static void m15100d(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(C3174i.f13207s);
        frameLayout.addView(pAGFrameLayout, new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout.addView(m15096b(context));
        LinearLayout m15097c = m15097c(context);
        m15097c.setBackgroundColor(Color.parseColor("#99161823"));
        pAGFrameLayout.addView(m15097c);
        m15097c.addView(m15099d(context));
        C2838a.m15326a(pAGFrameLayout);
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(context);
        pAGFrameLayout2.setId(C3174i.f13089E);
        frameLayout.addView(pAGFrameLayout2, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout3 = new PAGFrameLayout(context);
        pAGFrameLayout3.setId(C3174i.f13198j);
        pAGFrameLayout2.addView(pAGFrameLayout3, new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout3.addView(m15057a(context));
        PAGFrameLayout pAGFrameLayout4 = new PAGFrameLayout(context);
        pAGFrameLayout4.setId(C3174i.f13205q);
        pAGFrameLayout4.setVisibility(8);
        pAGFrameLayout4.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGFrameLayout3.addView(pAGFrameLayout4, layoutParams);
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(C3174i.f13206r);
        pAGImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        pAGFrameLayout4.addView(pAGImageView, new FrameLayout.LayoutParams(-1, -1));
        C2838a.m15327b(pAGFrameLayout2);
        PlayableLoadingView playableLoadingView = new PlayableLoadingView(context);
        playableLoadingView.setId(C3174i.f13090F);
        playableLoadingView.setClickable(true);
        playableLoadingView.setFocusable(true);
        frameLayout.addView(playableLoadingView, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: a */
    public void mo15067a(RewardFullBaseLayout rewardFullBaseLayout) {
        m15094a(this.f10344b, rewardFullBaseLayout);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: n */
    public void mo15080n() {
        if (C2942o.m16150b(this.f10343a.f10094a) && this.f10343a.f10088T != null && this.f10343a.f10088T.f10683o != null) {
            if (this.f10343a.f10088T.f10683o.m16191c()) {
                this.f10343a.f10088T.m15371c(0);
                this.f10343a.f10069A.set(true);
            } else {
                this.f10343a.f10070B.set(true);
                m15069a(true, false, true, 80);
            }
        }
        if (C2942o.m16152c(this.f10343a.f10094a)) {
            m15069a(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: f */
    public boolean mo15072f() {
        if (C2942o.m16150b(this.f10343a.f10094a)) {
            return true;
        }
        return !C2942o.m16152c(this.f10343a.f10094a);
    }
}
