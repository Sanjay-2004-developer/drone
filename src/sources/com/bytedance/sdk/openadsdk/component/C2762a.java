package com.bytedance.sdk.openadsdk.component;

import android.view.View;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.component.p234f.InterfaceC2776a;

/* compiled from: AppOpenAdCallbackCollection.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.a */
/* loaded from: classes2.dex */
public class C2762a implements InterfaceC1930c.a, InterfaceC2776a {
    /* renamed from: c */
    public void mo13737c() {
    }

    /* renamed from: d */
    public void mo13738d() {
    }

    /* renamed from: e */
    public void mo13739e() {
    }

    /* renamed from: f */
    public void mo13740f() {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: a */
    public void mo10668a(long j2, int i2) {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onComplete");
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: b */
    public void mo10670b(long j2, int i2) {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onError");
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: a */
    public void mo10667a() {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onTimeOut");
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
    /* renamed from: a */
    public void mo10669a(long j2, long j3) {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onProgressUpdate");
    }

    /* renamed from: a */
    public void mo13734a(View view) {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onClickSkip");
    }

    /* renamed from: b */
    public void mo13736b(View view) {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onClickDislike");
    }

    /* renamed from: b */
    public void mo13735b() {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onCountDownFinish");
    }

    /* renamed from: a */
    public void mo13733a(int i2, int i3, boolean z) {
        C2528l.m13473a("AppOpenAdCallbackCollection", "open_ad", "onTimeChanged");
    }
}
