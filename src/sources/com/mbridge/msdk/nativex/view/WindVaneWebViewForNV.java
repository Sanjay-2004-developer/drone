package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.nativex.listener.AbstractC7891b;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WindVaneWebViewForNV extends WindVaneWebView {

    /* renamed from: e */
    private static String f22107e = "WindVaneWebViewForNV";

    /* renamed from: f */
    private AbstractC7891b f22108f;

    /* renamed from: g */
    private boolean f22109g;

    public void setInterceptTouch(boolean z) {
        this.f22109g = z;
    }

    public void setBackListener(AbstractC7891b abstractC7891b) {
        this.f22108f = abstractC7891b;
    }

    public WindVaneWebViewForNV(Context context) {
        super(context);
        this.f22109g = false;
    }

    public WindVaneWebViewForNV(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22109g = false;
    }

    public WindVaneWebViewForNV(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f22109g = false;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView, android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f22109g) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        AbstractC7891b abstractC7891b;
        if (i2 == 4 && (abstractC7891b = this.f22108f) != null) {
            abstractC7891b.mo27098a();
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public void webViewShow(CampaignEx campaignEx, String str) {
        try {
            C7883g.m27078a().m27080a((WebView) this, "webviewshow", "");
            C7601n c7601n = new C7601n();
            c7601n.m25634n(campaignEx.getRequestId());
            c7601n.m25638p(campaignEx.getRequestIdNotice());
            if (getContext() != null && getContext().getApplicationContext() != null) {
                c7601n.m25642r(campaignEx.getId());
                c7601n.m25606b(campaignEx.isMraid() ? C7601n.f20431a : C7601n.f20432b);
                C7698n.m26102a(c7601n, getContext().getApplicationContext(), str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void orientation(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            C7883g.m27078a().m27080a((WebView) this, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
