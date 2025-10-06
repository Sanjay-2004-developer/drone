package sg.bigo.ads.common.p477o;

import android.content.SharedPreferences;

/* renamed from: sg.bigo.ads.common.o.c */
/* loaded from: classes4.dex */
public final class C9110c {

    /* renamed from: sg.bigo.ads.common.o.c$a */
    public static final class a {

        /* renamed from: a */
        private static a f26474a;

        /* renamed from: b */
        private final C9488a f26475b = new C9488a();

        /* renamed from: sg.bigo.ads.common.o.c$a$a, reason: collision with other inner class name */
        static class C9488a {
            C9488a() {
            }

            /* renamed from: a */
            public static void m30664a(SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private a() {
        }

        /* renamed from: a */
        public static a m30663a() {
            if (f26474a == null) {
                f26474a = new a();
            }
            return f26474a;
        }
    }
}
