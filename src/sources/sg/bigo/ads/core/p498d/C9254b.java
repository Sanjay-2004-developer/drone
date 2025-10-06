package sg.bigo.ads.core.p498d;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p498d.p499a.C9253a;
import sg.bigo.ads.core.p498d.p500b.C9256b;

/* renamed from: sg.bigo.ads.core.d.b */
/* loaded from: classes4.dex */
public final class C9254b {

    /* renamed from: d */
    private static final C9254b f27339d = new C9254b();

    /* renamed from: a */
    public C9253a f27340a;

    /* renamed from: b */
    public C9256b f27341b;

    /* renamed from: c */
    public final AtomicBoolean f27342c = new AtomicBoolean(false);

    private C9254b() {
    }

    /* renamed from: a */
    public static C9254b m31175a() {
        return f27339d;
    }

    /* renamed from: a */
    public final void m31176a(String str, Map<String, String> map) {
        String str2;
        String str3;
        if (this.f27340a == null) {
            str2 = "mConfig is null, eventId =";
        } else {
            if (C9108a.m30652p()) {
                return;
            }
            if (!this.f27342c.get()) {
                str3 = "please execute initStatic first";
                C9080a.m30532a(0, "Stats", str3);
            } else if (C9132q.m30789a((CharSequence) str) || map == null) {
                str2 = "eventId is empty or events is null, eventId =";
            } else {
                if (this.f27340a.m31172a(str)) {
                    C9256b c9256b = this.f27341b;
                    if (c9256b != null) {
                        c9256b.m31181a(str, map);
                        return;
                    }
                    return;
                }
                str2 = "not hit report eventId=";
            }
        }
        str3 = str2.concat(String.valueOf(str));
        C9080a.m30532a(0, "Stats", str3);
    }
}
