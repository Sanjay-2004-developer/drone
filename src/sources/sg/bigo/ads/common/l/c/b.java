package sg.bigo.ads.common.l.c;

import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public long f18643a;

    /* renamed from: b, reason: collision with root package name */
    public long f18644b = -1;

    /* renamed from: c, reason: collision with root package name */
    private long f18645c;

    private b() {
    }

    public static b a(String str) {
        b bVar = null;
        if (q.a((CharSequence) str)) {
            return null;
        }
        int indexOf = str.indexOf(" ");
        int indexOf2 = str.indexOf("-");
        int indexOf3 = str.indexOf("/");
        if (indexOf >= 0 && indexOf3 >= 0 && indexOf < indexOf3) {
            bVar = new b();
            if (indexOf2 > indexOf && indexOf2 < indexOf3) {
                try {
                    bVar.f18643a = Long.parseLong(str.substring(indexOf + 1, indexOf2));
                    bVar.f18645c = Long.parseLong(str.substring(indexOf2 + 1, indexOf3));
                } catch (Exception unused) {
                }
            }
            String substring = str.substring(indexOf3 + 1);
            if (!"*".equals(substring)) {
                bVar.f18644b = Long.parseLong(substring);
            }
        }
        return bVar;
    }
}
