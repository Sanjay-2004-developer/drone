package sg.bigo.ads.common.p471l.p474c;

import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.common.l.c.b */
/* loaded from: classes4.dex */
public final class C9094b {

    /* renamed from: a */
    public long f26415a;

    /* renamed from: b */
    public long f26416b = -1;

    /* renamed from: c */
    private long f26417c;

    private C9094b() {
    }

    /* renamed from: a */
    public static C9094b m30586a(String str) {
        C9094b c9094b = null;
        if (C9132q.m30789a((CharSequence) str)) {
            return null;
        }
        int indexOf = str.indexOf(" ");
        int indexOf2 = str.indexOf("-");
        int indexOf3 = str.indexOf("/");
        if (indexOf >= 0 && indexOf3 >= 0 && indexOf < indexOf3) {
            c9094b = new C9094b();
            if (indexOf2 > indexOf && indexOf2 < indexOf3) {
                try {
                    c9094b.f26415a = Long.parseLong(str.substring(indexOf + 1, indexOf2));
                    c9094b.f26417c = Long.parseLong(str.substring(indexOf2 + 1, indexOf3));
                } catch (Exception unused) {
                }
            }
            String substring = str.substring(indexOf3 + 1);
            if (!"*".equals(substring)) {
                c9094b.f26416b = Long.parseLong(substring);
            }
        }
        return c9094b;
    }
}
