package sg.bigo.ads.core.p504f.p505a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: sg.bigo.ads.core.f.a.a */
/* loaded from: classes4.dex */
public final class C9269a {

    /* renamed from: a */
    public final List<a> f27468a = new ArrayList();

    /* renamed from: b */
    public final List<a> f27469b = new ArrayList();

    /* renamed from: sg.bigo.ads.core.f.a.a$a */
    public static final class a {

        /* renamed from: a */
        public final String f27470a;

        /* renamed from: b */
        public final String f27471b;

        /* renamed from: c */
        public final int f27472c;

        /* renamed from: d */
        public final int f27473d;

        /* renamed from: e */
        public final String f27474e;

        public a(String str, int i2, int i3, String str2, String str3) {
            this.f27471b = str;
            this.f27472c = i2;
            this.f27473d = i3;
            this.f27474e = str2;
            this.f27470a = str3;
        }

        /* renamed from: a */
        public final boolean m31273a() {
            return !TextUtils.isEmpty(this.f27471b);
        }

        /* renamed from: b */
        public final boolean m31274b() {
            return "image/jpeg".equalsIgnoreCase(this.f27474e) || "image/png".equalsIgnoreCase(this.f27474e);
        }

        /* renamed from: c */
        public final boolean m31275c() {
            return "image/gif".equalsIgnoreCase(this.f27474e);
        }
    }

    /* renamed from: a */
    public static a m31271a(List<a> list) {
        if (list == null) {
            return null;
        }
        for (a aVar : list) {
            if (aVar != null) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final a m31272a() {
        return m31271a(this.f27468a);
    }
}
