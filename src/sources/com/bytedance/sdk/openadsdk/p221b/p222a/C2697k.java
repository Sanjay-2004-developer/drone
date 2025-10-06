package com.bytedance.sdk.openadsdk.p221b.p222a;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.p178c.C2348a;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2479h;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2467c;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.core.C2852a;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.multipro.p272a.C3118a;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* compiled from: OverSeaLogDepend.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.k */
/* loaded from: classes2.dex */
public class C2697k implements InterfaceC2470f {

    /* renamed from: a */
    private final String f9490a = "[5603]";

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: a */
    public InterfaceC2459a mo13116a(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: a */
    public boolean mo13120a() {
        return false;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: b */
    public boolean mo13123b() {
        return false;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: c */
    public String mo13124c() {
        return "[5603]";
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: d */
    public boolean mo13125d() {
        return true;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: g */
    public int mo13128g() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: h */
    public boolean mo13129h() {
        return false;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: i */
    public boolean mo13130i() {
        return true;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: m */
    public InterfaceC2479h mo13134m() {
        return null;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: a */
    public boolean mo13121a(Context context) {
        return C2531o.m13506a(context);
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: a */
    public String mo13117a(String str) {
        return C2348a.m12479b(str, C2852a.m15434a());
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: b */
    public String mo13122b(String str) {
        return C2348a.m12476a(str, C2852a.m15434a());
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: j */
    public String mo13131j() {
        return C3164ac.m18295c();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: k */
    public InterfaceC2467c mo13132k() {
        return new C2693g();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: e */
    public Executor mo13126e() {
        return C3162aa.m18257c();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: f */
    public Executor mo13127f() {
        return C3162aa.m18264g();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: l */
    public InterfaceC2477g mo13133l() {
        InterfaceC2477g m18029a;
        synchronized (this) {
            m18029a = C3118a.m18029a(C2985o.m16723a());
        }
        return m18029a;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: a */
    public void mo13119a(final boolean z, final int i2, final String str, final String str2, long j2) {
        C2687a.m14124a(C2687a.f9426c, z, i2, j2);
        C3095b.m17790a("track_link_result", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.b.a.k.1
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", z);
                jSONObject.put("url", str2);
                if (!z) {
                    jSONObject.put("code", i2);
                    jSONObject.putOpt(NotificationCompat.CATEGORY_MESSAGE, str);
                }
                return C3093b.m17751b().m17755a("track_link_result").m17757b(jSONObject.toString());
            }
        });
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: a */
    public void mo13118a(boolean z) {
        C2687a.m14123a(C2687a.f9429f, z);
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: o */
    public boolean mo13136o() {
        return BinderPoolService.f12908a;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f
    /* renamed from: n */
    public void mo13135n() {
        C2687a.m14122a(C2687a.f9429f);
    }
}
