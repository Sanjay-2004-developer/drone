package com.mbridge.msdk.splash.view;

import android.app.Activity;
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
import com.mbridge.msdk.dycreator.listener.DyCountDownListener;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7726ao;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.splash.signal.C8139b;
import com.mbridge.msdk.splash.signal.C8140c;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBSplashView extends RelativeLayout {

    /* renamed from: a */
    private static String f23026a = "MBSplashView";

    /* renamed from: b */
    private int f23027b;

    /* renamed from: c */
    private MBSplashWebview f23028c;

    /* renamed from: d */
    private ViewGroup f23029d;

    /* renamed from: e */
    private View f23030e;

    /* renamed from: f */
    private View f23031f;

    /* renamed from: g */
    private int f23032g;

    /* renamed from: h */
    private boolean f23033h;

    /* renamed from: i */
    private boolean f23034i;

    /* renamed from: j */
    private boolean f23035j;

    /* renamed from: k */
    private ViewGroup f23036k;

    /* renamed from: l */
    private View f23037l;

    /* renamed from: m */
    private boolean f23038m;

    /* renamed from: n */
    private boolean f23039n;

    /* renamed from: o */
    private RelativeLayout.LayoutParams f23040o;

    /* renamed from: p */
    private C8139b f23041p;

    /* renamed from: q */
    private DyCountDownListener f23042q;

    public void setH5Ready(boolean z) {
        this.f23033h = z;
    }

    public void setVideoReady(boolean z) {
        this.f23034i = z;
    }

    public void setImageReady(boolean z) {
        this.f23035j = z;
    }

    public boolean isH5Ready() {
        return this.f23033h;
    }

    public boolean isVideoReady() {
        return this.f23034i;
    }

    public boolean isImageReady() {
        return this.f23035j;
    }

    public boolean isDynamicView() {
        return this.f23038m;
    }

    public void setDynamicView(boolean z) {
        this.f23038m = z;
    }

    public boolean isAttach() {
        return this.f23039n;
    }

    public void resetLoadState() {
        this.f23034i = false;
        this.f23033h = false;
    }

    public C8139b getSplashSignalCommunicationImpl() {
        return this.f23041p;
    }

    public void setDyCountDownListener(DyCountDownListener dyCountDownListener) {
        this.f23042q = dyCountDownListener;
    }

    public void setSplashSignalCommunicationImpl(C8139b c8139b) {
        this.f23041p = c8139b;
        MBSplashWebview mBSplashWebview = this.f23028c;
        if (mBSplashWebview != null) {
            mBSplashWebview.setObject(c8139b);
        }
    }

    public MBSplashView(Context context) {
        this(context, null);
    }

    public MBSplashView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBSplashView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m27893b();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m27893b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f23039n = true;
    }

    /* renamed from: b */
    private void m27893b() {
        setBackgroundColor(0);
        this.f23027b = getResources().getConfiguration().orientation;
    }

    public void setSplashNativeView(View view) {
        if (view != null) {
            this.f23037l = view;
        }
    }

    public MBSplashWebview getSplashWebview() {
        return this.f23028c;
    }

    public void setSplashWebview(MBSplashWebview mBSplashWebview) {
        this.f23028c = mBSplashWebview;
        C8139b c8139b = this.f23041p;
        if (c8139b != null) {
            mBSplashWebview.setObject(c8139b);
        }
    }

    public void changeCloseBtnState(int i2) {
        View view = this.f23030e;
        if (view != null) {
            if (i2 == 2) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public View getCloseView() {
        return this.f23030e;
    }

    public void setCloseView(View view) {
        this.f23030e = view;
        if (view != null) {
            view.setContentDescription("closeButton");
        }
    }

    public View getIconVg() {
        return this.f23031f;
    }

    public void setIconVg(View view, RelativeLayout.LayoutParams layoutParams) {
        this.f23031f = view;
        this.f23040o = layoutParams;
    }

    public void show() {
        View view;
        View view2;
        View view3;
        ViewGroup viewGroup;
        if (this.f23041p != null && (viewGroup = this.f23036k) != null && (viewGroup.getContext() instanceof Activity)) {
            this.f23041p.m27818a(this.f23036k.getContext());
        }
        if (this.f23031f == null) {
            if (this.f23038m && (view3 = this.f23037l) != null) {
                if (view3.getParent() != null) {
                    C7726ao.m26337a(this.f23037l);
                }
                addView(this.f23037l, new ViewGroup.LayoutParams(-1, -1));
            } else {
                MBSplashWebview mBSplashWebview = this.f23028c;
                if (mBSplashWebview != null && mBSplashWebview.getParent() == null) {
                    addView(this.f23028c, new ViewGroup.LayoutParams(-1, -1));
                }
                m27894c();
            }
        } else {
            if (this.f23029d == null) {
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                this.f23029d = relativeLayout;
                relativeLayout.setId(2147482647);
            }
            if (this.f23027b == 2) {
                this.f23032g = C7717af.m26299i(getContext());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(0, this.f23029d.getId());
                if (this.f23038m && (view2 = this.f23037l) != null) {
                    if (view2.getParent() != null) {
                        C7726ao.m26337a(this.f23037l);
                    }
                    addView(this.f23037l, layoutParams);
                } else {
                    MBSplashWebview mBSplashWebview2 = this.f23028c;
                    if (mBSplashWebview2 != null && mBSplashWebview2.getParent() == null) {
                        addView(this.f23028c, layoutParams);
                    }
                    m27894c();
                }
                ViewGroup viewGroup2 = this.f23029d;
                if (viewGroup2 != null && viewGroup2.getParent() == null) {
                    int i2 = this.f23040o.width;
                    C7726ao.m26337a(this.f23031f);
                    int i3 = this.f23032g;
                    if (i2 > i3 / 4) {
                        i2 = i3 / 4;
                    }
                    this.f23029d.addView(this.f23031f, i2, -1);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, -1);
                    layoutParams2.addRule(11);
                    layoutParams2.addRule(13);
                    addView(this.f23029d, layoutParams2);
                }
            } else {
                this.f23032g = C7717af.m26296h(getContext());
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.addRule(2, this.f23029d.getId());
                if (this.f23038m && (view = this.f23037l) != null) {
                    if (view.getParent() != null) {
                        C7726ao.m26337a(this.f23037l);
                    }
                    addView(this.f23037l, layoutParams3);
                } else {
                    MBSplashWebview mBSplashWebview3 = this.f23028c;
                    if (mBSplashWebview3 != null && mBSplashWebview3.getParent() == null) {
                        addView(this.f23028c, layoutParams3);
                    }
                    m27894c();
                }
                ViewGroup viewGroup3 = this.f23029d;
                if (viewGroup3 != null && viewGroup3.getParent() == null) {
                    int i4 = this.f23040o.height;
                    int i5 = this.f23032g;
                    if (i4 > i5 / 4) {
                        i4 = i5 / 4;
                    }
                    C7726ao.m26337a(this.f23031f);
                    this.f23029d.addView(this.f23031f, -1, i4);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, i4);
                    layoutParams4.addRule(12);
                    addView(this.f23029d, layoutParams4);
                }
            }
        }
        View view4 = this.f23030e;
        if (view4 != null) {
            if (view4.getParent() == null) {
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 100.0f), C7717af.m26267b(getContext(), 30.0f));
                layoutParams5.addRule(10);
                layoutParams5.addRule(11);
                layoutParams5.rightMargin = C7717af.m26267b(getContext(), 10.0f);
                layoutParams5.topMargin = C7717af.m26267b(getContext(), 10.0f);
                addView(this.f23030e, layoutParams5);
            } else {
                bringChildToFront(this.f23030e);
            }
        }
        clearResState();
    }

    public void clearResState() {
        this.f23035j = false;
        this.f23034i = false;
        this.f23033h = false;
    }

    public void updateCountdown(int i2) {
        DyCountDownListener dyCountDownListener;
        View view;
        if (this.f23028c != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("countdown", i2);
                C7883g.m27078a().m27080a((WebView) this.f23028c, "updateCountdown", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            if (this.f23038m && (view = this.f23037l) != null && (view instanceof MBSplashNativeView)) {
                ((MBSplashNativeView) view).updateCountDown(i2);
            }
            if (!this.f23038m || (dyCountDownListener = this.f23042q) == null) {
                return;
            }
            dyCountDownListener.getCountDownValue(i2);
        }
    }

    /* renamed from: c */
    private void m27894c() {
        int[] iArr = new int[2];
        this.f23028c.getLocationInWindow(iArr);
        MBSplashWebview mBSplashWebview = this.f23028c;
        transInfoForMraid(mBSplashWebview, iArr[0], iArr[1], mBSplashWebview.getWidth(), this.f23028c.getHeight());
        MBSplashWebview mBSplashWebview2 = this.f23028c;
        if (mBSplashWebview2 != null) {
            mBSplashWebview2.setObject(this.f23041p);
            this.f23028c.post(new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashView.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7712aa.m26192a(MBSplashView.f23026a, "webviewshow");
                        String str = "";
                        try {
                            int[] iArr2 = new int[2];
                            MBSplashView.this.f23028c.getLocationOnScreen(iArr2);
                            C7712aa.m26198d(MBSplashView.f23026a, "coordinate:" + iArr2[0] + "--" + iArr2[1]);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("startX", C7717af.m26244a(C7535b.m25216d().m25238g(), (float) iArr2[0]));
                            jSONObject.put("startY", C7717af.m26244a(C7535b.m25216d().m25238g(), (float) iArr2[1]));
                            str = jSONObject.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b(MBSplashView.f23026a, th.getMessage(), th);
                        }
                        C7883g.m27078a().m27080a((WebView) MBSplashView.this.f23028c, "webviewshow", Base64.encodeToString(str.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
        }
    }

    public static void transInfoForMraid(WebView webView, int i2, int i3, int i4, int i5) {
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
            hashMap.put("placementType", "Interstitial");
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
            C7712aa.m26196b(f23026a, "transInfoForMraid", th);
        }
    }

    public void onResume() {
        View view = this.f23037l;
        if (view == null || !(view instanceof MBSplashNativeView)) {
            return;
        }
        ((MBSplashNativeView) view).setIsPause(false);
    }

    public void onPause() {
        View view = this.f23037l;
        if (view == null || !(view instanceof MBSplashNativeView)) {
            return;
        }
        ((MBSplashNativeView) view).setIsPause(true);
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        View view = this.f23037l;
        if (view == null || !(view instanceof MBSplashNativeView)) {
            return;
        }
        ((MBSplashNativeView) view).setNotchPadding(i2, i3, i4, i5);
    }

    public void destroy() {
        removeAllViews();
        ViewGroup viewGroup = this.f23036k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        MBSplashWebview mBSplashWebview = this.f23028c;
        if (mBSplashWebview == null || mBSplashWebview.isDestoryed()) {
            return;
        }
        this.f23028c.release();
        C8140c.m27838a(this.f23028c, "onSystemDestory", "");
    }

    public ViewGroup getDevContainer() {
        return this.f23036k;
    }

    public void setDevContainer(ViewGroup viewGroup) {
        this.f23036k = viewGroup;
    }
}
