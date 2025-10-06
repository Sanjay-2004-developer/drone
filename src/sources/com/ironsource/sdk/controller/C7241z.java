package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;

/* renamed from: com.ironsource.sdk.controller.z */
/* loaded from: classes3.dex */
class C7241z {

    /* renamed from: a */
    private C7209a0 f18282a;

    /* renamed from: b */
    private boolean f18283b = false;

    C7241z(C7209a0 c7209a0) {
        this.f18282a = c7209a0;
    }

    @JavascriptInterface
    public String getTokenForMessaging() {
        if (this.f18283b) {
            return "";
        }
        this.f18283b = true;
        return this.f18282a.m23103b();
    }
}
