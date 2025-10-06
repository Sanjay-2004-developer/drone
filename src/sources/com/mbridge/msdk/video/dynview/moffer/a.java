package com.mbridge.msdk.video.dynview.moffer;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.video.dynview.e.f;
import com.mbridge.msdk.video.module.MBridgeNativeEndCardView;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: MOfferEnergize.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f16216a;

    /* renamed from: b, reason: collision with root package name */
    private Map<String, SoftReference<MOfferModel>> f16217b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private int f16218c = 500;

    private a() {
    }

    public static a a() {
        a aVar;
        if (f16216a == null) {
            synchronized (a.class) {
                if (f16216a == null) {
                    f16216a = new a();
                }
                aVar = f16216a;
            }
            return aVar;
        }
        return f16216a;
    }

    public final void a(final ViewGroup viewGroup, String str, com.mbridge.msdk.video.module.a.a aVar) {
        if (viewGroup == null || aVar == null || this.f16217b == null || TextUtils.isEmpty(str) || !this.f16217b.containsKey(str)) {
            return;
        }
        SoftReference<MOfferModel> softReference = this.f16217b.get(str);
        final MOfferModel mOfferModel = (softReference == null || softReference.get() == null) ? null : softReference.get();
        if (mOfferModel == null || mOfferModel == null) {
            return;
        }
        mOfferModel.setMoreOfferListener(new f() { // from class: com.mbridge.msdk.video.dynview.moffer.a.1
            @Override // com.mbridge.msdk.video.dynview.e.f
            public final void a(ViewGroup viewGroup2, CampaignUnit campaignUnit) {
                ViewGroup viewGroup3;
                if (viewGroup2 == null || (viewGroup3 = viewGroup) == null) {
                    return;
                }
                try {
                    a.a(a.this, mOfferModel, viewGroup3, viewGroup2, campaignUnit);
                } catch (Exception e2) {
                    aa.d("MOfferEnergize", e2.getMessage());
                }
            }

            @Override // com.mbridge.msdk.video.dynview.e.f
            public final void a(int i2, String str2) {
                aa.d("MOfferEnergize", str2);
            }
        }, aVar);
        mOfferModel.showView();
    }

    public final void a(CampaignEx campaignEx, int i2) {
        if (campaignEx == null) {
            return;
        }
        String str = campaignEx.getRequestId() + "_" + campaignEx.getId();
        if (this.f16217b == null) {
            this.f16217b = new ConcurrentHashMap();
        }
        if (this.f16217b.containsKey(str)) {
            return;
        }
        try {
            MOfferModel mOfferModel = new MOfferModel();
            mOfferModel.setFromType(i2);
            SoftReference<MOfferModel> softReference = new SoftReference<>(mOfferModel);
            if (softReference.get() != null) {
                this.f16217b.put(str, softReference);
                softReference.get().buildMofferAd(campaignEx);
            }
        } catch (Exception e2) {
            aa.d("MOfferEnergize", e2.getMessage());
        }
    }

    public final void a(CampaignEx campaignEx, final ViewGroup viewGroup, com.mbridge.msdk.video.module.a.a aVar, int i2) {
        final MOfferModel mOfferModel = new MOfferModel();
        mOfferModel.setFromType(i2);
        mOfferModel.setMoreOfferListener(new f() { // from class: com.mbridge.msdk.video.dynview.moffer.a.3
            @Override // com.mbridge.msdk.video.dynview.e.f
            public final void a(int i3, String str) {
            }

            @Override // com.mbridge.msdk.video.dynview.e.f
            public final void a(ViewGroup viewGroup2, CampaignUnit campaignUnit) {
                if (viewGroup2 == null || campaignUnit == null) {
                    return;
                }
                try {
                    a.a(a.this, mOfferModel, viewGroup, viewGroup2, campaignUnit);
                } catch (Exception e2) {
                    aa.d("MOfferEnergize", e2.getMessage());
                }
            }
        }, aVar);
        mOfferModel.buildMofferAd(campaignEx);
    }

    public final boolean a(String str) {
        if (this.f16217b == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f16217b.containsKey(str);
    }

    public final void b() {
        MOfferModel mOfferModel;
        try {
            Map<String, SoftReference<MOfferModel>> map = this.f16217b;
            if (map != null) {
                for (SoftReference<MOfferModel> softReference : map.values()) {
                    if (softReference != null && (mOfferModel = softReference.get()) != null) {
                        mOfferModel.mofDestroy();
                    }
                }
                this.f16217b.clear();
            }
        } catch (Exception e2) {
            aa.d("MOfferEnergize", e2.getMessage());
        }
    }

    private int b(String str) {
        return t.a(com.mbridge.msdk.foundation.controller.b.d().g(), str, "id");
    }

    static /* synthetic */ void a(a aVar, final MOfferModel mOfferModel, ViewGroup viewGroup, ViewGroup viewGroup2, CampaignUnit campaignUnit) {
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
        int b2 = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 5.0f);
        layoutParams.setMargins(b2, b2, b2, b2);
        if (viewGroup2 != null && viewGroup2.getBackground() == null) {
            try {
                Drawable drawable = com.mbridge.msdk.foundation.controller.b.d().g().getResources().getDrawable(t.a(com.mbridge.msdk.foundation.controller.b.d().g(), "mbridge_reward_more_offer_default_bg", "drawable"));
                if (drawable != null && (findViewById = viewGroup2.findViewById(aVar.b("mbridge_moreoffer_hls"))) != null) {
                    findViewById.setBackground(drawable);
                }
            } catch (Exception e2) {
                aa.d("MOfferEnergize", e2.getMessage());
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
                    relativeLayout = (RelativeLayout) viewGroup.findViewById(aVar.b("mbridge_native_ec_layout"));
                }
                new com.mbridge.msdk.video.dynview.h.b().a(relativeLayout, 0, af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 100.0f), aVar.f16218c);
            }
            RelativeLayout relativeLayout2 = (RelativeLayout) viewGroup.findViewById(aVar.b("mbridge_reward_moreoffer_layout"));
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
            new com.mbridge.msdk.video.dynview.h.b().a(viewGroup2, 0, af.i(com.mbridge.msdk.foundation.controller.b.d().g()), 0, af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 100.0f), 0L);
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
            }, aVar.f16218c + 500);
        } catch (Exception e3) {
            aa.d("MOfferEnergize", e3.getMessage());
        }
    }
}
