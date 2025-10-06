package com.bytedance.sdk.component.adexpress.d;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.a.z;
import java.lang.ref.WeakReference;

/* compiled from: WebViewBridgeProxy.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<z> f2547a;

    public d(z zVar) {
        this.f2547a = new WeakReference<>(zVar);
    }

    public void a(z zVar) {
        this.f2547a = new WeakReference<>(zVar);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<z> weakReference = this.f2547a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f2547a.get().invokeMethod(str);
    }
}
