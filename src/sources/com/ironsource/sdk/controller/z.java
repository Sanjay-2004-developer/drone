package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;

/* loaded from: classes3.dex */
class z {

    /* renamed from: a, reason: collision with root package name */
    private a0 f11706a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f11707b = false;

    z(a0 a0Var) {
        this.f11706a = a0Var;
    }

    @JavascriptInterface
    public String getTokenForMessaging() {
        if (this.f11707b) {
            return "";
        }
        this.f11707b = true;
        return this.f11706a.b();
    }
}
