package com.mbridge.msdk.video.dynview.moffer;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8279f;
import com.mbridge.msdk.video.dynview.p408h.C8286b;
import com.mbridge.msdk.video.module.MBridgeNativeEndCardView;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: MOfferEnergize.java */
/* renamed from: com.mbridge.msdk.video.dynview.moffer.a */
/* loaded from: classes4.dex */
public class C8304a {

    /* renamed from: a */
    private static volatile C8304a f23545a;

    /* renamed from: b */
    private Map<String, SoftReference<MOfferModel>> f23546b = new ConcurrentHashMap();

    /* renamed from: c */
    private int f23547c = 500;

    private C8304a() {
    }

    /* renamed from: a */
    public static C8304a m28288a() {
        C8304a c8304a;
        if (f23545a == null) {
            synchronized (C8304a.class) {
                if (f23545a == null) {
                    f23545a = new C8304a();
                }
                c8304a = f23545a;
            }
            return c8304a;
        }
        return f23545a;
    }

    /* renamed from: a */
    public final void m28291a(final ViewGroup viewGroup, String str, InterfaceC8375a interfaceC8375a) {
        if (viewGroup == null || interfaceC8375a == null || this.f23546b == null || TextUtils.isEmpty(str) || !this.f23546b.containsKey(str)) {
            return;
        }
        SoftReference<MOfferModel> softReference = this.f23546b.get(str);
        final MOfferModel mOfferModel = (softReference == null || softReference.get() == null) ? null : softReference.get();
        if (mOfferModel == null || mOfferModel == null) {
            return;
        }
        mOfferModel.setMoreOfferListener(new InterfaceC8279f() { // from class: com.mbridge.msdk.video.dynview.moffer.a.1
            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8279f
            /* renamed from: a */
            public final void mo28188a(ViewGroup viewGroup2, CampaignUnit campaignUnit) {
                ViewGroup viewGroup3;
                if (viewGroup2 == null || (viewGroup3 = viewGroup) == null) {
                    return;
                }
                try {
                    C8304a.m28289a(C8304a.this, mOfferModel, viewGroup3, viewGroup2, campaignUnit);
                } catch (Exception e2) {
                    C7712aa.m26198d("MOfferEnergize", e2.getMessage());
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8279f
            /* renamed from: a */
            public final void mo28187a(int i2, String str2) {
                C7712aa.m26198d("MOfferEnergize", str2);
            }
        }, interfaceC8375a);
        mOfferModel.showView();
    }

    /* renamed from: a */
    public final void m28292a(CampaignEx campaignEx, int i2) {
        if (campaignEx == null) {
            return;
        }
        String str = campaignEx.getRequestId() + "_" + campaignEx.getId();
        if (this.f23546b == null) {
            this.f23546b = new ConcurrentHashMap();
        }
        if (this.f23546b.containsKey(str)) {
            return;
        }
        try {
            MOfferModel mOfferModel = new MOfferModel();
            mOfferModel.setFromType(i2);
            SoftReference<MOfferModel> softReference = new SoftReference<>(mOfferModel);
            if (softReference.get() != null) {
                this.f23546b.put(str, softReference);
                softReference.get().buildMofferAd(campaignEx);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MOfferEnergize", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m28293a(CampaignEx campaignEx, final ViewGroup viewGroup, InterfaceC8375a interfaceC8375a, int i2) {
        final MOfferModel mOfferModel = new MOfferModel();
        mOfferModel.setFromType(i2);
        mOfferModel.setMoreOfferListener(new InterfaceC8279f() { // from class: com.mbridge.msdk.video.dynview.moffer.a.3
            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8279f
            /* renamed from: a */
            public final void mo28187a(int i3, String str) {
            }

            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8279f
            /* renamed from: a */
            public final void mo28188a(ViewGroup viewGroup2, CampaignUnit campaignUnit) {
                if (viewGroup2 == null || campaignUnit == null) {
                    return;
                }
                try {
                    C8304a.m28289a(C8304a.this, mOfferModel, viewGroup, viewGroup2, campaignUnit);
                } catch (Exception e2) {
                    C7712aa.m26198d("MOfferEnergize", e2.getMessage());
                }
            }
        }, interfaceC8375a);
        mOfferModel.buildMofferAd(campaignEx);
    }

    /* renamed from: a */
    public final boolean m28294a(String str) {
        if (this.f23546b == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f23546b.containsKey(str);
    }

    /* renamed from: b */
    public final void m28295b() {
        MOfferModel mOfferModel;
        try {
            Map<String, SoftReference<MOfferModel>> map = this.f23546b;
            if (map != null) {
                for (SoftReference<MOfferModel> softReference : map.values()) {
                    if (softReference != null && (mOfferModel = softReference.get()) != null) {
                        mOfferModel.mofDestroy();
                    }
                }
                this.f23546b.clear();
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MOfferEnergize", e2.getMessage());
        }
    }

    /* renamed from: b */
    private int m28290b(String str) {
        return C7745t.m26412a(C7535b.m25216d().m25238g(), str, "id");
    }

    /* renamed from: a */
    static /* synthetic */ void m28289a(C8304a c8304a, final MOfferModel mOfferModel, ViewGroup viewGroup, ViewGroup viewGroup2, CampaignUnit campaignUnit) {
        RelativeLayout relativeLayout;
        View findViewById;
        if (mOfferModel == null || viewGroup == null || viewGroup2 == null || campaignUnit == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        layoutParams.addRule(12, -1);
        int m26267b = C7717af.m26267b(C7535b.m25216d().m25238g(), 5.0f);
        layoutParams.setMargins(m26267b, m26267b, m26267b, m26267b);
        if (viewGroup2 != null && viewGroup2.getBackground() == null) {
            try {
                Drawable drawable = C7535b.m25216d().m25238g().getResources().getDrawable(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_more_offer_default_bg", "drawable"));
                if (drawable != null && (findViewById = viewGroup2.findViewById(c8304a.m28290b("mbridge_moreoffer_hls"))) != null) {
                    findViewById.setBackground(drawable);
                }
            } catch (Exception e2) {
                C7712aa.m26198d("MOfferEnergize", e2.getMessage());
            }
        }
        viewGroup2.setLayoutParams(layoutParams);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
        }
        try {
            if (viewGroup instanceof MBridgeNativeEndCardView) {
                if (((MBridgeNativeEndCardView) viewGroup).isDyXmlSuccess()) {
                    relativeLayout = (RelativeLayout) viewGroup.findViewById(-1642631508);
                } else {
                    relativeLayout = (RelativeLayout) viewGroup.findViewById(c8304a.m28290b("mbridge_native_ec_layout"));
                }
                new C8286b().m28221a(relativeLayout, 0, C7717af.m26267b(C7535b.m25216d().m25238g(), 100.0f), c8304a.f23547c);
            }
            RelativeLayout relativeLayout2 = (RelativeLayout) viewGroup.findViewById(c8304a.m28290b("mbridge_reward_moreoffer_layout"));
            if (relativeLayout2 == null) {
                relativeLayout2 = (RelativeLayout) viewGroup.findViewById(-82036151);
            }
            if (relativeLayout2 != null) {
                if (viewGroup.isShown()) {
                    relativeLayout2.setVisibility(0);
                    relativeLayout2.addView(viewGroup2);
                }
            } else {
                viewGroup.addView(viewGroup2);
            }
            new C8286b().m28220a(viewGroup2, 0, C7717af.m26299i(C7535b.m25216d().m25238g()), 0, C7717af.m26267b(C7535b.m25216d().m25238g(), 100.0f), 0L);
            if (viewGroup instanceof MBridgeNativeEndCardView) {
                ((MBridgeNativeEndCardView) viewGroup).setMoreOfferCampaignUnit(campaignUnit);
            }
            viewGroup.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.dynview.moffer.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    MOfferModel mOfferModel2 = mOfferModel;
                    if (mOfferModel2 != null) {
                        mOfferModel2.checkViewVisiableState();
                    }
                }
            }, c8304a.f23547c + 500);
        } catch (Exception e3) {
            C7712aa.m26198d("MOfferEnergize", e3.getMessage());
        }
    }
}
