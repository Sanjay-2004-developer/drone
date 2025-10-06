package com.bytedance.sdk.component.adexpress.p166d;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/* compiled from: TTAndroidObjectProxy.java */
/* renamed from: com.bytedance.sdk.component.adexpress.d.c */
/* loaded from: classes2.dex */
public class C2175c {

    /* renamed from: a */
    private WeakReference<InterfaceC2174b> f7092a;

    public C2175c(InterfaceC2174b interfaceC2174b) {
        this.f7092a = new WeakReference<>(interfaceC2174b);
    }

    /* renamed from: a */
    public void m11594a(InterfaceC2174b interfaceC2174b) {
        this.f7092a = new WeakReference<>(interfaceC2174b);
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        return (weakReference == null || weakReference.get() == null) ? "" : this.f7092a.get().adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        return (weakReference == null || weakReference.get() == null) ? "" : this.f7092a.get().appInfo();
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        return (weakReference == null || weakReference.get() == null) ? "" : this.f7092a.get().getTemplateInfo();
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().renderDidFinish(str);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().mo11592a(str);
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().muteVideo(str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().dynamicTrack(str);
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().changeVideoState(str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().clickEvent(str);
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().skipVideo();
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        return (weakReference == null || weakReference.get() == null) ? "" : this.f7092a.get().getCurrentVideoState();
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().initRenderFinish();
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().mo11593b(str);
    }

    @JavascriptInterface
    public void chooseAdResult(String str) {
        WeakReference<InterfaceC2174b> weakReference = this.f7092a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7092a.get().chooseAdResult(str);
    }
}
