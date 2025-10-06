package sg.bigo.ads.common.l.c;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.io.InputStream;
import java.util.List;
import sg.bigo.ads.common.utils.h;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class a implements c<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final int f18638a;

    /* renamed from: b, reason: collision with root package name */
    public final InputStream f18639b;

    /* renamed from: c, reason: collision with root package name */
    public final h<List<String>> f18640c;

    /* renamed from: d, reason: collision with root package name */
    private final int f18641d;

    /* renamed from: e, reason: collision with root package name */
    private final Closeable f18642e;

    public a(int i2, int i3, InputStream inputStream, h<List<String>> hVar, Closeable closeable) {
        this.f18641d = i2;
        this.f18638a = i3;
        this.f18639b = inputStream;
        this.f18640c = hVar;
        this.f18642e = closeable;
    }

    public final long a() {
        String a2 = a(HttpHeaders.CONTENT_LENGTH);
        if (q.b(a2)) {
            try {
                return Long.parseLong(a2);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    public final String a(String str) {
        List<String> a2;
        if (!TextUtils.isEmpty(str) && (a2 = this.f18640c.a(str)) != null && !a2.isEmpty()) {
            for (String str2 : a2) {
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        return "";
    }
}
