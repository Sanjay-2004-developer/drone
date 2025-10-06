package com.bytedance.sdk.openadsdk.f;

import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.s;
import com.bytedance.sdk.component.utils.l;
import com.ironsource.sdk.constants.a;

/* compiled from: StepTrackImpl.java */
/* loaded from: classes2.dex */
public class e implements s {

    /* renamed from: a, reason: collision with root package name */
    private static int f7280a;

    /* renamed from: b, reason: collision with root package name */
    private long f7281b = 0;

    /* renamed from: c, reason: collision with root package name */
    private long f7282c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7283d;

    /* renamed from: e, reason: collision with root package name */
    private final String f7284e;

    public e() {
        f7280a++;
        this.f7284e = "image_request_" + f7280a;
    }

    @Override // com.bytedance.sdk.component.d.s
    public void a(String str, i iVar) {
        if (!this.f7283d) {
            l.b("ImageLoaderStep", "start " + this.f7284e + " request:" + iVar.a() + ", width:" + iVar.b() + ",height:" + iVar.c());
            this.f7283d = true;
        }
        this.f7281b = System.currentTimeMillis();
        l.b("ImageLoaderStep", this.f7284e + " start:" + c(str, iVar));
    }

    @Override // com.bytedance.sdk.component.d.s
    public void b(String str, i iVar) {
        long currentTimeMillis = System.currentTimeMillis() - this.f7281b;
        this.f7282c += currentTimeMillis;
        l.b("ImageLoaderStep", this.f7284e + " end:" + c(str, iVar) + ",cost：" + currentTimeMillis + " ms， total：" + this.f7282c + "\r\n");
    }

    private String c(String str, i iVar) {
        com.bytedance.sdk.component.d.c.a r2;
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
                    if (!(iVar instanceof com.bytedance.sdk.component.d.c.c) || (r2 = ((com.bytedance.sdk.component.d.c.c) iVar).r()) == null) {
                        return a.f.f11133e;
                    }
                    Throwable c2 = r2.c();
                    StringBuilder sb = new StringBuilder("fail：code:");
                    sb.append(r2.a());
                    sb.append(", msg:");
                    sb.append(r2.b());
                    sb.append(", exception:");
                    sb.append(c2 != null ? c2.getMessage() : "null \r\n");
                    return sb.toString();
                case "check_duplicate":
                    return "duplicate request";
                case "memory_cache":
                    return "memory cache";
                case "net_request":
                    return "net request";
                case "generate_key":
                    return "generate key:" + iVar.e();
                case "cache_policy":
                    return "cache policy";
            }
        }
        return str;
    }
}
