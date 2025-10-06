package com.mbridge.msdk.video.signal.p419a;

import android.content.res.Configuration;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.signal.InterfaceC8394a;

/* compiled from: DefaultJSActivity.java */
/* renamed from: com.mbridge.msdk.video.signal.a.a */
/* loaded from: classes4.dex */
public class C8395a implements InterfaceC8394a {
    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: a */
    public void mo28497a() {
        C7712aa.m26192a("js", "DefaultJSActivity-onPause");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: b */
    public void mo28500b() {
        C7712aa.m26192a("js", "DefaultJSActivity-onResume");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: f */
    public void mo28504f() {
        C7712aa.m26192a("js", "DefaultJSActivity-onDestory");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: c */
    public final void mo28501c() {
        C7712aa.m26192a("js", "DefaultJSActivity-onStop");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: d */
    public final void mo28502d() {
        C7712aa.m26192a("js", "DefaultJSActivity-onStart");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: e */
    public final void mo28503e() {
        C7712aa.m26192a("js", "DefaultJSActivity-onRestart");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: a */
    public void mo28499a(Configuration configuration) {
        C7712aa.m26192a("js", "DefaultJSActivity-onConfigurationChanged:" + configuration.orientation);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: g */
    public void mo28505g() {
        C7712aa.m26192a("js", "DefaultJSActivity-onBackPressed");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: h */
    public int mo28506h() {
        C7712aa.m26192a("js", "isSystemResume");
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8394a
    /* renamed from: a */
    public void mo28498a(int i2) {
        C7712aa.m26192a("js", "setSystemResume,isResume:" + i2);
    }
}
