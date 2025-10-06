package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;

/* compiled from: WindVanePlugin.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.windvane.h */
/* loaded from: classes3.dex */
public abstract class AbstractC7884h {

    /* renamed from: a */
    protected Context f21942a;

    /* renamed from: b */
    protected Object f21943b;

    /* renamed from: c */
    protected WindVaneWebView f21944c;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.f21942a = context;
        this.f21944c = windVaneWebView;
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        this.f21943b = obj;
        this.f21944c = windVaneWebView;
    }
}
