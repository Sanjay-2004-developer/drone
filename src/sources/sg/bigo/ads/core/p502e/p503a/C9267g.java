package sg.bigo.ads.core.p502e.p503a;

import android.text.TextUtils;
import com.amazon.aps.shared.util.APSSharedUtil;
import java.util.Map;
import sg.bigo.ads.api.core.C9019o;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p502e.C9260a;

/* renamed from: sg.bigo.ads.core.e.a.g */
/* loaded from: classes4.dex */
public class C9267g {

    /* renamed from: b */
    private static final String f27458b = "g";

    /* renamed from: c */
    private final Map<String, String> f27460c;

    /* renamed from: d */
    private final C9019o f27461d;

    /* renamed from: e */
    private final String f27462e;

    /* renamed from: f */
    private final String f27463f;

    /* renamed from: g */
    private final String f27464g;

    /* renamed from: h */
    private final int[] f27465h = {0, 30000, 300000};

    /* renamed from: a */
    int f27459a = 0;

    private C9267g(Map<String, String> map, C9019o c9019o, String str, String str2, String str3) {
        this.f27460c = map;
        this.f27461d = c9019o;
        this.f27462e = str;
        this.f27463f = str2;
        this.f27464g = str3;
    }

    /* renamed from: a */
    public static C9267g m31252a(Map<String, String> map, C9019o c9019o, String str, String str2, String str3) {
        return new C9267g(map, c9019o, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m31254b(String str) {
        if (str == null || str.length() < 40) {
            return str;
        }
        return str.substring(0, 20) + APSSharedUtil.TRUNCATE_SEPARATOR + str.substring(str.length() - 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m31256b() {
        C9080a.m30531a(0, 3, f27458b, "Vast tracker request start, action: " + this.f27462e + ", url: " + m31254b(this.f27463f));
        C9260a.m31203a(this.f27462e, this.f27463f, this.f27464g, false, this.f27459a, this.f27460c, new C9260a.a() { // from class: sg.bigo.ads.core.e.a.g.2
            @Override // sg.bigo.ads.core.p502e.C9260a.a
            /* renamed from: a */
            public final void mo31205a() {
                C9080a.m30531a(0, 3, C9267g.f27458b, "Vast tracker request error, action: " + C9267g.this.f27462e + ", url: " + C9267g.m31254b(C9267g.this.f27463f));
                C9267g.m31259e(C9267g.this);
            }

            @Override // sg.bigo.ads.core.p502e.C9260a.a
            /* renamed from: a */
            public final boolean mo31206a(int i2) {
                return C9267g.this.f27461d != null && C9267g.this.f27461d.m30240a(i2);
            }

            @Override // sg.bigo.ads.core.p502e.C9260a.a
            /* renamed from: b */
            public final void mo31207b() {
                C9080a.m30531a(0, 3, C9267g.f27458b, "Vast tracker request success, action: " + C9267g.this.f27462e + ", url: " + C9267g.m31254b(C9267g.this.f27463f));
            }
        });
    }

    /* renamed from: e */
    static /* synthetic */ void m31259e(C9267g c9267g) {
        if (TextUtils.equals("va_show", c9267g.f27462e) || TextUtils.equals("va_cli", c9267g.f27462e) || TextUtils.equals("va_cpn_imp", c9267g.f27462e) || TextUtils.equals("va_cpn_cli", c9267g.f27462e)) {
            int i2 = c9267g.f27459a + 1;
            c9267g.f27459a = i2;
            c9267g.m31260a(i2);
        }
    }

    /* renamed from: a */
    final void m31260a(int i2) {
        if (i2 >= 3) {
            C9080a.m30531a(0, 3, f27458b, "Vast tracker retry time exceed, action: " + this.f27462e + ", url: " + m31254b(this.f27463f));
            return;
        }
        int[] iArr = this.f27465h;
        int i3 = iArr[i2 % iArr.length];
        if (i3 <= 0) {
            m31256b();
            return;
        }
        C9080a.m30531a(0, 3, f27458b, "Vast tracker retry after " + i3 + " ms, action: " + this.f27462e + ", url: " + m31254b(this.f27463f));
        C9060c.m30440a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.g.1
            @Override // java.lang.Runnable
            public final void run() {
                C9267g.this.m31256b();
            }
        }, (long) i3);
    }
}
