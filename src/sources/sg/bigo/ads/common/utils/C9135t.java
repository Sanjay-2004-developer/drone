package sg.bigo.ads.common.utils;

/* renamed from: sg.bigo.ads.common.utils.t */
/* loaded from: classes4.dex */
public final class C9135t {

    /* renamed from: a */
    private static boolean f26517a = false;

    /* renamed from: a */
    public static void m30804a(String str) {
        if (f26517a) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public static void m30805a(boolean z) {
        f26517a = z;
    }

    /* renamed from: a */
    public static boolean m30806a() {
        return false;
    }

    /* renamed from: b */
    public static boolean m30807b() {
        return f26517a;
    }
}
