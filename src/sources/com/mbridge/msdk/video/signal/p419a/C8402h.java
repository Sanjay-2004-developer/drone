package com.mbridge.msdk.video.signal.p419a;

import android.content.res.Configuration;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import org.json.JSONObject;

/* compiled from: JSActivityProxy.java */
/* renamed from: com.mbridge.msdk.video.signal.a.h */
/* loaded from: classes4.dex */
public final class C8402h extends C8395a {

    /* renamed from: a */
    private WebView f23991a;

    /* renamed from: b */
    private int f23992b = 0;

    public C8402h(WebView webView) {
        this.f23991a = webView;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8395a, com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: a */
    public final void mo28497a() {
        super.mo28497a();
        this.f23992b = 1;
        C7883g.m27078a().m27080a(this.f23991a, "onSystemPause", "");
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8395a, com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: b */
    public final void mo28500b() {
        super.mo28500b();
        this.f23992b = 0;
        C7883g.m27078a().m27080a(this.f23991a, "onSystemResume", "");
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8395a, com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: f */
    public final void mo28504f() {
        super.mo28504f();
        C7883g.m27078a().m27080a(this.f23991a, "onSystemDestory", "");
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8395a, com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: a */
    public final void mo28499a(Configuration configuration) {
        super.mo28499a(configuration);
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            C7883g.m27078a().m27080a(this.f23991a, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8395a, com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: g */
    public final void mo28505g() {
        super.mo28505g();
        C7883g.m27078a().m27080a(this.f23991a, "onSystemBackPressed", "");
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8395a, com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: a */
    public final void mo28498a(int i2) {
        super.mo28498a(i2);
        this.f23992b = i2;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8395a, com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: h */
    public final int mo28506h() {
        return this.f23992b;
    }
}
