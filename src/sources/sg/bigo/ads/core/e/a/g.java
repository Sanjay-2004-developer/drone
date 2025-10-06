package sg.bigo.ads.core.e.a;

import android.text.TextUtils;
import com.amazon.aps.shared.util.APSSharedUtil;
import java.util.Map;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.core.e.a;

/* loaded from: classes4.dex */
public class g {

    /* renamed from: b, reason: collision with root package name */
    private static final String f19592b = "g";

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, String> f19594c;

    /* renamed from: d, reason: collision with root package name */
    private final o f19595d;

    /* renamed from: e, reason: collision with root package name */
    private final String f19596e;

    /* renamed from: f, reason: collision with root package name */
    private final String f19597f;

    /* renamed from: g, reason: collision with root package name */
    private final String f19598g;

    /* renamed from: h, reason: collision with root package name */
    private final int[] f19599h = {0, 30000, 300000};

    /* renamed from: a, reason: collision with root package name */
    int f19593a = 0;

    private g(Map<String, String> map, o oVar, String str, String str2, String str3) {
        this.f19594c = map;
        this.f19595d = oVar;
        this.f19596e = str;
        this.f19597f = str2;
        this.f19598g = str3;
    }

    public static g a(Map<String, String> map, o oVar, String str, String str2, String str3) {
        return new g(map, oVar, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        if (str == null || str.length() < 40) {
            return str;
        }
        return str.substring(0, 20) + APSSharedUtil.TRUNCATE_SEPARATOR + str.substring(str.length() - 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        sg.bigo.ads.common.k.a.a(0, 3, f19592b, "Vast tracker request start, action: " + this.f19596e + ", url: " + b(this.f19597f));
        sg.bigo.ads.core.e.a.a(this.f19596e, this.f19597f, this.f19598g, false, this.f19593a, this.f19594c, new a.InterfaceC0365a() { // from class: sg.bigo.ads.core.e.a.g.2
            @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
            public final void a() {
                sg.bigo.ads.common.k.a.a(0, 3, g.f19592b, "Vast tracker request error, action: " + g.this.f19596e + ", url: " + g.b(g.this.f19597f));
                g.e(g.this);
            }

            @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
            public final boolean a(int i2) {
                return g.this.f19595d != null && g.this.f19595d.a(i2);
            }

            @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
            public final void b() {
                sg.bigo.ads.common.k.a.a(0, 3, g.f19592b, "Vast tracker request success, action: " + g.this.f19596e + ", url: " + g.b(g.this.f19597f));
            }
        });
    }

    static /* synthetic */ void e(g gVar) {
        if (TextUtils.equals("va_show", gVar.f19596e) || TextUtils.equals("va_cli", gVar.f19596e) || TextUtils.equals("va_cpn_imp", gVar.f19596e) || TextUtils.equals("va_cpn_cli", gVar.f19596e)) {
            int i2 = gVar.f19593a + 1;
            gVar.f19593a = i2;
            gVar.a(i2);
        }
    }

    final void a(int i2) {
        if (i2 >= 3) {
            sg.bigo.ads.common.k.a.a(0, 3, f19592b, "Vast tracker retry time exceed, action: " + this.f19596e + ", url: " + b(this.f19597f));
            return;
        }
        int[] iArr = this.f19599h;
        int i3 = iArr[i2 % iArr.length];
        if (i3 <= 0) {
            b();
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, f19592b, "Vast tracker retry after " + i3 + " ms, action: " + this.f19596e + ", url: " + b(this.f19597f));
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.g.1
            @Override // java.lang.Runnable
            public final void run() {
                g.this.b();
            }
        }, (long) i3);
    }
}
