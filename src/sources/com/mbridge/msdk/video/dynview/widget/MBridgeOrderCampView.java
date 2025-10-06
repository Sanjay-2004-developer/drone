package com.mbridge.msdk.video.dynview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.video.dynview.C8266a;
import com.mbridge.msdk.video.dynview.C8268b;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.moffer.C8304a;
import com.mbridge.msdk.video.dynview.p402c.EnumC8272a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8275b;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8276c;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g;
import com.mbridge.msdk.video.dynview.p408h.C8285a;
import com.mbridge.msdk.video.dynview.p413j.C8294c;
import com.mbridge.msdk.video.module.MBridgeBaseView;
import com.mbridge.msdk.video.p396bt.module.p399b.C8263f;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class MBridgeOrderCampView extends MBridgeBaseView {

    /* renamed from: n */
    private MBridgeOrderCampView f23582n;

    /* renamed from: o */
    private List<CampaignEx> f23583o;

    /* renamed from: p */
    private int f23584p;

    /* renamed from: q */
    private int f23585q;

    /* renamed from: r */
    private int f23586r;

    /* renamed from: s */
    private int f23587s;

    /* renamed from: t */
    private String f23588t;

    /* renamed from: u */
    private FeedBackButton f23589u;

    /* renamed from: v */
    private ImageView f23590v;

    /* renamed from: w */
    private boolean f23591w;

    /* renamed from: x */
    private InterfaceC8276c f23592x;

    /* renamed from: y */
    private InterfaceC8275b f23593y;

    /* renamed from: z */
    private boolean f23594z;

    public MBridgeOrderCampView(Context context) {
        super(context);
        this.f23591w = false;
        this.f23592x = new InterfaceC8276c() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.1
            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8276c
            /* renamed from: a */
            public final void mo28184a(CampaignEx campaignEx, int i2) {
                if (campaignEx != null) {
                    try {
                        MBridgeOrderCampView.this.setCampaign(campaignEx);
                        MBridgeOrderCampView.m28305a(MBridgeOrderCampView.this, campaignEx, 0, i2);
                    } catch (Exception e2) {
                        C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8276c
            /* renamed from: a */
            public final void mo28183a() {
                MBridgeOrderCampView.m28304a(MBridgeOrderCampView.this);
            }
        };
        this.f23594z = false;
    }

    public MBridgeOrderCampView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23591w = false;
        this.f23592x = new InterfaceC8276c() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.1
            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8276c
            /* renamed from: a */
            public final void mo28184a(CampaignEx campaignEx, int i2) {
                if (campaignEx != null) {
                    try {
                        MBridgeOrderCampView.this.setCampaign(campaignEx);
                        MBridgeOrderCampView.m28305a(MBridgeOrderCampView.this, campaignEx, 0, i2);
                    } catch (Exception e2) {
                        C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8276c
            /* renamed from: a */
            public final void mo28183a() {
                MBridgeOrderCampView.m28304a(MBridgeOrderCampView.this);
            }
        };
        this.f23594z = false;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        this.f23582n = this;
    }

    public void createView(final ViewGroup viewGroup) {
        if (this.f23583o == null) {
            InterfaceC8275b interfaceC8275b = this.f23593y;
            if (interfaceC8275b != null) {
                interfaceC8275b.mo28182b();
                return;
            }
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("order_view_callback", this.f23592x);
        C8271c m28283b = new C8294c().m28283b(C7535b.m25216d().m25238g(), this.f23583o);
        C8268b.m28128a();
        new C8285a(m28283b, new InterfaceC8280g() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.2
            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
            /* renamed from: a */
            public final void mo28075a(C8266a c8266a) {
                if (c8266a != null) {
                    try {
                        MBridgeOrderCampView.this.f23582n.addView(c8266a.m28122a());
                        MBridgeOrderCampView.this.f23591w = c8266a.m28127c();
                        viewGroup.removeAllViews();
                        viewGroup.addView(MBridgeOrderCampView.this.f23582n);
                        C8263f.m28119a(C7535b.m25216d().m25238g(), (List<CampaignEx>) MBridgeOrderCampView.this.f23583o, ((CampaignEx) MBridgeOrderCampView.this.f23583o.get(0)).getCampaignUnitId());
                        MBridgeOrderCampView.this.setViewStatus();
                        if (MBridgeOrderCampView.this.f23593y != null) {
                            MBridgeOrderCampView.this.f23593y.mo28181a();
                        }
                    } catch (Exception e2) {
                        C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
            /* renamed from: a */
            public final void mo28076a(EnumC8272a enumC8272a) {
                try {
                    C8263f.m28120a(C7535b.m25216d().m25238g(), (List<CampaignEx>) MBridgeOrderCampView.this.f23583o, ((CampaignEx) MBridgeOrderCampView.this.f23583o.get(0)).getCampaignUnitId(), enumC8272a.m28177b());
                    if (MBridgeOrderCampView.this.f23593y != null) {
                        MBridgeOrderCampView.this.f23593y.mo28182b();
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                }
            }
        }, hashMap);
    }

    public void setCampaignExes(List<CampaignEx> list) {
        this.f23583o = list;
    }

    public void setCampOrderViewBuildCallback(InterfaceC8275b interfaceC8275b) {
        this.f23593y = interfaceC8275b;
    }

    public void setRewarded(boolean z) {
        this.f23594z = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r5.f23583o
            if (r0 != 0) goto L8
            return
        L8:
            r0 = 0
        L9:
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r5.f23583o
            int r1 = r1.size()
            if (r0 >= r1) goto L34
            r1 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1f
            r2.<init>()     // Catch: org.json.JSONException -> L1f
            java.lang.String r1 = "camp_position"
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L1d
            goto L26
        L1d:
            r1 = move-exception
            goto L23
        L1f:
            r2 = move-exception
            r4 = r2
            r2 = r1
            r1 = r4
        L23:
            r1.printStackTrace()
        L26:
            com.mbridge.msdk.video.module.a.a r1 = r5.f23613e
            if (r1 == 0) goto L31
            com.mbridge.msdk.video.module.a.a r1 = r5.f23613e
            r3 = 110(0x6e, float:1.54E-43)
            r1.mo28042a(r3, r2)
        L31:
            int r0 = r0 + 1
            goto L9
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.onAttachedToWindow():void");
    }

    public void setViewStatus() {
        MBridgeOrderCampView mBridgeOrderCampView = this.f23582n;
        if (mBridgeOrderCampView == null || !this.f23594z) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) mBridgeOrderCampView.findViewById(filterFindViewId(this.f23591w, "mbridge_native_order_camp_controller"));
        this.f23589u = (FeedBackButton) this.f23582n.findViewById(filterFindViewId(this.f23591w, "mbridge_native_order_camp_feed_btn"));
        this.f23590v = (ImageView) this.f23582n.findViewById(filterFindViewId(this.f23591w, "mbridge_iv_link"));
        if (relativeLayout != null) {
            relativeLayout.setPadding(this.f23584p, this.f23586r, this.f23585q, this.f23587s);
        }
        if (this.f23589u != null) {
            try {
                List<CampaignEx> list = this.f23583o;
                if (list != null && list.get(0) != null) {
                    this.f23588t = this.f23583o.get(0).getCampaignUnitId();
                    this.f23610b = this.f23583o.get(0);
                    C7532b.m25161a().m25173a(this.f23588t + "_2", this.f23610b);
                    if (this.f23589u != null) {
                        if (C7532b.m25161a().m25179b()) {
                            C7532b.m25161a().m25172a(this.f23588t + "_2", new InterfaceC7530a() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.3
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
                            });
                            C7532b.m25161a().m25174a(this.f23588t + "_2", this.f23589u);
                        } else {
                            this.f23589u.setVisibility(8);
                        }
                    }
                }
                FeedBackButton feedBackButton = this.f23589u;
                if (feedBackButton != null) {
                    feedBackButton.setVisibility(8);
                }
            } catch (Exception e2) {
                C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
            }
        }
        ImageView imageView = this.f23590v;
        if (imageView == null || imageView == null) {
            return;
        }
        try {
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b != null) {
                final String m24296al = m24393b.m24296al();
                if (TextUtils.isEmpty(m24296al)) {
                    this.f23590v.setVisibility(8);
                }
                this.f23590v.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C7361b.m24534b(MBridgeOrderCampView.this.f23609a, m24296al);
                    }
                });
                return;
            }
            this.f23590v.setVisibility(8);
        } catch (Exception e3) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        this.f23584p = i2;
        this.f23585q = i3;
        this.f23586r = i4;
        this.f23587s = i5;
        setViewStatus();
    }

    public void startAlphaAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        this.f23582n.startAnimation(alphaAnimation);
    }

    public void startTranslateAnimation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        translateAnimation.setDuration(500L);
        this.f23582n.startAnimation(translateAnimation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m28305a(com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView r8, com.mbridge.msdk.foundation.entity.CampaignEx r9, int r10, int r11) {
        /*
            java.lang.String r0 = "order_view_click"
            if (r9 == 0) goto L63
            boolean r1 = r9.isDynamicView()
            if (r1 == 0) goto L63
            com.mbridge.msdk.foundation.entity.CampaignEx$c r1 = r9.getRewardTemplateMode()     // Catch: java.lang.Exception -> L59
            java.lang.String r2 = ""
            if (r1 == 0) goto L25
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L59
            r3.<init>()     // Catch: java.lang.Exception -> L59
            int r1 = r1.m25409b()     // Catch: java.lang.Exception -> L59
            r3.append(r1)     // Catch: java.lang.Exception -> L59
            r3.append(r2)     // Catch: java.lang.Exception -> L59
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Exception -> L59
        L25:
            r7 = r2
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Exception -> L59
            android.content.Context r1 = r1.m25238g()     // Catch: java.lang.Exception -> L59
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L59
            r2.<init>(r0)     // Catch: java.lang.Exception -> L59
            r2.append(r7)     // Catch: java.lang.Exception -> L59
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L59
            java.lang.String r3 = r9.getCampaignUnitId()     // Catch: java.lang.Exception -> L59
            boolean r4 = r9.isBidCampaign()     // Catch: java.lang.Exception -> L59
            java.lang.String r5 = r9.getRequestId()     // Catch: java.lang.Exception -> L59
            java.lang.String r6 = r9.getRequestIdNotice()     // Catch: java.lang.Exception -> L59
            java.lang.String r9 = r9.getId()     // Catch: java.lang.Exception -> L59
            r0 = r1
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r9
            com.mbridge.msdk.foundation.same.report.C7701q.m26142a(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L59
            goto L63
        L59:
            r9 = move-exception
            java.lang.String r0 = "MBridgeBaseView"
            java.lang.String r9 = r9.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r9)
        L63:
            r9 = 0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L7a
            r0.<init>()     // Catch: org.json.JSONException -> L7a
            java.lang.String r9 = com.mbridge.msdk.foundation.same.C7604a.f20484h     // Catch: org.json.JSONException -> L78
            org.json.JSONObject r10 = r8.m28315a(r10)     // Catch: org.json.JSONException -> L78
            r0.put(r9, r10)     // Catch: org.json.JSONException -> L78
            java.lang.String r9 = "camp_position"
            r0.put(r9, r11)     // Catch: org.json.JSONException -> L78
            goto L80
        L78:
            r9 = move-exception
            goto L7d
        L7a:
            r10 = move-exception
            r0 = r9
            r9 = r10
        L7d:
            r9.printStackTrace()
        L80:
            com.mbridge.msdk.video.module.a.a r9 = r8.f23613e
            if (r9 == 0) goto L8b
            com.mbridge.msdk.video.module.a.a r8 = r8.f23613e
            r9 = 105(0x69, float:1.47E-43)
            r8.mo28042a(r9, r0)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.m28305a(com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView, com.mbridge.msdk.foundation.entity.CampaignEx, int, int):void");
    }

    /* renamed from: a */
    static /* synthetic */ void m28304a(MBridgeOrderCampView mBridgeOrderCampView) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "2");
            C7697m.m26065a().m26099c(mBridgeOrderCampView.f23610b.getCurrentLRid(), "2000152", hashMap);
            C7697m.m26065a().m26083a("2000134", mBridgeOrderCampView.f23610b, new HashMap());
        } catch (Throwable th) {
            C7712aa.m26192a(MBridgeBaseView.TAG, th.getMessage());
        }
        try {
            C8304a.m28288a().m28295b();
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
        if (mBridgeOrderCampView.f23613e != null) {
            mBridgeOrderCampView.f23613e.mo28042a(104, "");
        }
    }
}
