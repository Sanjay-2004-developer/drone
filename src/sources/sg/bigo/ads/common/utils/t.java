package sg.bigo.ads.common.utils;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f18745a = false;

    public static void a(String str) {
        if (f18745a) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void a(boolean z) {
        f18745a = z;
    }

    public static boolean a() {
        return false;
    }

    public static boolean b() {
        return f18745a;
    }
}
