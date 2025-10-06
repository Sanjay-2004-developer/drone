package com.bytedance.sdk.component.p179d.p180a;

import com.bytedance.sdk.component.p179d.InterfaceC2402i;
import com.bytedance.sdk.component.p179d.InterfaceC2405l;
import com.bytedance.sdk.component.p179d.p182c.p187c.C2378c;
import java.util.WeakHashMap;

/* compiled from: KeyGeneratorFactory.java */
/* renamed from: com.bytedance.sdk.component.d.a.b */
/* loaded from: classes2.dex */
public class C2351b {
    /* renamed from: a */
    public static InterfaceC2405l m12484a() {
        return new InterfaceC2405l() { // from class: com.bytedance.sdk.component.d.a.b.1

            /* renamed from: a */
            private WeakHashMap<String, String> f8037a = new WeakHashMap<>();

            @Override // com.bytedance.sdk.component.p179d.InterfaceC2405l
            /* renamed from: a */
            public String mo12486a(InterfaceC2402i interfaceC2402i) {
                return m12485a(interfaceC2402i.mo12611a() + "#width=" + interfaceC2402i.mo12618b() + "#height=" + interfaceC2402i.mo12620c() + "#scaletype=" + interfaceC2402i.mo12621d() + "#bitmapConfig=" + interfaceC2402i.mo12623f());
            }

            @Override // com.bytedance.sdk.component.p179d.InterfaceC2405l
            /* renamed from: b */
            public String mo12487b(InterfaceC2402i interfaceC2402i) {
                return m12485a(interfaceC2402i.mo12611a());
            }

            /* renamed from: a */
            private String m12485a(String str) {
                String str2 = this.f8037a.get(str);
                if (str2 != null) {
                    return str2;
                }
                String m12683a = C2378c.m12683a(str);
                this.f8037a.put(str, m12683a);
                return m12683a;
            }
        };
    }
}
