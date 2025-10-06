package com.bytedance.sdk.openadsdk.core.p239a;

import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: AdCallBackAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.a.a */
/* loaded from: classes2.dex */
public class C2853a implements InterfaceC2986p.a {

    /* renamed from: a */
    private final InterfaceC2986p.a f10754a;

    public C2853a(InterfaceC2986p.a aVar) {
        this.f10754a = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
    /* renamed from: a */
    public void mo14582a(final int i2, final String str) {
        if (this.f10754a != null) {
            if (C3162aa.m18262e()) {
                this.f10754a.mo14582a(i2, str);
            } else {
                C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C2853a.this.f10754a.mo14582a(i2, str);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.a
    /* renamed from: a */
    public void mo14583a(final C2928a c2928a, final C2929b c2929b) {
        if (this.f10754a != null) {
            if (C3162aa.m18262e()) {
                this.f10754a.mo14583a(c2928a, c2929b);
            } else {
                C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C2853a.this.f10754a.mo14583a(c2928a, c2929b);
                    }
                });
            }
        }
    }
}
