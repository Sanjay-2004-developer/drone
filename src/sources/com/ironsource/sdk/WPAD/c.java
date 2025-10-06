package com.ironsource.sdk.WPAD;

import android.webkit.JavascriptInterface;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private d f10919a;

    c(d dVar) {
        this.f10919a = dVar;
    }

    @JavascriptInterface
    public void receiveMessageFromExternal(String str) {
        this.f10919a.handleMessageFromAd(str);
    }
}
