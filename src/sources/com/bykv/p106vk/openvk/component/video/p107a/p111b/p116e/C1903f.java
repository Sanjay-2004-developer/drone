package com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e;

import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1908i;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.C2335f;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VolleyResponseWrapper.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.e.f */
/* loaded from: classes.dex */
public class C1903f extends AbstractC1898a {

    /* renamed from: c */
    private AbstractC2344o f5977c;

    public C1903f(AbstractC2344o abstractC2344o, C1902e c1902e) {
        C2335f mo12331g;
        this.f5977c = abstractC2344o;
        this.f5968a = new ArrayList();
        if (abstractC2344o != null && (mo12331g = abstractC2344o.mo12331g()) != null) {
            for (int i2 = 0; i2 < mo12331g.m12389a(); i2++) {
                this.f5968a.add(new C1908i.b(mo12331g.m12390a(i2), mo12331g.m12391b(i2)));
            }
        }
        this.f5969b = c1902e;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a
    /* renamed from: a */
    public int mo10258a() {
        return this.f5977c.mo12327c();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a
    /* renamed from: b */
    public boolean mo10262b() {
        return this.f5977c.mo12327c() >= 200 && this.f5977c.mo12327c() < 300;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a
    /* renamed from: a */
    public String mo10261a(String str, String str2) {
        return m10259a(str) != null ? m10259a(str).f6040b : str2;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a
    /* renamed from: c */
    public List<C1908i.b> mo10263c() {
        return this.f5968a;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a
    /* renamed from: d */
    public InputStream mo10264d() {
        return this.f5977c.mo12330f().mo12336c();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a
    /* renamed from: e */
    public String mo10265e() {
        AbstractC2344o abstractC2344o = this.f5977c;
        return (abstractC2344o == null || abstractC2344o.mo12332h() == null) ? "http/1.1" : this.f5977c.mo12332h().toString();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.AbstractC1898a
    /* renamed from: f */
    public String mo10266f() {
        return m10260a(this.f5977c.mo12327c());
    }
}
