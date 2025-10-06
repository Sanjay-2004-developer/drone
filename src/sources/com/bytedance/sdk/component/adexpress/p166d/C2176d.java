package com.bytedance.sdk.component.adexpress.p166d;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.p159a.C2133z;
import java.lang.ref.WeakReference;

/* compiled from: WebViewBridgeProxy.java */
/* renamed from: com.bytedance.sdk.component.adexpress.d.d */
/* loaded from: classes2.dex */
public class C2176d {

    /* renamed from: a */
    private WeakReference<C2133z> f7093a;

    public C2176d(C2133z c2133z) {
        this.f7093a = new WeakReference<>(c2133z);
    }

    /* renamed from: a */
    public void m11595a(C2133z c2133z) {
        this.f7093a = new WeakReference<>(c2133z);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<C2133z> weakReference = this.f7093a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7093a.get().invokeMethod(str);
    }
}
