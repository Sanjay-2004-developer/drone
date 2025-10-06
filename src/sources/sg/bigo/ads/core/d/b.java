package sg.bigo.ads.core.d;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    private static final b f19475d = new b();

    /* renamed from: a, reason: collision with root package name */
    public sg.bigo.ads.core.d.a.a f19476a;

    /* renamed from: b, reason: collision with root package name */
    public sg.bigo.ads.core.d.b.b f19477b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f19478c = new AtomicBoolean(false);

    private b() {
    }

    public static b a() {
        return f19475d;
    }

    public final void a(String str, Map<String, String> map) {
        String str2;
        String str3;
        if (this.f19476a == null) {
            str2 = "mConfig is null, eventId =";
        } else {
            if (sg.bigo.ads.common.o.a.p()) {
                return;
            }
            if (!this.f19478c.get()) {
                str3 = "please execute initStatic first";
                sg.bigo.ads.common.k.a.a(0, "Stats", str3);
            } else if (q.a((CharSequence) str) || map == null) {
                str2 = "eventId is empty or events is null, eventId =";
            } else {
                if (this.f19476a.a(str)) {
                    sg.bigo.ads.core.d.b.b bVar = this.f19477b;
                    if (bVar != null) {
                        bVar.a(str, map);
                        return;
                    }
                    return;
                }
                str2 = "not hit report eventId=";
            }
        }
        str3 = str2.concat(String.valueOf(str));
        sg.bigo.ads.common.k.a.a(0, "Stats", str3);
    }
}
