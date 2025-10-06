package com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a;

import android.content.Context;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1895d;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1897e;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import java.io.File;

/* compiled from: DiskCache.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.a.b */
/* loaded from: classes.dex */
public class C1883b extends AbstractC1882a {

    /* renamed from: a */
    public final File f5873a;

    /* renamed from: a */
    public void m10186a() {
        C1912a.m10362a(new AbstractRunnableC2513h("clear") { // from class: com.bykv.vk.openvk.component.video.a.b.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                C1883b.this.m10187b();
            }
        });
    }

    /* renamed from: b */
    public void m10187b() {
        C1895d.m10235c().m10247d();
        Context m10250a = C1897e.m10250a();
        if (m10250a != null) {
            C1888c.m10224a(m10250a).m10228a(1);
        }
        for (File file : this.f5873a.listFiles()) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a
    /* renamed from: c */
    public File mo10184c(String str) {
        return m10188e(str);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a
    /* renamed from: d */
    public File mo10185d(String str) {
        return m10188e(str);
    }

    /* renamed from: e */
    File m10188e(String str) {
        return new File(this.f5873a, str);
    }
}
