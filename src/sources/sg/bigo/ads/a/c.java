package sg.bigo.ads.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsIntent;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import sg.bigo.ads.a.a;
import sg.bigo.ads.a.a.a;
import sg.bigo.ads.a.a.b;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f17501a = true;

    private static void a() {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs libs does not exist.");
        f17501a = false;
    }

    public static void a(final Context context) {
        a(context, "", null, "warmup", new Runnable() { // from class: sg.bigo.ads.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                b a2 = b.a();
                Context context2 = context;
                if (context2 != null) {
                    sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs warming up.");
                    a2.a(context2.getApplicationContext());
                }
            }
        });
    }

    public static void a(final Context context, final String str, final int i2, final int i3, final boolean z, final Bitmap bitmap, final a.c cVar, final a.b bVar) {
        a(context, str, bVar, MRAIDPresenter.OPEN, new Runnable() { // from class: sg.bigo.ads.a.c.2
            @Override // java.lang.Runnable
            public final void run() {
                Uri uri;
                final b a2 = b.a();
                Context context2 = context;
                final String str2 = str;
                int i4 = i2;
                int i5 = i3;
                boolean z2 = z;
                Bitmap bitmap2 = bitmap;
                final a.c cVar2 = cVar;
                final a.b bVar2 = bVar;
                if (!TextUtils.isEmpty(str2)) {
                    a2.f17484b.remove(str2);
                }
                sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Start load url: " + str2 + " with chrome tab current thread: " + Thread.currentThread().getName() + ".");
                try {
                    uri = Uri.parse(str2);
                } catch (Exception unused) {
                    uri = null;
                }
                if (uri == null) {
                    sg.bigo.ads.common.k.a.a(0, "ChromeTabsStatic", "Stop open chrome tab with error url.");
                    if (bVar2 != null) {
                        bVar2.a(context2, str2, 3, "Invalid url");
                        return;
                    }
                    return;
                }
                a2.a(context2);
                a2.f17483a.f17471d = new CustomTabsCallback() { // from class: sg.bigo.ads.a.b.1

                    /* renamed from: a */
                    final /* synthetic */ a.c f17493a;

                    AnonymousClass1(final a.c cVar22) {
                        r2 = cVar22;
                    }

                    @Override // androidx.browser.customtabs.CustomTabsCallback
                    public final void onNavigationEvent(int i6, Bundle bundle) {
                        super.onNavigationEvent(i6, bundle);
                        if (r2 == null) {
                            return;
                        }
                        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Receive custom tab event: " + b.a(i6));
                        if (i6 == 5) {
                            r2.a();
                            return;
                        }
                        if (i6 == 1) {
                            r2.b();
                            return;
                        }
                        if (i6 == 3) {
                            r2.d();
                            return;
                        }
                        if (i6 == 4) {
                            r2.c();
                            return;
                        }
                        if (i6 == 2) {
                            r2.e();
                        } else if (i6 == 6) {
                            r2.f();
                            b.this.f17483a.f17471d = null;
                        }
                    }
                };
                CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(a2.f17483a.a());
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
                    Context a3 = sg.bigo.ads.common.b.c.a();
                    if (a3 == null) {
                        a3 = context2;
                    }
                    a.b anonymousClass2 = new a.b() { // from class: sg.bigo.ads.a.b.2

                        /* renamed from: a */
                        final /* synthetic */ a.b f17495a;

                        /* renamed from: b */
                        final /* synthetic */ String f17496b;

                        AnonymousClass2(final a.b bVar22, final String str22) {
                            r2 = bVar22;
                            r3 = str22;
                        }

                        @Override // sg.bigo.ads.a.a.a.b
                        public final void a(Context context3, b.a aVar) {
                            a.b bVar3 = r2;
                            if (bVar3 != null) {
                                bVar3.a(context3, r3, 2, aVar == null ? "" : aVar.f17477b);
                            }
                        }

                        @Override // sg.bigo.ads.a.a.a.b
                        public final void a(b.a aVar) {
                            a.b bVar3 = r2;
                            if (bVar3 == null || aVar == null) {
                                return;
                            }
                            bVar3.a(aVar.f17480e, aVar.f17479d, aVar.f17478c);
                        }
                    };
                    b.a a4 = sg.bigo.ads.a.a.b.a(a3);
                    if (a4 != null && a4.f17476a) {
                        build.intent.setPackage(a4.f17480e);
                        build.launchUrl(a3, uri);
                        anonymousClass2.a(a4);
                        return;
                    }
                    anonymousClass2.a(a3, a4);
                } catch (Exception e2) {
                    if (bVar22 != null) {
                        bVar22.a(context2, str22, 4, e2.toString());
                    }
                    a2.f17483a.f17471d = null;
                }
            }
        });
    }

    public static void a(final Context context, final String str, final a.b bVar) {
        a(context, str, bVar, "preload", new Runnable() { // from class: sg.bigo.ads.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                b a2 = b.a();
                Context context2 = context;
                String str2 = str;
                a.b bVar2 = bVar;
                sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Start preload url: " + str2 + " with chrome tab current thread: " + Thread.currentThread().getName() + ".");
                if (context2 == null) {
                    sg.bigo.ads.common.k.a.a(0, "ChromeTabsStatic", "Preload: empty context!");
                    if (bVar2 != null) {
                        bVar2.a(context2, str2, 3, "Invalid context");
                        return;
                    }
                    return;
                }
                Context applicationContext = context2.getApplicationContext();
                if (TextUtils.isEmpty(str2)) {
                    sg.bigo.ads.common.k.a.a(0, "ChromeTabsStatic", "Preload: empty url!");
                    if (bVar2 != null) {
                        bVar2.a(applicationContext, str2, 3, "Invalid url");
                        return;
                    }
                    return;
                }
                a2.f17484b.add(str2);
                if (a2.a(applicationContext)) {
                    sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Meet the conditions for connection of Chrome service.");
                    a2.b();
                    if (bVar2 != null) {
                        bVar2.a("", "0", "");
                        return;
                    }
                    return;
                }
                sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Failed to make connection of Chrome service.");
                a2.f17484b.remove(str2);
                if (bVar2 != null) {
                    bVar2.a(applicationContext, str2, 2, "Failed to make connection of Chrome service.");
                }
            }
        });
    }

    private static void a(Context context, String str, a.b bVar, String str2, Runnable runnable) {
        sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "start ".concat(String.valueOf(str2)));
        if (!f17501a) {
            sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Failed to " + str2 + " with not exists chrome tab libs");
            if (context == null || bVar == null) {
                return;
            }
            bVar.a(context, str, 1, "NoClassDefFoundError");
            return;
        }
        try {
            runnable.run();
        } catch (NoClassDefFoundError e2) {
            sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Failed to " + str2 + " with not exists chrome tab libs");
            a();
            if (context == null || bVar == null) {
                return;
            }
            bVar.a(context, str, 1, e2.toString());
        } catch (Throwable th) {
            sg.bigo.ads.common.k.a.a(0, 3, "ChromeTabsStatic", "Failed to " + str2 + " with unknown reason: " + th.toString());
            if (context == null || bVar == null) {
                return;
            }
            bVar.a(context, str, 4, th.toString());
        }
    }
}
