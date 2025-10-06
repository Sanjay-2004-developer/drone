package sg.bigo.ads;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.core.C9008d;
import sg.bigo.ads.common.C9068h;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.p461d.C9041b;
import sg.bigo.ads.common.p461d.p463b.C9043b;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9070b;
import sg.bigo.ads.common.p467h.C9074f;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.p477o.C9109b;
import sg.bigo.ads.common.p478p.C9111a;
import sg.bigo.ads.common.utils.C9121f;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.controller.C9138a;
import sg.bigo.ads.controller.InterfaceC9157b;
import sg.bigo.ads.controller.p481a.C9149c;
import sg.bigo.ads.controller.p487f.C9193a;
import sg.bigo.ads.controller.p487f.C9195c;
import sg.bigo.ads.controller.p487f.C9197e;
import sg.bigo.ads.controller.p487f.C9198f;
import sg.bigo.ads.core.p492a.C9222c;
import sg.bigo.ads.core.p493b.C9244b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p498d.C9254b;
import sg.bigo.ads.core.p502e.p503a.C9263c;
import sg.bigo.ads.core.player.C9330a;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes4.dex */
public class BigoAdSdk {

    /* renamed from: c */
    private static C9193a f25142c;

    /* renamed from: d */
    private static volatile C8923a f25143d;

    /* renamed from: a */
    private static final AtomicBoolean f25140a = new AtomicBoolean(false);

    /* renamed from: b */
    private static final AtomicBoolean f25141b = new AtomicBoolean(false);

    /* renamed from: e */
    private static final CopyOnWriteArrayList<InitListener> f25144e = new CopyOnWriteArrayList<>();

    /* renamed from: f */
    private static final List<Pair<String, String>> f25145f = new ArrayList();

    /* renamed from: sg.bigo.ads.BigoAdSdk$5 */
    static /* synthetic */ class C89215 {

        /* renamed from: a */
        static final /* synthetic */ int[] f25151a;

        static {
            int[] iArr = new int[ConsentOptions.values().length];
            f25151a = iArr;
            try {
                iArr[ConsentOptions.GDPR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25151a[ConsentOptions.CCPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface InitListener {
        void onInitialized();
    }

    /* renamed from: a */
    public static C8923a m29430a(Context context) {
        if (f25143d == null) {
            f25143d = new C8923a(context);
        }
        if (!f25143d.f26128c) {
            f25143d.m30262p();
        }
        return f25143d;
    }

    /* renamed from: a */
    static /* synthetic */ void m29431a(final String str) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.4
            @Override // java.lang.Runnable
            public final void run() {
                if (BigoAdSdk.f25142c != null) {
                    for (Pair pair : BigoAdSdk.f25145f) {
                        BigoAdSdk.f25142c.m30908a((String) pair.first, (String) pair.second);
                    }
                    Map<String, String> m30864b = C9149c.m30864b(str);
                    if (!C9126k.m30751a(m30864b)) {
                        for (Map.Entry<String, String> entry : m30864b.entrySet()) {
                            BigoAdSdk.f25142c.m30908a(entry.getKey(), entry.getValue());
                        }
                    }
                }
                BigoAdSdk.f25145f.clear();
            }
        });
    }

    /* renamed from: a */
    public static void m29432a(final AbstractC9003b abstractC9003b, InterfaceC9157b interfaceC9157b) {
        abstractC9003b.f26033g.f26039f = System.currentTimeMillis();
        final C9138a c9138a = new C9138a(interfaceC9157b);
        if (!f25140a.get()) {
            c9138a.mo29674a(0, 1000, 0, "Please initialize SDK before request ads.", new Pair<>(abstractC9003b, null));
            return;
        }
        final C9193a c9193a = f25142c;
        if (C9132q.m30789a((CharSequence) c9193a.f26928e.f26975a.getAppKey())) {
            c9138a.mo29674a(0, 1001, 10000, "App Id cannot be null.", (String) new Pair(abstractC9003b, null));
            return;
        }
        C9008d mo29968b = abstractC9003b.mo29968b();
        if (mo29968b != null) {
            c9138a.mo29674a(0, mo29968b.f26054a, mo29968b.f26055b, mo29968b.f26056c, (String) new Pair(abstractC9003b, null));
        } else {
            C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.7
                @Override // java.lang.Runnable
                public final void run() {
                    C9193a.this.f26935l.m30915b();
                    final a aVar = new a(abstractC9003b, c9138a, (byte) 0);
                    C9193a.this.f26929f.m30922a(new C9197e.a() { // from class: sg.bigo.ads.controller.f.a.7.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // sg.bigo.ads.controller.p487f.C9197e.a
                        /* renamed from: a */
                        public final void mo30911a(int i2) {
                            C9222c c9222c;
                            C9222c c9222c2;
                            C9193a.m30905a(C9193a.this, 1);
                            ((AbstractC9003b) aVar.f26965a).m30037a(i2);
                            C9193a.m30906a(C9193a.this, aVar);
                            c9222c = C9222c.a.f27162a;
                            c9222c.m31003b();
                            c9222c2 = C9222c.a.f27162a;
                            c9222c2.m31000a();
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // sg.bigo.ads.controller.p487f.C9197e.a
                        /* renamed from: a */
                        public final void mo30912a(int i2, int i3, String str) {
                            C9222c c9222c;
                            C9222c c9222c2;
                            ((AbstractC9003b) aVar.f26965a).m30037a(i2);
                            if (!C9193a.this.f26925b.m30879D()) {
                                C9193a.this.m30909a(aVar, 1008, i3, str);
                                return;
                            }
                            C9193a.m30906a(C9193a.this, aVar);
                            c9222c = C9222c.a.f27162a;
                            c9222c.m31003b();
                            c9222c2 = C9222c.a.f27162a;
                            c9222c2.m31000a();
                        }
                    }, 1);
                }
            });
        }
    }

    /* renamed from: a */
    static /* synthetic */ boolean m29433a(ConsentOptions consentOptions) {
        return m29434a(consentOptions, false);
    }

    /* renamed from: a */
    private static boolean m29434a(ConsentOptions consentOptions, boolean z) {
        int i2 = z ? 1 : 2;
        int i3 = C89215.f25151a[consentOptions.ordinal()];
        if (i3 == 1) {
            if (i2 == C9108a.m30650n()) {
                return false;
            }
            C9108a.m30627b(i2);
            return true;
        }
        if (i3 != 2 || i2 == C9108a.m30651o()) {
            return false;
        }
        C9108a.m30631c(i2);
        return true;
    }

    public static void addExtraHost(final String str, final String str2) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.3
            @Override // java.lang.Runnable
            public final void run() {
                if (BigoAdSdk.f25142c == null || !BigoAdSdk.f25140a.get()) {
                    BigoAdSdk.f25145f.add(Pair.create(str, str2));
                } else {
                    BigoAdSdk.f25142c.m30908a(str, str2);
                }
            }
        });
    }

    public static String getBidderToken() {
        String str;
        if (f25140a.get()) {
            C9193a c9193a = f25142c;
            if (c9193a != null) {
                if (c9193a.f26928e == null) {
                    return null;
                }
                C9198f c9198f = c9193a.f26930g;
                if (c9198f == null) {
                    c9198f = new C9198f();
                    c9193a.f26930g = c9198f;
                }
                return c9198f.m30924a(c9193a.f26928e);
            }
            str = "Error to get bidder token with empty controller.";
        } else {
            str = "Please initialize SDK before get bidder token.";
        }
        C9080a.m30532a(0, "BigoAdSdk", str);
        return null;
    }

    public static String getSDKVersion() {
        return "40102";
    }

    public static String getSDKVersionName() {
        return "4.1.2";
    }

    public static void initialize(Context context, AdConfig adConfig, InitListener initListener) {
        boolean z = !f25140a.get();
        if (!z) {
            C9080a.m30531a(2, 5, "", "Bigo Ads SDK init had been invoked.");
        }
        if (C9195c.m30916a().f26974b.get() == -1) {
            C9080a.m30531a(2, 5, "", "Bigo Ads SDK wait to initing due to empty config.");
            z = true;
        }
        if (!z) {
            C9080a.m30531a(2, 5, "", "Avoid initializing Bigo Ads SDK repeatedly.");
            if (initListener != null) {
                initListener.onInitialized();
                return;
            }
            return;
        }
        if (initListener != null) {
            f25144e.add(initListener);
        }
        C9068h.m30476a(context);
        C9068h.m30476a(adConfig);
        Context applicationContext = context.getApplicationContext();
        C9068h.m30476a(applicationContext);
        if (f25141b.getAndSet(true)) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean isDebug = adConfig.isDebug();
        C9111a.m30666a((int) (System.currentTimeMillis() / 1000));
        C9109b.f26473a = applicationContext;
        C9135t.m30805a(isDebug);
        C9025a.f26104a = applicationContext;
        final String extra = adConfig.getExtra(AdConfig.EXTRA_KEY_HOST_RULES);
        final C9193a c9193a = new C9193a(applicationContext, adConfig);
        f25142c = c9193a;
        final Runnable runnable = new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.1
            @Override // java.lang.Runnable
            public final void run() {
                BigoAdSdk.f25140a.set(true);
                BigoAdSdk.f25141b.set(false);
                BigoAdSdk.m29431a(extra);
                C9080a.m30531a(2, 4, "", "Initialized Bigo Ads SDK successfully.");
                Iterator it = BigoAdSdk.f25144e.iterator();
                while (it.hasNext()) {
                    InitListener initListener2 = (InitListener) it.next();
                    if (initListener2 != null) {
                        initListener2.onInitialized();
                    }
                }
                BigoAdSdk.f25144e.clear();
            }
        };
        c9193a.f26933j = elapsedRealtime;
        c9193a.f26928e.f26975a = adConfig;
        c9193a.f26930g = new C9198f();
        C9060c.m30442a(new C9060c.a() { // from class: sg.bigo.ads.controller.f.a.3
            @Override // sg.bigo.ads.common.p465f.C9060c.a
            /* renamed from: a */
            public final void mo30455a(Throwable th) {
                C9252a.m31116a(PathInterpolatorCompat.MAX_NUM_POINTS, IMediaPlayer.MEDIA_INFO_MEDIA_ACCURATE_SEEK_COMPLETE, Log.getStackTraceString(th));
            }
        });
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.4
            /* JADX WARN: Removed duplicated region for block: B:16:0x013d  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0169  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0186  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x028d  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x018b  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x016f  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0143  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 662
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.p487f.C9193a.AnonymousClass4.run():void");
            }
        });
    }

    public static boolean isInitialized() {
        return f25140a.get();
    }

    public static void setUserConsent(Context context, final ConsentOptions consentOptions, boolean z) {
        if (!(C9109b.f26473a != null)) {
            C9109b.f26473a = context.getApplicationContext();
        }
        C9080a.m30531a(2, 4, "", "Update the consent status from user: ".concat(String.valueOf(z)));
        boolean m29434a = m29434a(consentOptions, z);
        if (z || !m29434a) {
            return;
        }
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.2
            @Override // java.lang.Runnable
            public final void run() {
                C9074f c9074f;
                C9070b c9070b;
                C9080a.m30531a(2, 5, "", "Revoking user consent...The cached data of user will be deleted now.");
                C9254b m31175a = C9254b.m31175a();
                if (m31175a.f27341b != null) {
                    m31175a.f27341b.f27348c.m31190f();
                }
                C9244b m31074a = C9244b.m31074a();
                if (m31074a.f27277a != null) {
                    m31074a.f27277a.f27280b.m31089g();
                }
                C9263c m31218a = C9263c.m31218a();
                m31218a.m31225b();
                m31218a.f27422a.clear();
                C9330a m31513a = C9330a.m31513a();
                if (m31513a.f27792e != null) {
                    C9041b c9041b = m31513a.f27792e;
                    C9043b.m30334b();
                    c9041b.f26193a.clear();
                    c9041b.f26195c.clear();
                    c9041b.f26194b.clear();
                    c9041b.f26196d.clear();
                }
                if (m31513a.f27790c != null) {
                    m31513a.f27790c.clear();
                }
                if (m31513a.f27791d != null) {
                    m31513a.f27791d.clear();
                }
                c9074f = C9074f.a.f26334a;
                c9074f.f26313b.clear();
                c9074f.f26312a.clear();
                c9070b = C9070b.a.f26307a;
                c9070b.f26304a.evictAll();
                C9121f.m30731b(new File(C9077j.m30514a()));
                C9029a.m30273c();
                C9108a.m30654r();
                BigoAdSdk.m29433a(ConsentOptions.this);
            }
        });
    }
}
