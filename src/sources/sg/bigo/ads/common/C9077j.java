package sg.bigo.ads.common;

import android.text.TextUtils;
import com.cooingdv.rcufo.tools.IConstants;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.common.j */
/* loaded from: classes4.dex */
public final class C9077j {

    /* renamed from: a */
    public static String f26349a = "";

    /* renamed from: a */
    public static String m30514a() {
        if (C9060c.m30446b() && !C9132q.m30789a((CharSequence) f26349a)) {
            return f26349a;
        }
        if (C9132q.m30789a((CharSequence) f26349a)) {
            f26349a = C9025a.f26104a.getFilesDir() + File.separator + "sg_bigo_ad";
        }
        File file = new File(f26349a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return f26349a;
    }

    /* renamed from: a */
    public static boolean m30515a(String str) {
        return str != null && str.equals(m30516b());
    }

    /* renamed from: b */
    public static String m30516b() {
        return m30522g() + File.separator + "files";
    }

    /* renamed from: b */
    public static String m30517b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return AdPayload.FILE_SCHEME + m30518c() + File.separator + str;
    }

    /* renamed from: c */
    public static String m30518c() {
        return m30522g() + File.separator + IConstants.THUMB;
    }

    /* renamed from: d */
    public static String m30519d() {
        return m30514a() + File.separator + IConstants.IMAGE;
    }

    /* renamed from: e */
    public static String m30520e() {
        return m30514a() + File.separator + "omsdk";
    }

    /* renamed from: f */
    public static String m30521f() {
        return m30514a() + File.separator + "bannerjs";
    }

    /* renamed from: g */
    private static String m30522g() {
        return m30514a() + File.separator + "video";
    }
}
