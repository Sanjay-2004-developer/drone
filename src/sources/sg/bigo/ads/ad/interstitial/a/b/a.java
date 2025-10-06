package sg.bigo.ads.ad.interstitial.a.b;

import android.content.Context;
import android.view.View;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public interface a {

    /* renamed from: sg.bigo.ads.ad.interstitial.a.b.a$a, reason: collision with other inner class name */
    public static final class C0333a {

        /* renamed from: a, reason: collision with root package name */
        Set<Integer> f17834a = new HashSet();

        public final void a(sg.bigo.ads.api.core.c cVar, int i2, long j2) {
            if (this.f17834a.contains(Integer.valueOf(i2))) {
                return;
            }
            this.f17834a.add(Integer.valueOf(i2));
            sg.bigo.ads.core.d.a.a(cVar, i2, j2, (String) null, -1, (String) null, (String) null);
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i2, long j2, String str, int i3, String str2, String str3) {
            if (this.f17834a.contains(Integer.valueOf(i2))) {
                return;
            }
            this.f17834a.add(Integer.valueOf(i2));
            sg.bigo.ads.core.d.a.a(cVar, i2, j2, str, i3, str2, str3);
        }
    }

    View a();

    void a(int i2);

    boolean a(Context context);

    boolean b();

    void c();

    void d();
}
