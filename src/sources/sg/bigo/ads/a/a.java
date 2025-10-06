package sg.bigo.ads.a;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f17454a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17455b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17456c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f17457d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f17458e;

    /* renamed from: f, reason: collision with root package name */
    public final c f17459f;

    /* renamed from: g, reason: collision with root package name */
    public final b f17460g;

    /* renamed from: sg.bigo.ads.a.a$a, reason: collision with other inner class name */
    public static class C0320a {

        /* renamed from: a, reason: collision with root package name */
        public String f17461a;

        /* renamed from: b, reason: collision with root package name */
        public c f17462b;

        /* renamed from: c, reason: collision with root package name */
        public b f17463c;

        /* renamed from: d, reason: collision with root package name */
        private int f17464d = 0;

        /* renamed from: e, reason: collision with root package name */
        private int f17465e = 0;

        /* renamed from: f, reason: collision with root package name */
        private boolean f17466f = true;

        /* renamed from: g, reason: collision with root package name */
        private Bitmap f17467g;

        public final a a() {
            return new a(this.f17461a, this.f17464d, this.f17465e, this.f17466f, this.f17467g, this.f17462b, this.f17463c);
        }
    }

    public interface b {
        void a(Context context, String str, int i2, String str2);

        void a(String str, String str2, String str3);
    }

    public interface c {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();
    }

    public a(String str, int i2, int i3, boolean z, Bitmap bitmap, c cVar, b bVar) {
        this.f17454a = str;
        this.f17455b = i2;
        this.f17456c = i3;
        this.f17457d = z;
        this.f17458e = bitmap;
        this.f17459f = cVar;
        this.f17460g = bVar;
    }
}
