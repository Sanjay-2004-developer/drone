package sg.bigo.ads.controller.p488g;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.amazon.device.ads.DtbConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9118c;
import sg.bigo.ads.controller.p487f.AbstractC9194b;
import sg.bigo.ads.core.landing.C9309a;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p445a.C8924a;
import sg.bigo.ads.p445a.C8930c;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* renamed from: sg.bigo.ads.controller.g.d */
/* loaded from: classes4.dex */
public final class C9204d {

    /* renamed from: a */
    private static final Map<Integer, AbstractC8940b<?>> f27087a = new ConcurrentHashMap();

    /* renamed from: a */
    public static int m30957a(int i2) {
        if (i2 == 0) {
            return 2;
        }
        if (i2 != 1) {
            return i2 != 2 ? 5 : 4;
        }
        return 3;
    }

    /* renamed from: a */
    public static C9009e m30958a(Context context, String str, String str2, String str3, boolean z, int i2, AbstractC8940b<?> abstractC8940b) {
        ArrayList arrayList;
        if (str != null) {
            arrayList = new ArrayList();
            arrayList.add(str);
        } else {
            arrayList = null;
        }
        return m30959a(context, arrayList, str2, str3, z, i2, abstractC8940b);
    }

    /* renamed from: a */
    public static C9009e m30959a(Context context, List<String> list, final String str, String str2, boolean z, int i2, final AbstractC8940b<?> abstractC8940b) {
        boolean z2;
        C9201a c9201a;
        C9009e c9009e = new C9009e();
        c9009e.f26057a = 0;
        if (abstractC8940b != null && (c9201a = abstractC8940b.f25316j) != null && !c9201a.m30937b()) {
            c9201a.m30935a();
        }
        if (list != null) {
            int i3 = 0;
            z2 = false;
            while (true) {
                if (i3 >= list.size()) {
                    break;
                }
                String str3 = list.get(i3);
                if (!TextUtils.isEmpty(str3) && (z2 = C9309a.m31379a(Uri.parse(str3), context, c9009e, str2))) {
                    c9009e.f26057a = 1;
                    break;
                }
                i3++;
            }
        } else {
            z2 = false;
        }
        if (!z2 && z && !TextUtils.isEmpty(str2) && (z2 = C9309a.m31377a(context, str2))) {
            c9009e.f26057a = 4;
        }
        if (!z2 && !TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if (C9309a.m31380a(str)) {
                c9009e.f26057a = 2;
                C9309a.m31378a(parse, context, c9009e);
            } else {
                c9009e.f26057a = 3;
                if (i2 == 1) {
                    if (!str.startsWith("http://") && !str.startsWith(DtbConstants.HTTPS)) {
                        str = "http://".concat(String.valueOf(str));
                    }
                    Intent m31375a = C9309a.m31375a(Uri.parse(str));
                    if (C9118c.m30712d(context, "com.android.chrome") == 1) {
                        m31375a.setPackage("com.android.chrome");
                    }
                    try {
                        context.startActivity(m31375a);
                    } catch (Exception unused) {
                        C9080a.m30532a(2, "LinkUtils", "Unable to open target URL by system browser.");
                    }
                } else if (i2 == 2) {
                    final C9202b c9202b = new C9202b(str, abstractC8940b == null ? null : abstractC8940b.mo29513o(), abstractC8940b != null ? abstractC8940b.f25316j : null);
                    C8924a.a aVar = new C8924a.a();
                    aVar.f25161a = str;
                    aVar.f25162b = c9202b;
                    aVar.f25163c = new C8924a.b() { // from class: sg.bigo.ads.controller.g.d.1
                        @Override // sg.bigo.ads.p445a.C8924a.b
                        /* renamed from: a */
                        public final void mo29451a(Context context2, String str4, int i4, String str5) {
                            C9080a.m30531a(0, 3, "WebViewStatHelper", "Open landing page by chrome tabs failed, using webView.");
                            C9204d.m30962a(context2, str, abstractC8940b, C9204d.m30957a(i4));
                            if (TextUtils.isEmpty(str5)) {
                                return;
                            }
                            AbstractC8940b abstractC8940b2 = abstractC8940b;
                            C9252a.m31164b(abstractC8940b2 == null ? null : abstractC8940b2.mo29513o(), 3002, 10114, str5);
                        }

                        @Override // sg.bigo.ads.p445a.C8924a.b
                        /* renamed from: a */
                        public final void mo29452a(String str4, String str5, String str6) {
                            C9202b c9202b2 = C9202b.this;
                            c9202b2.f27059a = str4;
                            c9202b2.f27060b = str5;
                            c9202b2.f27061c = str6;
                        }
                    };
                    C8924a m29443a = aVar.m29443a();
                    C8930c.m29470a(context, m29443a.f25154a, m29443a.f25155b, m29443a.f25156c, m29443a.f25157d, m29443a.f25158e, m29443a.f25159f, m29443a.f25160g);
                } else {
                    m30962a(context, str, abstractC8940b, 0);
                }
            }
        }
        return c9009e;
    }

    /* renamed from: a */
    private static void m30960a(int i2, AbstractC8940b<?> abstractC8940b) {
        f27087a.put(Integer.valueOf(i2), abstractC8940b);
    }

    /* renamed from: a */
    public static boolean m30961a(Context context, Class<? extends AbstractC9194b<?>> cls, AbstractC8940b<?> abstractC8940b) {
        try {
            Intent m29962a = AdActivity.m29962a(context, cls);
            int hashCode = abstractC8940b.hashCode();
            m30960a(hashCode, abstractC8940b);
            m29962a.putExtra("ad_identifier", hashCode);
            context.startActivity(m29962a);
            return true;
        } catch (Exception e2) {
            C9252a.m31164b(abstractC8940b.mo29513o(), PathInterpolatorCompat.MAX_NUM_POINTS, 10116, Log.getStackTraceString(e2));
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m30962a(Context context, String str, AbstractC8940b<?> abstractC8940b, int i2) {
        try {
            Intent m29962a = AdActivity.m29962a(context, C9203c.class);
            m29962a.putExtra("url", str);
            if (abstractC8940b != null) {
                int hashCode = abstractC8940b.hashCode();
                m30960a(hashCode, abstractC8940b);
                m29962a.putExtra("ad_identifier", hashCode);
                m29962a.putExtra("land_way", i2);
            }
            context.startActivity(m29962a);
            return true;
        } catch (Exception e2) {
            C9252a.m31164b(abstractC8940b.mo29513o(), PathInterpolatorCompat.MAX_NUM_POINTS, 10116, Log.getStackTraceString(e2));
            return false;
        }
    }

    /* renamed from: b */
    public static AbstractC8940b<?> m30963b(int i2) {
        Map<Integer, AbstractC8940b<?>> map = f27087a;
        if (map.containsKey(Integer.valueOf(i2))) {
            return map.get(Integer.valueOf(i2));
        }
        return null;
    }

    /* renamed from: c */
    public static void m30964c(int i2) {
        f27087a.remove(Integer.valueOf(i2));
    }
}
