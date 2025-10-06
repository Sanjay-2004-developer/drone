package com.bytedance.sdk.openadsdk.p259f;

import com.bytedance.sdk.component.p179d.InterfaceC2402i;
import com.bytedance.sdk.component.p179d.InterfaceC2412s;
import com.bytedance.sdk.component.p179d.p182c.C2360a;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import com.bytedance.sdk.component.utils.C2528l;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: StepTrackImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.f.e */
/* loaded from: classes2.dex */
public class C3068e implements InterfaceC2412s {

    /* renamed from: a */
    private static int f12559a;

    /* renamed from: b */
    private long f12560b = 0;

    /* renamed from: c */
    private long f12561c;

    /* renamed from: d */
    private boolean f12562d;

    /* renamed from: e */
    private final String f12563e;

    public C3068e() {
        f12559a++;
        this.f12563e = "image_request_" + f12559a;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2412s
    /* renamed from: a */
    public void mo12749a(String str, InterfaceC2402i interfaceC2402i) {
        if (!this.f12562d) {
            C2528l.m13477b("ImageLoaderStep", "start " + this.f12563e + " request:" + interfaceC2402i.mo12611a() + ", width:" + interfaceC2402i.mo12618b() + ",height:" + interfaceC2402i.mo12620c());
            this.f12562d = true;
        }
        this.f12560b = System.currentTimeMillis();
        C2528l.m13477b("ImageLoaderStep", this.f12563e + " start:" + m17722c(str, interfaceC2402i));
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2412s
    /* renamed from: b */
    public void mo12750b(String str, InterfaceC2402i interfaceC2402i) {
        long currentTimeMillis = System.currentTimeMillis() - this.f12560b;
        this.f12561c += currentTimeMillis;
        C2528l.m13477b("ImageLoaderStep", this.f12563e + " end:" + m17722c(str, interfaceC2402i) + ",cost：" + currentTimeMillis + " ms， total：" + this.f12561c + "\r\n");
    }

    /* renamed from: c */
    private String m17722c(String str, InterfaceC2402i interfaceC2402i) {
        C2360a m12635r;
        if (str != null) {
            str.hashCode();
            switch (str) {
                case "success":
                    return "success";
                case "raw_cache":
                    return "raw cache";
                case "image_type":
                    return "image type：";
                case "disk_cache":
                    return "disk cache";
                case "decode":
                    return "decode";
                case "failed":
                    if (!(interfaceC2402i instanceof C2375c) || (m12635r = ((C2375c) interfaceC2402i).m12635r()) == null) {
                        return C7198a.f.f17483e;
                    }
                    Throwable m12514c = m12635r.m12514c();
                    StringBuilder sb = new StringBuilder("fail：code:");
                    sb.append(m12635r.m12512a());
                    sb.append(", msg:");
                    sb.append(m12635r.m12513b());
                    sb.append(", exception:");
                    sb.append(m12514c != null ? m12514c.getMessage() : "null \r\n");
                    return sb.toString();
                case "check_duplicate":
                    return "duplicate request";
                case "memory_cache":
                    return "memory cache";
                case "net_request":
                    return "net request";
                case "generate_key":
                    return "generate key:" + interfaceC2402i.mo12622e();
                case "cache_policy":
                    return "cache policy";
            }
        }
        return str;
    }
}
