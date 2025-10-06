package sg.bigo.ads.core.c;

import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.c.e;
import com.iab.omid.library.bigosg.e.d;
import com.ironsource.sdk.constants.a;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public com.iab.omid.library.bigosg.b.a.b f19447a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f19448b = false;

    /* renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.bigosg.b.b f19449c;

    /* renamed from: d, reason: collision with root package name */
    private final com.iab.omid.library.bigosg.b.a f19450d;

    /* renamed from: sg.bigo.ads.core.c.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19451a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19452b;

        static {
            int[] iArr = new int[a.a().length];
            f19452b = iArr;
            try {
                iArr[a.f19453a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19452b[a.f19454b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19452b[a.f19455c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19452b[a.f19456d - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19452b[a.f19457e - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[EnumC0362b.a().length];
            f19451a = iArr2;
            try {
                iArr2[EnumC0362b.f19459a - 1] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19451a[EnumC0362b.f19460b - 1] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19451a[EnumC0362b.f19461c - 1] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19451a[EnumC0362b.f19462d - 1] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f19453a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f19454b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f19455c = 3;

        /* renamed from: d, reason: collision with root package name */
        public static final int f19456d = 4;

        /* renamed from: e, reason: collision with root package name */
        public static final int f19457e = 5;

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ int[] f19458f = {1, 2, 3, 4, 5};

        public static int[] a() {
            return (int[]) f19458f.clone();
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: sg.bigo.ads.core.c.b$b, reason: collision with other inner class name */
    public static final class EnumC0362b {

        /* renamed from: a, reason: collision with root package name */
        public static final int f19459a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f19460b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f19461c = 3;

        /* renamed from: d, reason: collision with root package name */
        public static final int f19462d = 4;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ int[] f19463e = {1, 2, 3, 4};

        public static int[] a() {
            return (int[]) f19463e.clone();
        }
    }

    b(com.iab.omid.library.bigosg.b.b bVar, com.iab.omid.library.bigosg.b.a.b bVar2) {
        this.f19449c = bVar;
        this.f19447a = bVar2;
        l lVar = (l) bVar;
        d.a(bVar, "AdSession is null");
        if (lVar.f8243c.f8294b != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        d.a(lVar);
        com.iab.omid.library.bigosg.b.a aVar = new com.iab.omid.library.bigosg.b.a(lVar);
        lVar.f8243c.f8294b = aVar;
        this.f19450d = aVar;
        if (this.f19447a == null) {
            try {
                d.b(aVar.f8174a);
                d.c(aVar.f8174a);
                l lVar2 = aVar.f8174a;
                lVar2.d();
                e.a().a(lVar2.f8243c.c(), "publishLoadedEvent", new Object[0]);
                lVar2.f8248h = true;
                a(a.h.f11170r);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        try {
            com.iab.omid.library.bigosg.b.a.c cVar = com.iab.omid.library.bigosg.b.a.c.STANDALONE;
            d.a(cVar, "Position is null");
            com.iab.omid.library.bigosg.b.a.d dVar = new com.iab.omid.library.bigosg.b.a.d(cVar);
            d.b(aVar.f8174a);
            d.c(aVar.f8174a);
            l lVar3 = aVar.f8174a;
            JSONObject a2 = dVar.a();
            lVar3.d();
            e.a().a(lVar3.f8243c.c(), "publishLoadedEvent", a2);
            lVar3.f8248h = true;
            a(a.h.f11170r);
        } catch (Exception unused2) {
        }
    }

    public final void a() {
        try {
            this.f19450d.a();
            a("impression");
        } catch (Exception unused) {
        }
    }

    public final void a(int i2) {
        String str;
        if (this.f19447a == null) {
            return;
        }
        int i3 = AnonymousClass1.f19451a[i2 - 1];
        if (i3 == 1) {
            this.f19447a.a();
            str = "video first quartile";
        } else if (i3 == 2) {
            this.f19447a.b();
            str = "video mid point";
        } else {
            if (i3 != 3) {
                if (i3 != 4) {
                    return;
                }
                this.f19447a.d();
                a("video complete");
                return;
            }
            this.f19447a.c();
            str = "video third quartile";
        }
        a(str);
    }

    public final void a(com.iab.omid.library.bigosg.b.a.a aVar) {
        com.iab.omid.library.bigosg.b.a.b bVar = this.f19447a;
        if (bVar == null) {
            return;
        }
        d.a(aVar, "InteractionType is null");
        d.b(bVar.f8179a);
        JSONObject jSONObject = new JSONObject();
        com.iab.omid.library.bigosg.e.b.a(jSONObject, "interactionType", aVar);
        bVar.f8179a.f8243c.a("adUserInteraction", jSONObject);
        a("ad user interaction: " + aVar.toString());
    }

    public final void a(String str) {
        sg.bigo.ads.common.k.a.a(0, 3, "OMSDK", "Event: " + str + " (" + this.f19449c.c() + ")");
    }

    public final void b() {
        this.f19449c.b();
        this.f19447a = null;
    }

    public final void b(int i2) {
        String str;
        if (this.f19447a == null) {
            return;
        }
        int i3 = AnonymousClass1.f19452b[i2 - 1];
        if (i3 == 1) {
            this.f19447a.e();
            str = "video pause";
        } else if (i3 == 2) {
            this.f19447a.f();
            str = "video resume";
        } else if (i3 == 3) {
            this.f19447a.g();
            str = "video buffer start";
        } else {
            if (i3 != 4) {
                if (i3 != 5) {
                    return;
                }
                this.f19447a.i();
                a("video skipped");
                return;
            }
            this.f19447a.h();
            str = "video buffer finish";
        }
        a(str);
    }
}
