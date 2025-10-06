package sg.bigo.ads.core.p504f.p505a;

import org.w3c.dom.Node;
import sg.bigo.ads.core.p504f.C9268a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: sg.bigo.ads.core.f.a.i */
/* loaded from: classes4.dex */
public final class C9292i {

    /* renamed from: a */
    final Node f27517a;

    public C9292i(Node node) {
        this.f27517a = node;
    }

    /* renamed from: a */
    public final String m31311a() {
        return C9268a.m31270e(this.f27517a, "type");
    }

    /* renamed from: b */
    public final String m31312b() {
        return C9268a.m31265b(this.f27517a);
    }

    /* renamed from: c */
    public final int m31313c() {
        return C9268a.m31269d(this.f27517a, "fileSize").intValue();
    }

    /* renamed from: d */
    public final int m31314d() {
        return C9268a.m31269d(this.f27517a, IjkMediaMeta.IJKM_KEY_BITRATE).intValue();
    }

    /* renamed from: e */
    public final String m31315e() {
        return C9268a.m31270e(this.f27517a, "md5");
    }
}
