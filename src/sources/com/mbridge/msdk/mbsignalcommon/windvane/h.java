package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;

/* compiled from: WindVanePlugin.java */
/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    protected Context f14956a;

    /* renamed from: b, reason: collision with root package name */
    protected Object f14957b;

    /* renamed from: c, reason: collision with root package name */
    protected WindVaneWebView f14958c;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.f14956a = context;
        this.f14958c = windVaneWebView;
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        this.f14957b = obj;
        this.f14958c = windVaneWebView;
    }
}
