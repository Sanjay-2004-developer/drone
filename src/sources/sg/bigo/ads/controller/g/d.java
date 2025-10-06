package sg.bigo.ads.controller.g;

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
import sg.bigo.ads.a.a;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.api.core.e;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Integer, sg.bigo.ads.ad.b<?>> f19223a = new ConcurrentHashMap();

    public static int a(int i2) {
        if (i2 == 0) {
            return 2;
        }
        if (i2 != 1) {
            return i2 != 2 ? 5 : 4;
        }
        return 3;
    }

    public static e a(Context context, String str, String str2, String str3, boolean z, int i2, sg.bigo.ads.ad.b<?> bVar) {
        ArrayList arrayList;
        if (str != null) {
            arrayList = new ArrayList();
            arrayList.add(str);
        } else {
            arrayList = null;
        }
        return a(context, arrayList, str2, str3, z, i2, bVar);
    }

    public static e a(Context context, List<String> list, final String str, String str2, boolean z, int i2, final sg.bigo.ads.ad.b<?> bVar) {
        boolean z2;
        a aVar;
        e eVar = new e();
        eVar.f18285a = 0;
        if (bVar != null && (aVar = bVar.f17610j) != null && !aVar.b()) {
            aVar.a();
        }
        if (list != null) {
            int i3 = 0;
            z2 = false;
            while (true) {
                if (i3 >= list.size()) {
                    break;
                }
                String str3 = list.get(i3);
                if (!TextUtils.isEmpty(str3) && (z2 = sg.bigo.ads.core.landing.a.a(Uri.parse(str3), context, eVar, str2))) {
                    eVar.f18285a = 1;
                    break;
                }
                i3++;
            }
        } else {
            z2 = false;
        }
        if (!z2 && z && !TextUtils.isEmpty(str2) && (z2 = sg.bigo.ads.core.landing.a.a(context, str2))) {
            eVar.f18285a = 4;
        }
        if (!z2 && !TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if (sg.bigo.ads.core.landing.a.a(str)) {
                eVar.f18285a = 2;
                sg.bigo.ads.core.landing.a.a(parse, context, eVar);
            } else {
                eVar.f18285a = 3;
                if (i2 == 1) {
                    if (!str.startsWith("http://") && !str.startsWith(DtbConstants.HTTPS)) {
                        str = "http://".concat(String.valueOf(str));
                    }
                    Intent a2 = sg.bigo.ads.core.landing.a.a(Uri.parse(str));
                    if (sg.bigo.ads.common.utils.c.d(context, "com.android.chrome") == 1) {
                        a2.setPackage("com.android.chrome");
                    }
                    try {
                        context.startActivity(a2);
                    } catch (Exception unused) {
                        sg.bigo.ads.common.k.a.a(2, "LinkUtils", "Unable to open target URL by system browser.");
                    }
                } else if (i2 == 2) {
                    final b bVar2 = new b(str, bVar == null ? null : bVar.o(), bVar != null ? bVar.f17610j : null);
                    a.C0320a c0320a = new a.C0320a();
                    c0320a.f17461a = str;
                    c0320a.f17462b = bVar2;
                    c0320a.f17463c = new a.b() { // from class: sg.bigo.ads.controller.g.d.1
                        @Override // sg.bigo.ads.a.a.b
                        public final void a(Context context2, String str4, int i4, String str5) {
                            sg.bigo.ads.common.k.a.a(0, 3, "WebViewStatHelper", "Open landing page by chrome tabs failed, using webView.");
                            d.a(context2, str, bVar, d.a(i4));
                            if (TextUtils.isEmpty(str5)) {
                                return;
                            }
                            sg.bigo.ads.ad.b bVar3 = bVar;
                            sg.bigo.ads.core.d.a.b(bVar3 == null ? null : bVar3.o(), 3002, 10114, str5);
                        }

                        @Override // sg.bigo.ads.a.a.b
                        public final void a(String str4, String str5, String str6) {
                            b bVar3 = b.this;
                            bVar3.f19195a = str4;
                            bVar3.f19196b = str5;
                            bVar3.f19197c = str6;
                        }
                    };
                    sg.bigo.ads.a.a a3 = c0320a.a();
                    sg.bigo.ads.a.c.a(context, a3.f17454a, a3.f17455b, a3.f17456c, a3.f17457d, a3.f17458e, a3.f17459f, a3.f17460g);
                } else {
                    a(context, str, bVar, 0);
                }
            }
        }
        return eVar;
    }

    private static void a(int i2, sg.bigo.ads.ad.b<?> bVar) {
        f19223a.put(Integer.valueOf(i2), bVar);
    }

    public static boolean a(Context context, Class<? extends sg.bigo.ads.controller.f.b<?>> cls, sg.bigo.ads.ad.b<?> bVar) {
        try {
            Intent a2 = AdActivity.a(context, cls);
            int hashCode = bVar.hashCode();
            a(hashCode, bVar);
            a2.putExtra("ad_identifier", hashCode);
            context.startActivity(a2);
            return true;
        } catch (Exception e2) {
            sg.bigo.ads.core.d.a.b(bVar.o(), PathInterpolatorCompat.MAX_NUM_POINTS, 10116, Log.getStackTraceString(e2));
            return false;
        }
    }

    public static boolean a(Context context, String str, sg.bigo.ads.ad.b<?> bVar, int i2) {
        try {
            Intent a2 = AdActivity.a(context, c.class);
            a2.putExtra("url", str);
            if (bVar != null) {
                int hashCode = bVar.hashCode();
                a(hashCode, bVar);
                a2.putExtra("ad_identifier", hashCode);
                a2.putExtra("land_way", i2);
            }
            context.startActivity(a2);
            return true;
        } catch (Exception e2) {
            sg.bigo.ads.core.d.a.b(bVar.o(), PathInterpolatorCompat.MAX_NUM_POINTS, 10116, Log.getStackTraceString(e2));
            return false;
        }
    }

    public static sg.bigo.ads.ad.b<?> b(int i2) {
        Map<Integer, sg.bigo.ads.ad.b<?>> map = f19223a;
        if (map.containsKey(Integer.valueOf(i2))) {
            return map.get(Integer.valueOf(i2));
        }
        return null;
    }

    public static void c(int i2) {
        f19223a.remove(Integer.valueOf(i2));
    }
}
