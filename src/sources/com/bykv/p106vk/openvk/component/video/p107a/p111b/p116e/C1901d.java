package com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e;

import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import java.io.IOException;
import java.util.Map;

/* compiled from: NetworkSoureVolleyImpl.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.e.d */
/* loaded from: classes.dex */
public class C1901d implements InterfaceC1899b {

    /* renamed from: a */
    private AbstractC2340k f5971a;

    public C1901d() {
        this.f5971a = null;
        this.f5971a = C1924c.m10530d();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e.InterfaceC1899b
    /* renamed from: a */
    public AbstractC1898a mo10268a(C1902e c1902e) throws IOException {
        AbstractC2342m.a aVar = new AbstractC2342m.a();
        try {
            if (c1902e.f5976e != null) {
                for (Map.Entry<String, String> entry : c1902e.f5976e.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        String value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        aVar.m12456b(key, value);
                    }
                }
            }
            AbstractC2344o mo12309a = this.f5971a.mo12316a(aVar.m12454a(c1902e.f5973b).m12449a().m12457b()).mo12309a();
            C1935c.m10697b("NetworkSoureVolleyImpl", "response code = ", Integer.valueOf(mo12309a.mo12327c()));
            return new C1903f(mo12309a, c1902e);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
