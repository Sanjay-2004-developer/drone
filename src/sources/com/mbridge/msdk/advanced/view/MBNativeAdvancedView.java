package com.mbridge.msdk.advanced.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdError;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.mbridge.msdk.advanced.p309js.C7336a;
import com.mbridge.msdk.advanced.p309js.C7337b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBNativeAdvancedView extends RelativeLayout {

    /* renamed from: a */
    private static String f18879a = "MBAdvancedNativeView";

    /* renamed from: b */
    private MBNativeAdvancedWebview f18880b;

    /* renamed from: c */
    private View f18881c;

    /* renamed from: d */
    private boolean f18882d;

    /* renamed from: e */
    private boolean f18883e;

    /* renamed from: f */
    private boolean f18884f;

    /* renamed from: g */
    private C7337b f18885g;

    /* renamed from: h */
    private Context f18886h;

    public void setH5Ready(boolean z) {
        this.f18882d = z;
    }

    public void setVideoReady(boolean z) {
        this.f18883e = z;
    }

    public boolean isEndCardReady() {
        return this.f18884f;
    }

    public void setEndCardReady(boolean z) {
        this.f18884f = z;
    }

    public boolean isH5Ready() {
        return this.f18882d;
    }

    public boolean isVideoReady() {
        return this.f18883e;
    }

    public void resetLoadState() {
        this.f18884f = false;
        this.f18883e = false;
        this.f18882d = false;
    }

    public C7337b getAdvancedNativeSignalCommunicationImpl() {
        return this.f18885g;
    }

    public void setAdvancedNativeSignalCommunicationImpl(C7337b c7337b) {
        this.f18885g = c7337b;
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18880b;
        if (mBNativeAdvancedWebview != null) {
            mBNativeAdvancedWebview.setObject(c7337b);
        }
    }

    public MBNativeAdvancedView(Context context) {
        this(context, null);
    }

    public MBNativeAdvancedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBNativeAdvancedView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f18886h = context;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public MBNativeAdvancedWebview getAdvancedNativeWebview() {
        return this.f18880b;
    }

    public void setAdvancedNativeWebview(MBNativeAdvancedWebview mBNativeAdvancedWebview) {
        this.f18880b = mBNativeAdvancedWebview;
        C7337b c7337b = this.f18885g;
        if (c7337b != null) {
            mBNativeAdvancedWebview.setObject(c7337b);
        }
    }

    public void changeCloseBtnState(int i2) {
        View view = this.f18881c;
        if (view != null) {
            if (i2 == 2) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public View getCloseView() {
        return this.f18881c;
    }

    public void setCloseView(View view) {
        this.f18881c = view;
        if (view != null) {
            view.setContentDescription("closeButton");
        }
    }

    public void clearResState() {
        this.f18884f = false;
        this.f18883e = false;
        this.f18882d = false;
    }

    public void clearResStateAndRemoveClose() {
        clearResState();
        View view = this.f18881c;
        if (view == null || view.getParent() == null) {
            return;
        }
        removeView(this.f18881c);
    }

    public static void transInfoForMraid(WebView webView, int i2, int i3, int i4, int i5) {
        C7712aa.m26198d(f18879a, "transInfoForMraid");
        try {
            int i6 = C7535b.m25216d().m25238g().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i6 == 2 ? "landscape" : i6 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", C7069a.f16126e);
            float m26444l = C7748w.m26444l(C7535b.m25216d().m25238g());
            float m26446m = C7748w.m26446m(C7535b.m25216d().m25238g());
            HashMap m26449n = C7748w.m26449n(C7535b.m25216d().m25238g());
            int intValue = ((Integer) m26449n.get("width")).intValue();
            int intValue2 = ((Integer) m26449n.get("height")).intValue();
            HashMap hashMap = new HashMap();
            hashMap.put("placementType", "inline");
            hashMap.put("state", "default");
            hashMap.put("viewable", C7069a.f16126e);
            hashMap.put("currentAppOrientation", jSONObject);
            float f2 = i2;
            float f3 = i3;
            float f4 = i4;
            float f5 = i5;
            C7870a.m27039a().m27044a(webView, f2, f3, f4, f5);
            C7870a.m27039a().m27049b(webView, f2, f3, f4, f5);
            C7870a.m27039a().m27048b(webView, m26444l, m26446m);
            C7870a.m27039a().m27051c(webView, intValue, intValue2);
            C7870a.m27039a().m27047a(webView, hashMap);
            C7870a.m27039a().m27041a(webView);
        } catch (Throwable th) {
            C7712aa.m26196b(f18879a, "transInfoForMraid", th);
        }
    }

    public void destroy() {
        removeAllViews();
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18880b;
        if (mBNativeAdvancedWebview != null && !mBNativeAdvancedWebview.isDestoryed()) {
            this.f18880b.release();
            C7336a.m24166a(this.f18880b, "onSystemDestory", "");
        }
        if (this.f18886h != null) {
            this.f18886h = null;
        }
    }

    public void show() {
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18880b;
        if (mBNativeAdvancedWebview != null && mBNativeAdvancedWebview.getParent() == null) {
            addView(this.f18880b, new ViewGroup.LayoutParams(-1, -1));
        }
        int[] iArr = new int[2];
        this.f18880b.getLocationInWindow(iArr);
        MBNativeAdvancedWebview mBNativeAdvancedWebview2 = this.f18880b;
        transInfoForMraid(mBNativeAdvancedWebview2, iArr[0], iArr[1], mBNativeAdvancedWebview2.getWidth(), this.f18880b.getHeight());
        MBNativeAdvancedWebview mBNativeAdvancedWebview3 = this.f18880b;
        if (mBNativeAdvancedWebview3 != null) {
            mBNativeAdvancedWebview3.setObject(this.f18885g);
            this.f18880b.post(new Runnable() { // from class: com.mbridge.msdk.advanced.view.MBNativeAdvancedView.1
                @Override // java.lang.Runnable
                public final void run() {
                    String str = "";
                    try {
                        try {
                            int[] iArr2 = new int[2];
                            MBNativeAdvancedView.this.f18880b.getLocationOnScreen(iArr2);
                            C7712aa.m26198d(MBNativeAdvancedView.f18879a, "coordinate:" + iArr2[0] + "--" + iArr2[1]);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("startX", C7717af.m26244a(C7535b.m25216d().m25238g(), (float) iArr2[0]));
                            jSONObject.put("startY", C7717af.m26244a(C7535b.m25216d().m25238g(), (float) iArr2[1]));
                            str = jSONObject.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b(MBNativeAdvancedView.f18879a, th.getMessage(), th);
                        }
                        C7883g.m27078a().m27080a((WebView) MBNativeAdvancedView.this.f18880b, "webviewshow", Base64.encodeToString(str.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
        }
        View view = this.f18881c;
        if (view != null) {
            if (view.getParent() == null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 28.0f), C7717af.m26267b(getContext(), 16.0f));
                layoutParams.addRule(10);
                layoutParams.addRule(11);
                layoutParams.rightMargin = C7717af.m26267b(getContext(), 2.0f);
                layoutParams.topMargin = C7717af.m26267b(getContext(), 2.0f);
                addView(this.f18881c, layoutParams);
            } else {
                bringChildToFront(this.f18881c);
            }
        }
        clearResState();
    }
}
