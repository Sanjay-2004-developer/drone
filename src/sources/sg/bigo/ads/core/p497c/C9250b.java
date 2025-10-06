package sg.bigo.ads.core.p497c;

import com.iab.omid.library.bigosg.p294b.AbstractC6605b;
import com.iab.omid.library.bigosg.p294b.C6600a;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p294b.p295a.C6602b;
import com.iab.omid.library.bigosg.p294b.p295a.C6604d;
import com.iab.omid.library.bigosg.p294b.p295a.EnumC6601a;
import com.iab.omid.library.bigosg.p294b.p295a.EnumC6603c;
import com.iab.omid.library.bigosg.p296c.C6621e;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p298e.C6630d;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.core.c.b */
/* loaded from: classes4.dex */
public final class C9250b {

    /* renamed from: a */
    public C6602b f27311a;

    /* renamed from: b */
    public boolean f27312b = false;

    /* renamed from: c */
    private final AbstractC6605b f27313c;

    /* renamed from: d */
    private final C6600a f27314d;

    /* renamed from: sg.bigo.ads.core.c.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f27315a;

        /* renamed from: b */
        static final /* synthetic */ int[] f27316b;

        static {
            int[] iArr = new int[a.m31105a().length];
            f27316b = iArr;
            try {
                iArr[a.f27317a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27316b[a.f27318b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27316b[a.f27319c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27316b[a.f27320d - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27316b[a.f27321e - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[b.m31106a().length];
            f27315a = iArr2;
            try {
                iArr2[b.f27323a - 1] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27315a[b.f27324b - 1] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f27315a[b.f27325c - 1] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f27315a[b.f27326d - 1] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: sg.bigo.ads.core.c.b$a */
    public static final class a {

        /* renamed from: a */
        public static final int f27317a = 1;

        /* renamed from: b */
        public static final int f27318b = 2;

        /* renamed from: c */
        public static final int f27319c = 3;

        /* renamed from: d */
        public static final int f27320d = 4;

        /* renamed from: e */
        public static final int f27321e = 5;

        /* renamed from: f */
        private static final /* synthetic */ int[] f27322f = {1, 2, 3, 4, 5};

        /* renamed from: a */
        public static int[] m31105a() {
            return (int[]) f27322f.clone();
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: sg.bigo.ads.core.c.b$b */
    public static final class b {

        /* renamed from: a */
        public static final int f27323a = 1;

        /* renamed from: b */
        public static final int f27324b = 2;

        /* renamed from: c */
        public static final int f27325c = 3;

        /* renamed from: d */
        public static final int f27326d = 4;

        /* renamed from: e */
        private static final /* synthetic */ int[] f27327e = {1, 2, 3, 4};

        /* renamed from: a */
        public static int[] m31106a() {
            return (int[]) f27327e.clone();
        }
    }

    C9250b(AbstractC6605b abstractC6605b, C6602b c6602b) {
        this.f27313c = abstractC6605b;
        this.f27311a = c6602b;
        C6615l c6615l = (C6615l) abstractC6605b;
        C6630d.m19521a(abstractC6605b, "AdSession is null");
        if (c6615l.f13935c.f13986b != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        C6630d.m19520a(c6615l);
        C6600a c6600a = new C6600a(c6615l);
        c6615l.f13935c.f13986b = c6600a;
        this.f27314d = c6600a;
        if (this.f27311a == null) {
            try {
                C6630d.m19523b(c6600a.f13866a);
                C6630d.m19524c(c6600a.f13866a);
                C6615l c6615l2 = c6600a.f13866a;
                c6615l2.m19474d();
                C6621e.m19493a().m19500a(c6615l2.f13935c.m19537c(), "publishLoadedEvent", new Object[0]);
                c6615l2.f13940h = true;
                m31102a(C7198a.h.f17617r);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        try {
            EnumC6603c enumC6603c = EnumC6603c.STANDALONE;
            C6630d.m19521a(enumC6603c, "Position is null");
            C6604d c6604d = new C6604d(enumC6603c);
            C6630d.m19523b(c6600a.f13866a);
            C6630d.m19524c(c6600a.f13866a);
            C6615l c6615l3 = c6600a.f13866a;
            JSONObject m19463a = c6604d.m19463a();
            c6615l3.m19474d();
            C6621e.m19493a().m19500a(c6615l3.f13935c.m19537c(), "publishLoadedEvent", m19463a);
            c6615l3.f13940h = true;
            m31102a(C7198a.h.f17617r);
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public final void m31099a() {
        try {
            this.f27314d.m19452a();
            m31102a("impression");
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m31100a(int i2) {
        String str;
        if (this.f27311a == null) {
            return;
        }
        int i3 = AnonymousClass1.f27315a[i2 - 1];
        if (i3 == 1) {
            this.f27311a.m19454a();
            str = "video first quartile";
        } else if (i3 == 2) {
            this.f27311a.m19455b();
            str = "video mid point";
        } else {
            if (i3 != 3) {
                if (i3 != 4) {
                    return;
                }
                this.f27311a.m19457d();
                m31102a("video complete");
                return;
            }
            this.f27311a.m19456c();
            str = "video third quartile";
        }
        m31102a(str);
    }

    /* renamed from: a */
    public final void m31101a(EnumC6601a enumC6601a) {
        C6602b c6602b = this.f27311a;
        if (c6602b == null) {
            return;
        }
        C6630d.m19521a(enumC6601a, "InteractionType is null");
        C6630d.m19523b(c6602b.f13871a);
        JSONObject jSONObject = new JSONObject();
        C6628b.m19513a(jSONObject, "interactionType", enumC6601a);
        c6602b.f13871a.f13935c.m19535a("adUserInteraction", jSONObject);
        m31102a("ad user interaction: " + enumC6601a.toString());
    }

    /* renamed from: a */
    public final void m31102a(String str) {
        C9080a.m30531a(0, 3, "OMSDK", "Event: " + str + " (" + this.f27313c.mo19469c() + ")");
    }

    /* renamed from: b */
    public final void m31103b() {
        this.f27313c.mo19467b();
        this.f27311a = null;
    }

    /* renamed from: b */
    public final void m31104b(int i2) {
        String str;
        if (this.f27311a == null) {
            return;
        }
        int i3 = AnonymousClass1.f27316b[i2 - 1];
        if (i3 == 1) {
            this.f27311a.m19458e();
            str = "video pause";
        } else if (i3 == 2) {
            this.f27311a.m19459f();
            str = "video resume";
        } else if (i3 == 3) {
            this.f27311a.m19460g();
            str = "video buffer start";
        } else {
            if (i3 != 4) {
                if (i3 != 5) {
                    return;
                }
                this.f27311a.m19462i();
                m31102a("video skipped");
                return;
            }
            this.f27311a.m19461h();
            str = "video buffer finish";
        }
        m31102a(str);
    }
}
