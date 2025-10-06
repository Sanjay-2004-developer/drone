package sg.bigo.ads.core.f.a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List<C0366a> f19602a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final List<C0366a> f19603b = new ArrayList();

    /* renamed from: sg.bigo.ads.core.f.a.a$a, reason: collision with other inner class name */
    public static final class C0366a {

        /* renamed from: a, reason: collision with root package name */
        public final String f19604a;

        /* renamed from: b, reason: collision with root package name */
        public final String f19605b;

        /* renamed from: c, reason: collision with root package name */
        public final int f19606c;

        /* renamed from: d, reason: collision with root package name */
        public final int f19607d;

        /* renamed from: e, reason: collision with root package name */
        public final String f19608e;

        public C0366a(String str, int i2, int i3, String str2, String str3) {
            this.f19605b = str;
            this.f19606c = i2;
            this.f19607d = i3;
            this.f19608e = str2;
            this.f19604a = str3;
        }

        public final boolean a() {
            return !TextUtils.isEmpty(this.f19605b);
        }

        public final boolean b() {
            return "image/jpeg".equalsIgnoreCase(this.f19608e) || "image/png".equalsIgnoreCase(this.f19608e);
        }

        public final boolean c() {
            return "image/gif".equalsIgnoreCase(this.f19608e);
        }
    }

    public static C0366a a(List<C0366a> list) {
        if (list == null) {
            return null;
        }
        for (C0366a c0366a : list) {
            if (c0366a != null) {
                return c0366a;
            }
        }
        return null;
    }

    public final C0366a a() {
        return a(this.f19602a);
    }
}
