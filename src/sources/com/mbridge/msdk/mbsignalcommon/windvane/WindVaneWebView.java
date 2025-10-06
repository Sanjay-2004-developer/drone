package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class WindVaneWebView extends BaseWebView {

    /* renamed from: b */
    protected C7887k f21904b;

    /* renamed from: c */
    protected InterfaceC7879c f21905c;

    /* renamed from: d */
    protected C7882f f21906d;

    /* renamed from: e */
    private Object f21907e;

    /* renamed from: f */
    private Object f21908f;

    /* renamed from: g */
    private String f21909g;

    /* renamed from: h */
    private InterfaceC7880d f21910h;

    /* renamed from: i */
    private String f21911i;

    /* renamed from: j */
    private String f21912j;

    /* renamed from: k */
    private int f21913k;

    /* renamed from: l */
    private boolean f21914l;

    /* renamed from: m */
    private float f21915m;

    /* renamed from: n */
    private float f21916n;

    public WindVaneWebView(Context context) {
        super(context);
        this.f21914l = false;
        this.f21915m = 0.0f;
        this.f21916n = 0.0f;
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21914l = false;
        this.f21915m = 0.0f;
        this.f21916n = 0.0f;
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f21914l = false;
        this.f21915m = 0.0f;
        this.f21916n = 0.0f;
    }

    public void setSignalCommunication(InterfaceC7879c interfaceC7879c) {
        this.f21905c = interfaceC7879c;
        interfaceC7879c.mo27068a(this);
    }

    public InterfaceC7879c getSignalCommunication() {
        return this.f21905c;
    }

    public void setRid(String str) {
        this.f21911i = str;
    }

    public String getRid() {
        return this.f21911i;
    }

    public String getLocalRequestId() {
        return this.f21912j;
    }

    public void setLocalRequestId(String str) {
        this.f21912j = str;
    }

    public void setTempTypeForMetrics(int i2) {
        this.f21913k = i2;
    }

    public Object getJsObject(String str) {
        C7882f c7882f = this.f21906d;
        if (c7882f == null) {
            return null;
        }
        return c7882f.m27074a(str);
    }

    public void registerWindVanePlugin(Class cls) {
        C7882f c7882f = this.f21906d;
        if (c7882f == null) {
            return;
        }
        c7882f.m27077a(cls.getSimpleName(), cls);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.BaseWebView
    /* renamed from: a */
    protected final void mo27016a() {
        super.mo27016a();
        getSettings().setSavePassword(false);
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        if (this.f21904b == null) {
            this.f21904b = new C7887k(this);
        }
        setWebViewChromeClient(this.f21904b);
        this.mWebViewClient = new C7888l();
        setWebViewClient(this.mWebViewClient);
        if (this.f21905c == null) {
            C7885i c7885i = new C7885i(this.f21854a);
            this.f21905c = c7885i;
            setSignalCommunication(c7885i);
        }
        this.f21906d = new C7882f(this.f21854a, this);
    }

    public void setApiManagerContext(Context context) {
        C7882f c7882f = this.f21906d;
        if (c7882f != null) {
            c7882f.m27075a(context);
        }
    }

    public void setApiManagerJSFactory(Object obj) {
        C7882f c7882f = this.f21906d;
        if (c7882f != null) {
            c7882f.m27076a(obj);
        }
    }

    public void setWebViewChromeClient(C7887k c7887k) {
        this.f21904b = c7887k;
        setWebChromeClient(c7887k);
    }

    public void setObject(Object obj) {
        this.f21907e = obj;
    }

    public Object getObject() {
        return this.f21907e;
    }

    public void setMraidObject(Object obj) {
        this.f21908f = obj;
    }

    public Object getMraidObject() {
        return this.f21908f;
    }

    public void setWebViewListener(InterfaceC7880d interfaceC7880d) {
        this.f21910h = interfaceC7880d;
        C7887k c7887k = this.f21904b;
        if (c7887k != null) {
            c7887k.m27090a(interfaceC7880d);
        }
        if (this.mWebViewClient != null) {
            this.mWebViewClient.m27019a(interfaceC7880d);
        }
    }

    public InterfaceC7880d getWebViewListener() {
        return this.f21910h;
    }

    public boolean isDestoryed() {
        return this.f21914l;
    }

    public void release() {
        try {
            if (!this.f21914l) {
                HashMap hashMap = new HashMap();
                hashMap.put("type", this.f21913k + "");
                if (this.f21913k == 1) {
                    C7697m.m26065a().m26096b("2000135", this.f21912j, hashMap);
                } else {
                    C7697m.m26065a().m26090a("2000135", this.f21912j, hashMap);
                }
            }
        } catch (Exception unused) {
        }
        try {
            setVisibility(8);
            removeAllViews();
            setDownloadListener(null);
            this.f21907e = null;
            if (C7717af.m26308m(getContext()) == 0) {
                this.f21914l = true;
                destroy();
            } else {
                new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WindVaneWebView.this.f21914l = true;
                        WindVaneWebView.this.destroy();
                    }
                }, r1 * 1000);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void clearWebView() {
        if (this.f21914l) {
            return;
        }
        loadUrl("about:blank");
    }

    public void setWebViewTransparent() {
        super.setTransparent();
    }

    public String getCampaignId() {
        return this.f21909g;
    }

    public void setCampaignId(String str) {
        this.f21909g = str;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mWebViewClient != null && (this.mWebViewClient.m27020b() instanceof IntentFilter)) {
            String url = getUrl();
            if (!TextUtils.isEmpty(url) && url.contains("https://play.google.com")) {
                if (motionEvent.getAction() == 0) {
                    this.f21915m = motionEvent.getRawX();
                    this.f21916n = motionEvent.getRawY();
                } else {
                    float rawX = motionEvent.getRawX() - this.f21915m;
                    float y = motionEvent.getY() - this.f21916n;
                    if ((rawX >= 0.0f || rawX * (-1.0f) <= 48) && ((rawX <= 0.0f || rawX <= 48) && ((y >= 0.0f || (-1.0f) * y <= 48) && (y <= 0.0f || y <= 48)))) {
                        setClickable(false);
                        return true;
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
