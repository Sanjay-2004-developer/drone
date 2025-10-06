package com.mbridge.msdk.video.module;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.dynview.C8266a;
import com.mbridge.msdk.video.dynview.C8268b;
import com.mbridge.msdk.video.dynview.p402c.EnumC8272a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g;
import com.mbridge.msdk.video.dynview.p413j.C8294c;
import com.mbridge.msdk.video.module.p415a.p416a.C8380e;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeClickCTAView extends MBridgeBaseView {

    /* renamed from: n */
    private ViewGroup f23622n;

    /* renamed from: o */
    private ImageView f23623o;

    /* renamed from: p */
    private TextView f23624p;

    /* renamed from: q */
    private TextView f23625q;

    /* renamed from: r */
    private TextView f23626r;

    /* renamed from: s */
    private String f23627s;

    /* renamed from: t */
    private float f23628t;

    /* renamed from: u */
    private float f23629u;

    /* renamed from: v */
    private int f23630v;

    /* renamed from: w */
    private ObjectAnimator f23631w;

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    public void setObjectAnimator(ObjectAnimator objectAnimator) {
        this.f23631w = objectAnimator;
    }

    public void setUnitId(String str) {
        this.f23627s = str;
    }

    public MBridgeClickCTAView(Context context) {
        super(context);
    }

    public MBridgeClickCTAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* renamed from: c */
    protected final void mo28316c() {
        super.mo28316c();
        if (this.f23614f) {
            if (this.f23610b != null && this.f23610b.isDynamicView()) {
                setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.2
                    @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                    /* renamed from: a */
                    protected final void mo26913a(View view) {
                        MBridgeClickCTAView.m28321b(MBridgeClickCTAView.this);
                    }
                });
            }
            this.f23625q.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.3
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeClickCTAView.m28321b(MBridgeClickCTAView.this);
                }
            });
            ImageView imageView = this.f23623o;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                    }
                });
            }
        }
    }

    public void preLoadData(C8506b c8506b) {
        if (this.f23610b != null) {
            if (this.f23610b.isDynamicView()) {
                C8268b.m28128a().m28129a(new C8294c().m28284b(this, this.f23610b), new InterfaceC8280g() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.1
                    @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
                    /* renamed from: a */
                    public final void mo28075a(C8266a c8266a) {
                        if (c8266a != null) {
                            this.addView(c8266a.m28122a());
                            MBridgeClickCTAView mBridgeClickCTAView = MBridgeClickCTAView.this;
                            mBridgeClickCTAView.f23614f = mBridgeClickCTAView.m28322b();
                            MBridgeClickCTAView mBridgeClickCTAView2 = MBridgeClickCTAView.this;
                            mBridgeClickCTAView2.f23626r = (TextView) mBridgeClickCTAView2.findViewById(mBridgeClickCTAView2.findID("mbridge_tv_desc"));
                            MBridgeClickCTAView.this.mo28316c();
                        }
                    }

                    @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g
                    /* renamed from: a */
                    public final void mo28076a(EnumC8272a enumC8272a) {
                        C7712aa.m26198d(MBridgeBaseView.TAG, "errorMsg:" + enumC8272a.m28177b());
                    }
                });
            } else {
                int findLayout = findLayout("mbridge_reward_clickable_cta");
                if (findLayout >= 0) {
                    this.f23611c.inflate(findLayout, this);
                    this.f23614f = m28322b();
                    mo28316c();
                    setWrapContent();
                }
            }
            if (this.f23614f) {
                this.f23625q.setText(this.f23610b.getAdCall());
                if (!TextUtils.isEmpty(this.f23610b.getIconUrl())) {
                    C7617b.m25692a(this.f23609a.getApplicationContext()).m25705a(this.f23610b.getIconUrl(), new C8380e(this.f23623o, this.f23610b, this.f23627s) { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.5
                        @Override // com.mbridge.msdk.video.module.p415a.p416a.C8380e, com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                        public final void onFailedLoad(String str, String str2) {
                            super.onFailedLoad(str, str2);
                            MBridgeClickCTAView.this.m28319a();
                        }
                    });
                } else {
                    m28319a();
                }
                if (this.f23624p != null && !TextUtils.isEmpty(this.f23610b.getAppName())) {
                    this.f23624p.setText(this.f23610b.getAppName());
                }
                if (this.f23626r == null || TextUtils.isEmpty(this.f23610b.getAppDesc())) {
                    return;
                }
                this.f23626r.setText(this.f23610b.getAppDesc());
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.f23630v = configuration.orientation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28319a() {
        ImageView imageView = this.f23623o;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m28322b() {
        this.f23622n = (ViewGroup) findViewById(findID("mbridge_viewgroup_ctaroot"));
        this.f23623o = (ImageView) findViewById(findID("mbridge_iv_appicon"));
        this.f23624p = (TextView) findViewById(findID("mbridge_tv_title"));
        TextView textView = (TextView) findViewById(findID("mbridge_tv_install"));
        this.f23625q = textView;
        return isNotNULL(this.f23622n, this.f23623o, this.f23624p, textView);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f23628t = motionEvent.getRawX();
        this.f23629u = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ObjectAnimator objectAnimator = this.f23631w;
        if (objectAnimator != null) {
            try {
                objectAnimator.start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.f23631w;
        if (objectAnimator != null) {
            try {
                objectAnimator.cancel();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m28321b(MBridgeClickCTAView mBridgeClickCTAView) {
        JSONObject jSONObject;
        JSONException e2;
        if (mBridgeClickCTAView.f23610b != null && mBridgeClickCTAView.f23610b.isDynamicView()) {
            try {
                CampaignEx.C7587c rewardTemplateMode = mBridgeClickCTAView.f23610b.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.m25409b() + "";
                }
                C7701q.m26142a(C7535b.m25216d().m25238g(), "cta_click", mBridgeClickCTAView.f23610b.getCampaignUnitId(), mBridgeClickCTAView.f23610b.isBidCampaign(), mBridgeClickCTAView.f23610b.getRequestId(), mBridgeClickCTAView.f23610b.getRequestIdNotice(), mBridgeClickCTAView.f23610b.getId(), str);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C7604a.f20484h, mBridgeClickCTAView.m28315a(0));
            } catch (JSONException e4) {
                e2 = e4;
                e2.printStackTrace();
                mBridgeClickCTAView.f23613e.mo28042a(105, jSONObject);
            }
        } catch (JSONException e5) {
            jSONObject = null;
            e2 = e5;
        }
        mBridgeClickCTAView.f23613e.mo28042a(105, jSONObject);
    }
}
