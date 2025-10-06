package com.mbridge.msdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;

/* loaded from: classes4.dex */
public class MBAdChoice extends MBImageView {

    /* renamed from: a */
    private String f24569a;

    /* renamed from: b */
    private String f24570b;

    /* renamed from: c */
    private String f24571c;

    /* renamed from: d */
    private final Context f24572d;

    /* renamed from: e */
    private CampaignEx f24573e;

    /* renamed from: f */
    private InterfaceC7530a f24574f;

    public MBAdChoice(Context context) {
        super(context);
        this.f24569a = "";
        this.f24570b = "";
        this.f24571c = "";
        this.f24572d = context;
        m29019a();
    }

    public MBAdChoice(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24569a = "";
        this.f24570b = "";
        this.f24571c = "";
        this.f24572d = context;
        m29019a();
    }

    public MBAdChoice(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f24569a = "";
        this.f24570b = "";
        this.f24571c = "";
        this.f24572d = context;
        m29019a();
    }

    /* renamed from: a */
    private void m29019a() {
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setClickable(true);
    }

    public void setCampaign(Campaign campaign) {
        if (campaign instanceof CampaignEx) {
            CampaignEx campaignEx = (CampaignEx) campaign;
            this.f24573e = campaignEx;
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            this.f24573e = campaignEx;
            if (campaignEx != null) {
                String privacyUrl = campaignEx.getPrivacyUrl();
                this.f24571c = privacyUrl;
                if (TextUtils.isEmpty(privacyUrl)) {
                    CampaignEx.C7585a adchoice = campaignEx.getAdchoice();
                    if (adchoice != null) {
                        this.f24571c = adchoice.m25402d();
                    }
                    if (TextUtils.isEmpty(this.f24571c) && m24393b != null) {
                        this.f24571c = m24393b.m24296al();
                    }
                    if (TextUtils.isEmpty(this.f24571c)) {
                        this.f24571c = C7658d.m25828a().f20769j;
                    }
                }
            } else if (m24393b != null) {
                this.f24571c = m24393b.m24296al();
            }
            this.f24573e = campaignEx;
            if (campaignEx != null) {
                CampaignEx.C7585a adchoice2 = campaignEx.getAdchoice();
                if (adchoice2 != null) {
                    this.f24569a = adchoice2.m25403e();
                }
                if (TextUtils.isEmpty(this.f24569a) && m24393b != null) {
                    this.f24569a = m24393b.m24294aj();
                }
            } else if (m24393b != null) {
                this.f24569a = m24393b.m24294aj();
            }
            this.f24573e = campaignEx;
            if (campaignEx != null) {
                CampaignEx.C7585a adchoice3 = campaignEx.getAdchoice();
                if (adchoice3 != null) {
                    this.f24570b = adchoice3.m25404f();
                }
                if (TextUtils.isEmpty(this.f24570b) && m24393b != null) {
                    this.f24570b = m24393b.m24295ak();
                }
            } else if (m24393b != null) {
                this.f24570b = m24393b.m24295ak();
            }
            boolean z = (TextUtils.isEmpty(this.f24569a) || TextUtils.isEmpty(this.f24571c) || TextUtils.isEmpty(this.f24570b)) ? false : true;
            setImageUrl(this.f24569a);
            if (!z || this.f24572d == null) {
                return;
            }
            C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(this.f24569a, new InterfaceC7618c() { // from class: com.mbridge.msdk.widget.MBAdChoice.1
                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onSuccessLoad(Bitmap bitmap, String str) {
                    MBAdChoice.this.setImageBitmap(bitmap);
                }
            });
            return;
        }
        this.f24573e = null;
    }

    public void setFeedbackDialogEventListener(InterfaceC7530a interfaceC7530a) {
        this.f24574f = interfaceC7530a;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f24574f == null) {
            this.f24574f = new InterfaceC7530a() { // from class: com.mbridge.msdk.widget.MBAdChoice.2
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                }
            };
        }
        C7717af.m26259a(this.f24573e, this.f24574f, 4, "");
        return true;
    }
}
