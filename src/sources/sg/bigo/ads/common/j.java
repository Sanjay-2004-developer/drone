package sg.bigo.ads.common;

import android.text.TextUtils;
import com.cooingdv.rcufo.tools.IConstants;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static String f18577a = "";

    public static String a() {
        if (sg.bigo.ads.common.f.c.b() && !q.a((CharSequence) f18577a)) {
            return f18577a;
        }
        if (q.a((CharSequence) f18577a)) {
            f18577a = sg.bigo.ads.common.b.a.f18332a.getFilesDir() + File.separator + "sg_bigo_ad";
        }
        File file = new File(f18577a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return f18577a;
    }

    public static boolean a(String str) {
        return str != null && str.equals(b());
    }

    public static String b() {
        return g() + File.separator + "files";
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return AdPayload.FILE_SCHEME + c() + File.separator + str;
    }

    public static String c() {
        return g() + File.separator + IConstants.THUMB;
    }

    public static String d() {
        return a() + File.separator + IConstants.IMAGE;
    }

    public static String e() {
        return a() + File.separator + "omsdk";
    }

    public static String f() {
        return a() + File.separator + "bannerjs";
    }

    private static String g() {
        return a() + File.separator + "video";
    }
}
