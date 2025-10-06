package com.ironsource.sdk.WPAD;

import android.webkit.JavascriptInterface;

/* renamed from: com.ironsource.sdk.WPAD.c */
/* loaded from: classes3.dex */
public class C7187c {

    /* renamed from: a */
    private C7188d f17248a;

    C7187c(C7188d c7188d) {
        this.f17248a = c7188d;
    }

    @JavascriptInterface
    public void receiveMessageFromExternal(String str) {
        this.f17248a.handleMessageFromAd(str);
    }
}
