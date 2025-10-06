package sg.bigo.ads.common.o;

import android.content.SharedPreferences;

/* loaded from: classes4.dex */
public final class c {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static a f18702a;

        /* renamed from: b, reason: collision with root package name */
        private final C0351a f18703b = new C0351a();

        /* renamed from: sg.bigo.ads.common.o.c$a$a, reason: collision with other inner class name */
        static class C0351a {
            C0351a() {
            }

            public static void a(SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private a() {
        }

        public static a a() {
            if (f18702a == null) {
                f18702a = new a();
            }
            return f18702a;
        }
    }
}
