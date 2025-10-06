package com.bytedance.sdk.openadsdk.component;

import android.view.View;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.l;

/* compiled from: AppOpenAdCallbackCollection.java */
/* loaded from: classes2.dex */
public class a implements c.a, com.bytedance.sdk.openadsdk.component.f.a {
    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.a
    public void a(long j2, int i2) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onComplete");
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.a
    public void b(long j2, int i2) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onError");
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.a
    public void a() {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onTimeOut");
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c.a
    public void a(long j2, long j3) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onProgressUpdate");
    }

    public void a(View view) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onClickSkip");
    }

    public void b(View view) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onClickDislike");
    }

    public void b() {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onCountDownFinish");
    }

    public void a(int i2, int i3, boolean z) {
        l.a("AppOpenAdCallbackCollection", "open_ad", "onTimeChanged");
    }
}
