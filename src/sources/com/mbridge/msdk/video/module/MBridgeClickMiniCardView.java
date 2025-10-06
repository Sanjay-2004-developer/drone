package com.mbridge.msdk.video.module;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.videocommon.download.C8528g;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeClickMiniCardView extends MBridgeH5EndCardView {

    /* renamed from: y */
    private boolean f23638y;

    public MBridgeClickMiniCardView(Context context) {
        super(context);
        this.f23638y = false;
    }

    public MBridgeClickMiniCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23638y = false;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        if (this.f23614f) {
            m28324a(this.f23697n);
        }
        super.onSelfConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* renamed from: b */
    protected final RelativeLayout.LayoutParams mo28314b() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* renamed from: e */
    protected final void mo28325e() {
        super.mo28325e();
        if (this.f23614f) {
            setBackgroundResource(findColor("mbridge_reward_minicard_bg"));
            m28324a(this.f23697n);
            setClickable(true);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* renamed from: a */
    protected final String mo28313a() {
        if (this.f23610b == null) {
            return null;
        }
        CampaignEx.C7587c rewardTemplateMode = this.f23610b.getRewardTemplateMode();
        String m25411d = rewardTemplateMode != null ? rewardTemplateMode.m25411d() : null;
        if (TextUtils.isEmpty(m25411d) || !m25411d.contains(".zip")) {
            return m25411d;
        }
        String m28939b = C8528g.m28933a().m28939b(m25411d);
        return !TextUtils.isEmpty(m28939b) ? m28939b : m25411d;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void preLoadData(C8506b c8506b) {
        super.preLoadData(c8506b);
        setCloseVisible(0);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void webviewshow() {
        if (this.f23700q != null) {
            this.f23700q.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeClickMiniCardView.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7712aa.m26192a(MBridgeBaseView.TAG, "webviewshow");
                        String str = "";
                        try {
                            int[] iArr = new int[2];
                            MBridgeClickMiniCardView.this.f23700q.getLocationOnScreen(iArr);
                            C7712aa.m26198d(MBridgeBaseView.TAG, "coordinate:" + iArr[0] + "--" + iArr[1]);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("startX", C7717af.m26244a(C7535b.m25216d().m25238g(), (float) iArr[0]));
                            jSONObject.put("startY", C7717af.m26244a(C7535b.m25216d().m25238g(), (float) iArr[1]));
                            str = jSONObject.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
                        }
                        C7883g.m27078a().m27080a((WebView) MBridgeClickMiniCardView.this.f23700q, "webviewshow", Base64.encodeToString(str.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
            HashMap hashMap = new HashMap();
            hashMap.put("type", "3");
            C7697m.m26065a().m26083a("2000133", this.f23610b, hashMap);
        }
    }

    /* renamed from: a */
    private void m28324a(View view) {
        int m26299i = C7717af.m26299i(this.f23609a);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) ((m26299i * 0.7f) + 0.5f);
        layoutParams.height = (int) ((C7717af.m26296h(this.f23609a) * 0.7f) + 0.5f);
        view.setLayoutParams(layoutParams);
    }

    public void setMBridgeClickMiniCardViewTransparent() {
        setBackgroundColor(0);
    }

    public void setMBridgeClickMiniCardViewClickable(boolean z) {
        setClickable(z);
    }

    public void setMiniCardLocation(int i2, int i3, int i4, int i5) {
        this.f23638y = true;
        resizeMiniCard(i4, i5);
    }

    public void resizeMiniCard(int i2, int i3) {
        View findViewById = ((Activity) this.f23609a).getWindow().findViewById(R.id.content);
        int width = findViewById.getWidth();
        int height = findViewById.getHeight();
        if (i2 <= 0 || i3 <= 0 || i2 > width || i3 > height) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f23697n.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i3;
        this.f23697n.setLayoutParams(layoutParams);
    }

    public void setRadius(int i2) {
        if (i2 > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(C7717af.m26267b(getContext(), i2));
            gradientDrawable.setColor(-1);
            this.f23700q.setBackground(gradientDrawable);
            this.f23700q.setClipToOutline(true);
        }
    }
}
