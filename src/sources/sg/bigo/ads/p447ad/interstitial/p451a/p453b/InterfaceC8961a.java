package sg.bigo.ads.p447ad.interstitial.p451a.p453b;

import android.content.Context;
import android.view.View;
import java.util.HashSet;
import java.util.Set;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.ad.interstitial.a.b.a */
/* loaded from: classes4.dex */
public interface InterfaceC8961a {

    /* renamed from: sg.bigo.ads.ad.interstitial.a.b.a$a */
    public static final class a {

        /* renamed from: a */
        Set<Integer> f25561a = new HashSet();

        /* renamed from: a */
        public final void m29782a(InterfaceC9007c interfaceC9007c, int i2, long j2) {
            if (this.f25561a.contains(Integer.valueOf(i2))) {
                return;
            }
            this.f25561a.add(Integer.valueOf(i2));
            C9252a.m31138a(interfaceC9007c, i2, j2, (String) null, -1, (String) null, (String) null);
        }

        /* renamed from: a */
        public final void m29783a(InterfaceC9007c interfaceC9007c, int i2, long j2, String str, int i3, String str2, String str3) {
            if (this.f25561a.contains(Integer.valueOf(i2))) {
                return;
            }
            this.f25561a.add(Integer.valueOf(i2));
            C9252a.m31138a(interfaceC9007c, i2, j2, str, i3, str2, str3);
        }
    }

    /* renamed from: a */
    View mo29752a();

    /* renamed from: a */
    void mo29753a(int i2);

    /* renamed from: a */
    boolean mo29754a(Context context);

    /* renamed from: b */
    boolean mo29755b();

    /* renamed from: c */
    void mo29756c();

    /* renamed from: d */
    void mo29757d();
}
