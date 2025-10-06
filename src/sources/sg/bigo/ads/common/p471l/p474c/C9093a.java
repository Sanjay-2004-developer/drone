package sg.bigo.ads.common.p471l.p474c;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.io.InputStream;
import java.util.List;
import sg.bigo.ads.common.utils.C9123h;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.common.l.c.a */
/* loaded from: classes4.dex */
public final class C9093a implements InterfaceC9095c<InputStream> {

    /* renamed from: a */
    public final int f26410a;

    /* renamed from: b */
    public final InputStream f26411b;

    /* renamed from: c */
    public final C9123h<List<String>> f26412c;

    /* renamed from: d */
    private final int f26413d;

    /* renamed from: e */
    private final Closeable f26414e;

    public C9093a(int i2, int i3, InputStream inputStream, C9123h<List<String>> c9123h, Closeable closeable) {
        this.f26413d = i2;
        this.f26410a = i3;
        this.f26411b = inputStream;
        this.f26412c = c9123h;
        this.f26414e = closeable;
    }

    /* renamed from: a */
    public final long m30584a() {
        String m30585a = m30585a(HttpHeaders.CONTENT_LENGTH);
        if (C9132q.m30792b(m30585a)) {
            try {
                return Long.parseLong(m30585a);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    /* renamed from: a */
    public final String m30585a(String str) {
        List<String> m30742a;
        if (!TextUtils.isEmpty(str) && (m30742a = this.f26412c.m30742a(str)) != null && !m30742a.isEmpty()) {
            for (String str2 : m30742a) {
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        return "";
    }
}
