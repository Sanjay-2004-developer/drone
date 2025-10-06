package sg.bigo.ads.p445a;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: sg.bigo.ads.a.a */
/* loaded from: classes4.dex */
public final class C8924a {

    /* renamed from: a */
    public final String f25154a;

    /* renamed from: b */
    public final int f25155b;

    /* renamed from: c */
    public final int f25156c;

    /* renamed from: d */
    public final boolean f25157d;

    /* renamed from: e */
    public final Bitmap f25158e;

    /* renamed from: f */
    public final c f25159f;

    /* renamed from: g */
    public final b f25160g;

    /* renamed from: sg.bigo.ads.a.a$a */
    public static class a {

        /* renamed from: a */
        public String f25161a;

        /* renamed from: b */
        public c f25162b;

        /* renamed from: c */
        public b f25163c;

        /* renamed from: d */
        private int f25164d = 0;

        /* renamed from: e */
        private int f25165e = 0;

        /* renamed from: f */
        private boolean f25166f = true;

        /* renamed from: g */
        private Bitmap f25167g;

        /* renamed from: a */
        public final C8924a m29443a() {
            return new C8924a(this.f25161a, this.f25164d, this.f25165e, this.f25166f, this.f25167g, this.f25162b, this.f25163c);
        }
    }

    /* renamed from: sg.bigo.ads.a.a$b */
    public interface b {
        /* renamed from: a */
        void mo29451a(Context context, String str, int i2, String str2);

        /* renamed from: a */
        void mo29452a(String str, String str2, String str3);
    }

    /* renamed from: sg.bigo.ads.a.a$c */
    public interface c {
        /* renamed from: a */
        void mo29454a();

        /* renamed from: b */
        void mo29455b();

        /* renamed from: c */
        void mo29456c();

        /* renamed from: d */
        void mo29457d();

        /* renamed from: e */
        void mo29458e();

        /* renamed from: f */
        void mo29459f();
    }

    public C8924a(String str, int i2, int i3, boolean z, Bitmap bitmap, c cVar, b bVar) {
        this.f25154a = str;
        this.f25155b = i2;
        this.f25156c = i3;
        this.f25157d = z;
        this.f25158e = bitmap;
        this.f25159f = cVar;
        this.f25160g = bVar;
    }
}
