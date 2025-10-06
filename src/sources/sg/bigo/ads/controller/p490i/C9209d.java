package sg.bigo.ads.controller.p490i;

import org.json.JSONObject;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.common.InterfaceC9053e;

/* renamed from: sg.bigo.ads.controller.i.d */
/* loaded from: classes4.dex */
public final class C9209d {
    /* renamed from: a */
    public static String m30989a(AbstractC9003b abstractC9003b, InterfaceC9053e interfaceC9053e) {
        int i2;
        long j2;
        int i3;
        if (abstractC9003b != null) {
            i2 = abstractC9003b.f26030d;
            i3 = abstractC9003b.f26031e;
            j2 = abstractC9003b.f26032f;
        } else {
            i2 = 0;
            j2 = 0;
            i3 = 0;
        }
        if (i2 <= 0) {
            i2 = interfaceC9053e.mo30410f();
        }
        if (i3 <= 0) {
            i3 = interfaceC9053e.mo30411g();
        }
        if (j2 <= 0) {
            j2 = interfaceC9053e.mo30412h();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ad_a", Integer.valueOf(i2));
            jSONObject.putOpt("ad_g", Integer.valueOf(i3));
            jSONObject.putOpt("ad_channel", interfaceC9053e.mo30409e());
            jSONObject.putOpt("ad_active", Long.valueOf(j2));
            jSONObject.putOpt("ad_ins", Long.valueOf(interfaceC9053e.mo30403aa()));
            jSONObject.putOpt("ad_upd", Long.valueOf(interfaceC9053e.mo30404ab()));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
