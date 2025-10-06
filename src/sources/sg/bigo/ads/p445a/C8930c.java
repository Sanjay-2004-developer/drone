package sg.bigo.ads.p445a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsIntent;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.p445a.C8924a;
import sg.bigo.ads.p445a.p446a.C8925a;
import sg.bigo.ads.p445a.p446a.C8926b;

/* renamed from: sg.bigo.ads.a.c */
/* loaded from: classes4.dex */
public final class C8930c {

    /* renamed from: a */
    private static boolean f25201a = true;

    /* renamed from: a */
    private static void m29468a() {
        C9080a.m30531a(0, 3, "ChromeTabsStatic", "Chrome tabs libs does not exist.");
        f25201a = false;
    }

    /* renamed from: a */
    public static void m29469a(final Context context) {
        m29472a(context, "", null, "warmup", new Runnable() { // from class: sg.bigo.ads.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                C8929b m29462a = C8929b.m29462a();
                Context context2 = context;
                if (context2 != null) {
                    C9080a.m30531a(0, 3, "ChromeTabsStatic", "Chrome tabs warming up.");
                    m29462a.m29466a(context2.getApplicationContext());
                }
            }
        });
    }

    /* renamed from: a */
    public static void m29470a(final Context context, final String str, final int i2, final int i3, final boolean z, final Bitmap bitmap, final C8924a.c cVar, final C8924a.b bVar) {
        m29472a(context, str, bVar, MRAIDPresenter.OPEN, new Runnable() { // from class: sg.bigo.ads.a.c.2
            @Override // java.lang.Runnable
            public final void run() {
                Uri uri;
                final C8929b m29462a = C8929b.m29462a();
                Context context2 = context;
                final String str2 = str;
                int i4 = i2;
                int i5 = i3;
                boolean z2 = z;
                Bitmap bitmap2 = bitmap;
                final C8924a.c cVar2 = cVar;
                final C8924a.b bVar2 = bVar;
                if (!TextUtils.isEmpty(str2)) {
                    m29462a.f25184b.remove(str2);
                }
                C9080a.m30531a(0, 3, "ChromeTabsStatic", "Start load url: " + str2 + " with chrome tab current thread: " + Thread.currentThread().getName() + ".");
                try {
                    uri = Uri.parse(str2);
                } catch (Exception unused) {
                    uri = null;
                }
                if (uri == null) {
                    C9080a.m30532a(0, "ChromeTabsStatic", "Stop open chrome tab with error url.");
                    if (bVar2 != null) {
                        bVar2.mo29451a(context2, str2, 3, "Invalid url");
                        return;
                    }
                    return;
                }
                m29462a.m29466a(context2);
                m29462a.f25183a.f25171d = new CustomTabsCallback() { // from class: sg.bigo.ads.a.b.1

                    /* renamed from: a */
                    final /* synthetic */ C8924a.c f25193a;

                    AnonymousClass1(final C8924a.c cVar22) {
                        r2 = cVar22;
                    }

                    @Override // androidx.browser.customtabs.CustomTabsCallback
                    public final void onNavigationEvent(int i6, Bundle bundle) {
                        super.onNavigationEvent(i6, bundle);
                        if (r2 == null) {
                            return;
                        }
                        C9080a.m30531a(0, 3, "ChromeTabsStatic", "Receive custom tab event: " + C8929b.m29460a(i6));
                        if (i6 == 5) {
                            r2.mo29454a();
                            return;
                        }
                        if (i6 == 1) {
                            r2.mo29455b();
                            return;
                        }
                        if (i6 == 3) {
                            r2.mo29457d();
                            return;
                        }
                        if (i6 == 4) {
                            r2.mo29456c();
                            return;
                        }
                        if (i6 == 2) {
                            r2.mo29458e();
                        } else if (i6 == 6) {
                            r2.mo29459f();
                            C8929b.this.f25183a.f25171d = null;
                        }
                    }
                };
                CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(m29462a.f25183a.m29444a());
                if (i4 != 0) {
                    builder.setToolbarColor(i4);
                }
                if (i5 != 0) {
                    builder.setSecondaryToolbarColor(i5);
                }
                if (bitmap2 != null) {
                    builder.setCloseButtonIcon(bitmap2);
                }
                builder.setShowTitle(z2);
                CustomTabsIntent build = builder.build();
                try {
                    Context m30250a = C9027c.m30250a();
                    if (m30250a == null) {
                        m30250a = context2;
                    }
                    C8925a.b anonymousClass2 = new C8925a.b() { // from class: sg.bigo.ads.a.b.2

                        /* renamed from: a */
                        final /* synthetic */ C8924a.b f25195a;

                        /* renamed from: b */
                        final /* synthetic */ String f25196b;

                        AnonymousClass2(final C8924a.b bVar22, final String str22) {
                            r2 = bVar22;
                            r3 = str22;
                        }

                        @Override // sg.bigo.ads.p445a.p446a.C8925a.b
                        /* renamed from: a */
                        public final void mo29449a(Context context3, C8926b.a aVar) {
                            C8924a.b bVar3 = r2;
                            if (bVar3 != null) {
                                bVar3.mo29451a(context3, r3, 2, aVar == null ? "" : aVar.f25177b);
                            }
                        }

                        @Override // sg.bigo.ads.p445a.p446a.C8925a.b
                        /* renamed from: a */
                        public final void mo29450a(C8926b.a aVar) {
                            C8924a.b bVar3 = r2;
                            if (bVar3 == null || aVar == null) {
                                return;
                            }
                            bVar3.mo29452a(aVar.f25180e, aVar.f25179d, aVar.f25178c);
                        }
                    };
                    C8926b.a m29453a = C8926b.m29453a(m30250a);
                    if (m29453a != null && m29453a.f25176a) {
                        build.intent.setPackage(m29453a.f25180e);
                        build.launchUrl(m30250a, uri);
                        anonymousClass2.mo29450a(m29453a);
                        return;
                    }
                    anonymousClass2.mo29449a(m30250a, m29453a);
                } catch (Exception e2) {
                    if (bVar22 != null) {
                        bVar22.mo29451a(context2, str22, 4, e2.toString());
                    }
                    m29462a.f25183a.f25171d = null;
                }
            }
        });
    }

    /* renamed from: a */
    public static void m29471a(final Context context, final String str, final C8924a.b bVar) {
        m29472a(context, str, bVar, "preload", new Runnable() { // from class: sg.bigo.ads.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                C8929b m29462a = C8929b.m29462a();
                Context context2 = context;
                String str2 = str;
                C8924a.b bVar2 = bVar;
                C9080a.m30531a(0, 3, "ChromeTabsStatic", "Start preload url: " + str2 + " with chrome tab current thread: " + Thread.currentThread().getName() + ".");
                if (context2 == null) {
                    C9080a.m30532a(0, "ChromeTabsStatic", "Preload: empty context!");
                    if (bVar2 != null) {
                        bVar2.mo29451a(context2, str2, 3, "Invalid context");
                        return;
                    }
                    return;
                }
                Context applicationContext = context2.getApplicationContext();
                if (TextUtils.isEmpty(str2)) {
                    C9080a.m30532a(0, "ChromeTabsStatic", "Preload: empty url!");
                    if (bVar2 != null) {
                        bVar2.mo29451a(applicationContext, str2, 3, "Invalid url");
                        return;
                    }
                    return;
                }
                m29462a.f25184b.add(str2);
                if (m29462a.m29466a(applicationContext)) {
                    C9080a.m30531a(0, 3, "ChromeTabsStatic", "Meet the conditions for connection of Chrome service.");
                    m29462a.m29467b();
                    if (bVar2 != null) {
                        bVar2.mo29452a("", "0", "");
                        return;
                    }
                    return;
                }
                C9080a.m30531a(0, 3, "ChromeTabsStatic", "Failed to make connection of Chrome service.");
                m29462a.f25184b.remove(str2);
                if (bVar2 != null) {
                    bVar2.mo29451a(applicationContext, str2, 2, "Failed to make connection of Chrome service.");
                }
            }
        });
    }

    /* renamed from: a */
    private static void m29472a(Context context, String str, C8924a.b bVar, String str2, Runnable runnable) {
        C9080a.m30531a(0, 3, "ChromeTabsStatic", "start ".concat(String.valueOf(str2)));
        if (!f25201a) {
            C9080a.m30531a(0, 3, "ChromeTabsStatic", "Failed to " + str2 + " with not exists chrome tab libs");
            if (context == null || bVar == null) {
                return;
            }
            bVar.mo29451a(context, str, 1, "NoClassDefFoundError");
            return;
        }
        try {
            runnable.run();
        } catch (NoClassDefFoundError e2) {
            C9080a.m30531a(0, 3, "ChromeTabsStatic", "Failed to " + str2 + " with not exists chrome tab libs");
            m29468a();
            if (context == null || bVar == null) {
                return;
            }
            bVar.mo29451a(context, str, 1, e2.toString());
        } catch (Throwable th) {
            C9080a.m30531a(0, 3, "ChromeTabsStatic", "Failed to " + str2 + " with unknown reason: " + th.toString());
            if (context == null || bVar == null) {
                return;
            }
            bVar.mo29451a(context, str, 4, th.toString());
        }
    }
}
